package androidx.emoji2.text.flatbuffer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.w0;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ boolean f21502o = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ByteBuffer f21503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f21504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f21505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f21506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f21507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f21508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f21509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f21510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f21511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f21512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f21513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f21514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f21515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final w f21516n;

    static class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ByteBuffer f21517a;

        public a(ByteBuffer byteBuffer) {
            this.f21517a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            try {
                return this.f21517a.get() & w0.f144910d;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        }
    }

    public static abstract class b {
        public abstract ByteBuffer a(int i7);

        public void b(ByteBuffer byteBuffer) {
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f21518a = new c();

        @Override // androidx.emoji2.text.flatbuffer.i.b
        public ByteBuffer a(int i7) {
            return ByteBuffer.allocate(i7).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public i(int i7, b bVar) {
        this(i7, bVar, null, w.d());
    }

    @Deprecated
    private int C() {
        L();
        return this.f21504b;
    }

    static ByteBuffer N(ByteBuffer byteBuffer, b bVar) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i7 = iCapacity == 0 ? 1 : iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferA = bVar.a(i7);
        byteBufferA.position(byteBufferA.clear().capacity() - iCapacity);
        byteBufferA.put(byteBuffer);
        return byteBufferA;
    }

    public static boolean P(u uVar, int i7) {
        return uVar.d(i7) != 0;
    }

    public int A(int[] iArr) {
        Q();
        h0(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            n(iArr[length]);
        }
        return E();
    }

    public ByteBuffer B() {
        L();
        return this.f21503a;
    }

    public int D() {
        int i7;
        if (this.f21506d == null || !this.f21508f) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        j(0);
        int iR = R();
        int i8 = this.f21507e - 1;
        while (i8 >= 0 && this.f21506d[i8] == 0) {
            i8--;
        }
        for (int i9 = i8; i9 >= 0; i9--) {
            int i10 = this.f21506d[i9];
            q((short) (i10 != 0 ? iR - i10 : 0));
        }
        q((short) (iR - this.f21510h));
        q((short) ((i8 + 3) * 2));
        int i11 = 0;
        loop2: while (true) {
            if (i11 >= this.f21512j) {
                i7 = 0;
                break;
            }
            int iCapacity = this.f21503a.capacity() - this.f21511i[i11];
            int i12 = this.f21504b;
            short s7 = this.f21503a.getShort(iCapacity);
            if (s7 == this.f21503a.getShort(i12)) {
                for (int i13 = 2; i13 < s7; i13 += 2) {
                    if (this.f21503a.getShort(iCapacity + i13) != this.f21503a.getShort(i12 + i13)) {
                        break;
                    }
                }
                i7 = this.f21511i[i11];
                break loop2;
            }
            i11++;
        }
        if (i7 != 0) {
            int iCapacity2 = this.f21503a.capacity() - iR;
            this.f21504b = iCapacity2;
            this.f21503a.putInt(iCapacity2, i7 - iR);
        } else {
            int i14 = this.f21512j;
            int[] iArr = this.f21511i;
            if (i14 == iArr.length) {
                this.f21511i = Arrays.copyOf(iArr, i14 * 2);
            }
            int[] iArr2 = this.f21511i;
            int i15 = this.f21512j;
            this.f21512j = i15 + 1;
            iArr2[i15] = R();
            ByteBuffer byteBuffer = this.f21503a;
            byteBuffer.putInt(byteBuffer.capacity() - iR, R() - iR);
        }
        this.f21508f = false;
        return iR;
    }

    public int E() {
        if (!this.f21508f) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f21508f = false;
        Y(this.f21513k);
        return R();
    }

    public void F(int i7) {
        I(i7, false);
    }

    public void G(int i7, String str) {
        H(i7, str, false);
    }

    protected void H(int i7, String str, boolean z7) {
        T(this.f21505c, (z7 ? 4 : 0) + 8);
        if (str.length() != 4) {
            throw new AssertionError("FlatBuffers: file identifier must be length 4");
        }
        for (int i8 = 3; i8 >= 0; i8--) {
            d((byte) str.charAt(i8));
        }
        I(i7, z7);
    }

    protected void I(int i7, boolean z7) {
        T(this.f21505c, (z7 ? 4 : 0) + 4);
        n(i7);
        if (z7) {
            j(this.f21503a.capacity() - this.f21504b);
        }
        this.f21503a.position(this.f21504b);
        this.f21509g = true;
    }

    public void J(int i7) {
        I(i7, true);
    }

    public void K(int i7, String str) {
        H(i7, str, true);
    }

    public void L() {
        if (!this.f21509g) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public i M(boolean z7) {
        this.f21514l = z7;
        return this;
    }

    public i O(ByteBuffer byteBuffer, b bVar) {
        this.f21515m = bVar;
        this.f21503a = byteBuffer;
        byteBuffer.clear();
        this.f21503a.order(ByteOrder.LITTLE_ENDIAN);
        this.f21505c = 1;
        this.f21504b = this.f21503a.capacity();
        this.f21507e = 0;
        this.f21508f = false;
        this.f21509g = false;
        this.f21510h = 0;
        this.f21512j = 0;
        this.f21513k = 0;
        return this;
    }

    public void Q() {
        if (this.f21508f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public int R() {
        return this.f21503a.capacity() - this.f21504b;
    }

    public void S(int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            ByteBuffer byteBuffer = this.f21503a;
            int i9 = this.f21504b - 1;
            this.f21504b = i9;
            byteBuffer.put(i9, (byte) 0);
        }
    }

    public void T(int i7, int i8) {
        if (i7 > this.f21505c) {
            this.f21505c = i7;
        }
        int i9 = ((~((this.f21503a.capacity() - this.f21504b) + i8)) + 1) & (i7 - 1);
        while (this.f21504b < i9 + i7 + i8) {
            int iCapacity = this.f21503a.capacity();
            ByteBuffer byteBuffer = this.f21503a;
            ByteBuffer byteBufferN = N(byteBuffer, this.f21515m);
            this.f21503a = byteBufferN;
            if (byteBuffer != byteBufferN) {
                this.f21515m.b(byteBuffer);
            }
            this.f21504b += this.f21503a.capacity() - iCapacity;
        }
        S(i9);
    }

    public void U(boolean z7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - 1;
        this.f21504b = i7;
        byteBuffer.put(i7, z7 ? (byte) 1 : (byte) 0);
    }

    public void V(byte b7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - 1;
        this.f21504b = i7;
        byteBuffer.put(i7, b7);
    }

    public void W(double d7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - 8;
        this.f21504b = i7;
        byteBuffer.putDouble(i7, d7);
    }

    public void X(float f7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - 4;
        this.f21504b = i7;
        byteBuffer.putFloat(i7, f7);
    }

    public void Y(int i7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i8 = this.f21504b - 4;
        this.f21504b = i8;
        byteBuffer.putInt(i8, i7);
    }

    public void Z(long j7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - 8;
        this.f21504b = i7;
        byteBuffer.putLong(i7, j7);
    }

    public void a(int i7) {
        if (i7 != R()) {
            throw new AssertionError("FlatBuffers: struct must be serialized inline.");
        }
    }

    public void a0(short s7) {
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - 2;
        this.f21504b = i7;
        byteBuffer.putShort(i7, s7);
    }

    public void b(int i7, boolean z7, boolean z8) {
        if (this.f21514l || z7 != z8) {
            c(z7);
            f0(i7);
        }
    }

    public void b0(int i7, int i8) {
        int iCapacity = this.f21503a.capacity() - i7;
        if (this.f21503a.getShort((iCapacity - this.f21503a.getInt(iCapacity)) + i8) != 0) {
            return;
        }
        throw new AssertionError("FlatBuffers: field " + i8 + " must be set");
    }

    public void c(boolean z7) {
        T(1, 0);
        U(z7);
    }

    public byte[] c0() {
        return d0(this.f21504b, this.f21503a.capacity() - this.f21504b);
    }

    public void d(byte b7) {
        T(1, 0);
        V(b7);
    }

    public byte[] d0(int i7, int i8) {
        L();
        byte[] bArr = new byte[i8];
        this.f21503a.position(i7);
        this.f21503a.get(bArr);
        return bArr;
    }

    public void e(int i7, byte b7, int i8) {
        if (this.f21514l || b7 != i8) {
            d(b7);
            f0(i7);
        }
    }

    public InputStream e0() {
        L();
        ByteBuffer byteBufferDuplicate = this.f21503a.duplicate();
        byteBufferDuplicate.position(this.f21504b);
        byteBufferDuplicate.limit(this.f21503a.capacity());
        return new a(byteBufferDuplicate);
    }

    public void f(double d7) {
        T(8, 0);
        W(d7);
    }

    public void f0(int i7) {
        this.f21506d[i7] = R();
    }

    public void g(int i7, double d7, double d8) {
        if (this.f21514l || d7 != d8) {
            f(d7);
            f0(i7);
        }
    }

    public void g0(int i7) {
        Q();
        int[] iArr = this.f21506d;
        if (iArr == null || iArr.length < i7) {
            this.f21506d = new int[i7];
        }
        this.f21507e = i7;
        Arrays.fill(this.f21506d, 0, i7, 0);
        this.f21508f = true;
        this.f21510h = R();
    }

    public void h(float f7) {
        T(4, 0);
        X(f7);
    }

    public void h0(int i7, int i8, int i9) {
        Q();
        this.f21513k = i8;
        int i10 = i7 * i8;
        T(4, i10);
        T(i9, i10);
        this.f21508f = true;
    }

    public void i(int i7, float f7, double d7) {
        if (this.f21514l || f7 != d7) {
            h(f7);
            f0(i7);
        }
    }

    public void j(int i7) {
        T(4, 0);
        Y(i7);
    }

    public void k(int i7, int i8, int i9) {
        if (this.f21514l || i8 != i9) {
            j(i8);
            f0(i7);
        }
    }

    public void l(int i7, long j7, long j8) {
        if (this.f21514l || j7 != j8) {
            m(j7);
            f0(i7);
        }
    }

    public void m(long j7) {
        T(8, 0);
        Z(j7);
    }

    public void n(int i7) {
        T(4, 0);
        Y((R() - i7) + 4);
    }

    public void o(int i7, int i8, int i9) {
        if (this.f21514l || i8 != i9) {
            n(i8);
            f0(i7);
        }
    }

    public void p(int i7, short s7, int i8) {
        if (this.f21514l || s7 != i8) {
            q(s7);
            f0(i7);
        }
    }

    public void q(short s7) {
        T(2, 0);
        a0(s7);
    }

    public void r(int i7, int i8, int i9) {
        if (i8 != i9) {
            a(i8);
            f0(i7);
        }
    }

    public void s() {
        this.f21504b = this.f21503a.capacity();
        this.f21503a.clear();
        this.f21505c = 1;
        while (true) {
            int i7 = this.f21507e;
            if (i7 <= 0) {
                this.f21507e = 0;
                this.f21508f = false;
                this.f21509g = false;
                this.f21510h = 0;
                this.f21512j = 0;
                this.f21513k = 0;
                return;
            }
            int[] iArr = this.f21506d;
            int i8 = i7 - 1;
            this.f21507e = i8;
            iArr[i8] = 0;
        }
    }

    public int t(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        h0(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.f21503a;
        int i7 = this.f21504b - iRemaining;
        this.f21504b = i7;
        byteBuffer2.position(i7);
        this.f21503a.put(byteBuffer);
        return E();
    }

    public int u(byte[] bArr) {
        int length = bArr.length;
        h0(1, length, 1);
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - length;
        this.f21504b = i7;
        byteBuffer.position(i7);
        this.f21503a.put(bArr);
        return E();
    }

    public int v(byte[] bArr, int i7, int i8) {
        h0(1, i8, 1);
        ByteBuffer byteBuffer = this.f21503a;
        int i9 = this.f21504b - i8;
        this.f21504b = i9;
        byteBuffer.position(i9);
        this.f21503a.put(bArr, i7, i8);
        return E();
    }

    public <T extends u> int w(T t7, int[] iArr) {
        t7.t(iArr, this.f21503a);
        return A(iArr);
    }

    public int x(CharSequence charSequence) {
        int iC = this.f21516n.c(charSequence);
        d((byte) 0);
        h0(1, iC, 1);
        ByteBuffer byteBuffer = this.f21503a;
        int i7 = this.f21504b - iC;
        this.f21504b = i7;
        byteBuffer.position(i7);
        this.f21516n.b(charSequence, this.f21503a);
        return E();
    }

    public int y(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        d((byte) 0);
        h0(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.f21503a;
        int i7 = this.f21504b - iRemaining;
        this.f21504b = i7;
        byteBuffer2.position(i7);
        this.f21503a.put(byteBuffer);
        return E();
    }

    public ByteBuffer z(int i7, int i8, int i9) {
        int i10 = i7 * i8;
        h0(i7, i8, i9);
        ByteBuffer byteBuffer = this.f21503a;
        int i11 = this.f21504b - i10;
        this.f21504b = i11;
        byteBuffer.position(i11);
        ByteBuffer byteBufferOrder = this.f21503a.slice().order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.limit(i10);
        return byteBufferOrder;
    }

    public i(int i7, b bVar, ByteBuffer byteBuffer, w wVar) {
        this.f21505c = 1;
        this.f21506d = null;
        this.f21507e = 0;
        this.f21508f = false;
        this.f21509g = false;
        this.f21511i = new int[16];
        this.f21512j = 0;
        this.f21513k = 0;
        this.f21514l = false;
        i7 = i7 <= 0 ? 1 : i7;
        this.f21515m = bVar;
        if (byteBuffer != null) {
            this.f21503a = byteBuffer;
            byteBuffer.clear();
            this.f21503a.order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f21503a = bVar.a(i7);
        }
        this.f21516n = wVar;
        this.f21504b = this.f21503a.capacity();
    }

    public i(int i7) {
        this(i7, c.f21518a, null, w.d());
    }

    public i() {
        this(1024);
    }

    public i(ByteBuffer byteBuffer, b bVar) {
        this(byteBuffer.capacity(), bVar, byteBuffer, w.d());
    }

    public i(ByteBuffer byteBuffer) {
        this(byteBuffer, new c());
    }
}
