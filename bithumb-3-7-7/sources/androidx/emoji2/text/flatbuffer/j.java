package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f21519h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f21520i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f21521j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f21522k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f21523l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f21524m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f21525n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f21526o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f21527p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f21528q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final /* synthetic */ boolean f21529r = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f21530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f21531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Integer> f21532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, Integer> f21533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Comparator<b> f21536g;

    class a implements Comparator<b> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            byte b7;
            byte b8;
            int i7 = bVar.f21543e;
            int i8 = bVar2.f21543e;
            do {
                b7 = j.this.f21530a.get(i7);
                b8 = j.this.f21530a.get(i8);
                if (b7 == 0) {
                    return b7 - b8;
                }
                i7++;
                i8++;
            } while (b7 == b8);
            return b7 - b8;
        }
    }

    public j(int i7) {
        this(new C1948a(i7), 1);
    }

    private void A(String str, long j7) {
        this.f21531b.add(b.w(u(str), j7));
    }

    static int E(long j7) {
        if (j7 <= FlexBuffers.i.a((byte) -1)) {
            return 0;
        }
        if (j7 <= FlexBuffers.i.c((short) -1)) {
            return 1;
        }
        return j7 <= FlexBuffers.i.b(-1) ? 2 : 3;
    }

    private void F(b bVar, int i7) {
        int i8 = bVar.f21539a;
        if (i8 != 0 && i8 != 1 && i8 != 2) {
            if (i8 == 3) {
                H(bVar.f21541c, i7);
                return;
            } else if (i8 != 26) {
                J(bVar.f21542d, i7);
                return;
            }
        }
        I(bVar.f21542d, i7);
    }

    private b G(int i7, byte[] bArr, int i8, boolean z7) {
        int iE = E(bArr.length);
        I(bArr.length, b(iE));
        int iH = this.f21530a.h();
        this.f21530a.q(bArr, 0, bArr.length);
        if (z7) {
            this.f21530a.j((byte) 0);
        }
        return b.f(i7, iH, i8, iE);
    }

    private void H(double d7, int i7) {
        if (i7 == 4) {
            this.f21530a.i((float) d7);
        } else if (i7 == 8) {
            this.f21530a.c(d7);
        }
    }

    private void I(long j7, int i7) {
        if (i7 == 1) {
            this.f21530a.j((byte) j7);
            return;
        }
        if (i7 == 2) {
            this.f21530a.l((short) j7);
        } else if (i7 == 4) {
            this.f21530a.p((int) j7);
        } else {
            if (i7 != 8) {
                return;
            }
            this.f21530a.r(j7);
        }
    }

    private void J(long j7, int i7) {
        I((int) (((long) this.f21530a.h()) - j7), i7);
    }

    private b K(int i7, String str) {
        return G(i7, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    private int b(int i7) {
        int i8 = 1 << i7;
        int iQ = b.q(this.f21530a.h(), i8);
        while (true) {
            int i9 = iQ - 1;
            if (iQ == 0) {
                return i8;
            }
            this.f21530a.j((byte) 0);
            iQ = i9;
        }
    }

    private b c(int i7, int i8) {
        long j7 = i8;
        int iMax = Math.max(0, E(j7));
        int i9 = i7;
        while (i9 < this.f21531b.size()) {
            i9++;
            iMax = Math.max(iMax, b.i(4, 0, this.f21531b.get(i9).f21543e, this.f21530a.h(), i9));
        }
        int iB = b(iMax);
        I(j7, iB);
        int iH = this.f21530a.h();
        while (i7 < this.f21531b.size()) {
            int i10 = this.f21531b.get(i7).f21543e;
            J(this.f21531b.get(i7).f21543e, iB);
            i7++;
        }
        return new b(-1, FlexBuffers.q(4, 0), iMax, iH);
    }

    private b d(int i7, int i8, int i9, boolean z7, boolean z8, b bVar) {
        int i10;
        int iQ;
        int i11 = i9;
        long j7 = i11;
        int iMax = Math.max(0, E(j7));
        if (bVar != null) {
            iMax = Math.max(iMax, bVar.h(this.f21530a.h(), 0));
            i10 = 3;
        } else {
            i10 = 1;
        }
        int i12 = 4;
        int iMax2 = iMax;
        for (int i13 = i8; i13 < this.f21531b.size(); i13++) {
            iMax2 = Math.max(iMax2, this.f21531b.get(i13).h(this.f21530a.h(), i13 + i10));
            if (z7 && i13 == i8) {
                i12 = this.f21531b.get(i13).f21539a;
                if (!FlexBuffers.l(i12)) {
                    throw new FlexBuffers.FlexBufferException("TypedVector does not support this element type");
                }
            }
        }
        int i14 = i8;
        int iB = b(iMax2);
        if (bVar != null) {
            J(bVar.f21542d, iB);
            I(1 << bVar.f21540b, iB);
        }
        if (!z8) {
            I(j7, iB);
        }
        int iH = this.f21530a.h();
        for (int i15 = i14; i15 < this.f21531b.size(); i15++) {
            F(this.f21531b.get(i15), iB);
        }
        if (!z7) {
            while (i14 < this.f21531b.size()) {
                this.f21530a.j(this.f21531b.get(i14).s(iMax2));
                i14++;
            }
        }
        if (bVar != null) {
            iQ = 9;
        } else if (z7) {
            if (!z8) {
                i11 = 0;
            }
            iQ = FlexBuffers.q(i12, i11);
        } else {
            iQ = 10;
        }
        return new b(i7, iQ, iMax2, iH);
    }

    private int u(String str) {
        if (str == null) {
            return -1;
        }
        int iH = this.f21530a.h();
        if ((this.f21534e & 1) == 0) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.f21530a.q(bytes, 0, bytes.length);
            this.f21530a.j((byte) 0);
            this.f21532c.put(str, Integer.valueOf(iH));
            return iH;
        }
        Integer num = this.f21532c.get(str);
        if (num != null) {
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        this.f21530a.q(bytes2, 0, bytes2.length);
        this.f21530a.j((byte) 0);
        this.f21532c.put(str, Integer.valueOf(iH));
        return iH;
    }

    private void z(String str, long j7) {
        int iU = u(str);
        int iE = E(j7);
        this.f21531b.add(iE == 0 ? b.x(iU, (int) j7) : iE == 1 ? b.u(iU, (int) j7) : iE == 2 ? b.v(iU, (int) j7) : b.w(iU, j7));
    }

    public void B(BigInteger bigInteger) {
        A(null, bigInteger.longValue());
    }

    public int C() {
        return this.f21531b.size();
    }

    public int D() {
        return this.f21531b.size();
    }

    public int e(String str, int i7) {
        int iU = u(str);
        ArrayList<b> arrayList = this.f21531b;
        Collections.sort(arrayList.subList(i7, arrayList.size()), this.f21536g);
        b bVarD = d(iU, i7, this.f21531b.size() - i7, false, false, c(i7, this.f21531b.size() - i7));
        while (this.f21531b.size() > i7) {
            this.f21531b.remove(r0.size() - 1);
        }
        this.f21531b.add(bVarD);
        return (int) bVarD.f21542d;
    }

    public int f(String str, int i7, boolean z7, boolean z8) {
        b bVarD = d(u(str), i7, this.f21531b.size() - i7, z7, z8, null);
        while (this.f21531b.size() > i7) {
            this.f21531b.remove(r10.size() - 1);
        }
        this.f21531b.add(bVarD);
        return (int) bVarD.f21542d;
    }

    public ByteBuffer g() {
        int iB = b(this.f21531b.get(0).h(this.f21530a.h(), 0));
        F(this.f21531b.get(0), iB);
        this.f21530a.j(this.f21531b.get(0).r());
        this.f21530a.j((byte) iB);
        this.f21535f = true;
        return ByteBuffer.wrap(this.f21530a.e(), 0, this.f21530a.h());
    }

    public q h() {
        return this.f21530a;
    }

    public int i(String str, byte[] bArr) {
        b bVarG = G(u(str), bArr, 25, false);
        this.f21531b.add(bVarG);
        return (int) bVarG.f21542d;
    }

    public int j(byte[] bArr) {
        return i(null, bArr);
    }

    public void k(String str, boolean z7) {
        this.f21531b.add(b.g(u(str), z7));
    }

    public void l(boolean z7) {
        k(null, z7);
    }

    public void m(double d7) {
        o(null, d7);
    }

    public void n(float f7) {
        p(null, f7);
    }

    public void o(String str, double d7) {
        this.f21531b.add(b.k(u(str), d7));
    }

    public void p(String str, float f7) {
        this.f21531b.add(b.j(u(str), f7));
    }

    public void q(int i7) {
        s(null, i7);
    }

    public void r(long j7) {
        t(null, j7);
    }

    public void s(String str, int i7) {
        t(str, i7);
    }

    public void t(String str, long j7) {
        int iU = u(str);
        if (-128 <= j7 && j7 <= 127) {
            this.f21531b.add(b.o(iU, (int) j7));
            return;
        }
        if (-32768 <= j7 && j7 <= 32767) {
            this.f21531b.add(b.l(iU, (int) j7));
        } else if (-2147483648L > j7 || j7 > 2147483647L) {
            this.f21531b.add(b.n(iU, j7));
        } else {
            this.f21531b.add(b.m(iU, (int) j7));
        }
    }

    public int v(String str) {
        return w(null, str);
    }

    public int w(String str, String str2) {
        long j7;
        int iU = u(str);
        if ((this.f21534e & 2) != 0) {
            Integer num = this.f21533d.get(str2);
            if (num != null) {
                this.f21531b.add(b.f(iU, num.intValue(), 5, E(str2.length())));
                return num.intValue();
            }
            b bVarK = K(iU, str2);
            this.f21533d.put(str2, Integer.valueOf((int) bVarK.f21542d));
            this.f21531b.add(bVarK);
            j7 = bVarK.f21542d;
        } else {
            b bVarK2 = K(iU, str2);
            this.f21531b.add(bVarK2);
            j7 = bVarK2.f21542d;
        }
        return (int) j7;
    }

    public void x(int i7) {
        z(null, i7);
    }

    public void y(long j7) {
        z(null, j7);
    }

    public j() {
        this(256);
    }

    @Deprecated
    public j(ByteBuffer byteBuffer, int i7) {
        this(new C1948a(byteBuffer.array()), i7);
    }

    public j(q qVar, int i7) {
        this.f21531b = new ArrayList<>();
        this.f21532c = new HashMap<>();
        this.f21533d = new HashMap<>();
        this.f21535f = false;
        this.f21536g = new a();
        this.f21530a = qVar;
        this.f21534e = i7;
    }

    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final /* synthetic */ boolean f21538f = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f21539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f21540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final double f21541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f21542d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f21543e;

        b(int i7, int i8, int i9, long j7) {
            this.f21543e = i7;
            this.f21539a = i8;
            this.f21540b = i9;
            this.f21542d = j7;
            this.f21541c = Double.MIN_VALUE;
        }

        static b f(int i7, int i8, int i9, int i10) {
            return new b(i7, i9, i10, i8);
        }

        static b g(int i7, boolean z7) {
            return new b(i7, 26, 0, z7 ? 1L : 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int h(int i7, int i8) {
            return i(this.f21539a, this.f21540b, this.f21542d, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int i(int i7, int i8, long j7, int i9, int i10) {
            if (FlexBuffers.j(i7)) {
                return i8;
            }
            for (int i11 = 1; i11 <= 32; i11 *= 2) {
                int iE = j.E((int) (((long) ((q(i9, i11) + i9) + (i10 * i11))) - j7));
                if ((1 << iE) == i11) {
                    return iE;
                }
            }
            return 3;
        }

        static b j(int i7, float f7) {
            return new b(i7, 3, 2, f7);
        }

        static b k(int i7, double d7) {
            return new b(i7, 3, 3, d7);
        }

        static b l(int i7, int i8) {
            return new b(i7, 1, 1, i8);
        }

        static b m(int i7, int i8) {
            return new b(i7, 1, 2, i8);
        }

        static b n(int i7, long j7) {
            return new b(i7, 1, 3, j7);
        }

        static b o(int i7, int i8) {
            return new b(i7, 1, 0, i8);
        }

        private static byte p(int i7, int i8) {
            return (byte) (i7 | (i8 << 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int q(int i7, int i8) {
            return ((~i7) + 1) & (i8 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte r() {
            return s(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte s(int i7) {
            return p(t(i7), this.f21539a);
        }

        private int t(int i7) {
            return FlexBuffers.j(this.f21539a) ? Math.max(this.f21540b, i7) : this.f21540b;
        }

        static b u(int i7, int i8) {
            return new b(i7, 2, 1, i8);
        }

        static b v(int i7, int i8) {
            return new b(i7, 2, 2, i8);
        }

        static b w(int i7, long j7) {
            return new b(i7, 2, 3, j7);
        }

        static b x(int i7, int i8) {
            return new b(i7, 2, 0, i8);
        }

        b(int i7, int i8, int i9, double d7) {
            this.f21543e = i7;
            this.f21539a = i8;
            this.f21540b = i9;
            this.f21541c = d7;
            this.f21542d = Long.MIN_VALUE;
        }
    }

    public j(ByteBuffer byteBuffer) {
        this(byteBuffer, 1);
    }
}
