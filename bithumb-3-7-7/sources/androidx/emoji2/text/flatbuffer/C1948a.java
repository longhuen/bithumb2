package androidx.emoji2.text.flatbuffer;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.util.Arrays;
import kotlin.w0;

/* JADX INFO: renamed from: androidx.emoji2.text.flatbuffer.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1948a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f21487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21488b;

    public C1948a() {
        this(10);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void D(int i7, long j7) {
        d(i7 + 8);
        int i8 = (int) j7;
        byte[] bArr = this.f21487a;
        bArr[i7] = (byte) (i8 & 255);
        bArr[i7 + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i8 >> 24) & 255);
        int i9 = (int) (j7 >> 32);
        bArr[i7 + 4] = (byte) (i9 & 255);
        bArr[i7 + 5] = (byte) ((i9 >> 8) & 255);
        bArr[i7 + 6] = (byte) ((i9 >> 16) & 255);
        bArr[i7 + 7] = (byte) ((i9 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q, androidx.emoji2.text.flatbuffer.p
    public int a() {
        return this.f21488b;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void b(int i7, byte[] bArr, int i8, int i9) {
        d((i9 - i8) + i7);
        System.arraycopy(bArr, i8, this.f21487a, i7, i9);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void c(double d7) {
        w(this.f21488b, d7);
        this.f21488b += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public boolean d(int i7) {
        byte[] bArr = this.f21487a;
        if (bArr.length > i7) {
            return true;
        }
        int length = bArr.length;
        this.f21487a = Arrays.copyOf(bArr, length + (length >> 1));
        return true;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte[] e() {
        return this.f21487a;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public String f(int i7, int i8) {
        return A.g(this.f21487a, i7, i8);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void g(int i7, byte b7) {
        d(i7 + 1);
        this.f21487a[i7] = b7;
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public byte get(int i7) {
        return this.f21487a[i7];
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public double getDouble(int i7) {
        return Double.longBitsToDouble(getLong(i7));
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public float getFloat(int i7) {
        return Float.intBitsToFloat(getInt(i7));
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public int getInt(int i7) {
        byte[] bArr = this.f21487a;
        return (bArr[i7] & w0.f144910d) | (bArr[i7 + 3] << oms_ab.f122600i) | ((bArr[i7 + 2] & w0.f144910d) << 16) | ((bArr[i7 + 1] & w0.f144910d) << 8);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public long getLong(int i7) {
        byte[] bArr = this.f21487a;
        int i8 = i7 + 6;
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i8]) & 255) << 48) | (((long) bArr[i7 + 7]) << 56);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public short getShort(int i7) {
        byte[] bArr = this.f21487a;
        return (short) ((bArr[i7] & w0.f144910d) | (bArr[i7 + 1] << 8));
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public int h() {
        return this.f21488b;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void i(float f7) {
        n(this.f21488b, f7);
        this.f21488b += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void j(byte b7) {
        g(this.f21488b, b7);
        this.f21488b++;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void k(int i7, int i8) {
        d(i7 + 4);
        byte[] bArr = this.f21487a;
        bArr[i7] = (byte) (i8 & 255);
        bArr[i7 + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i8 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void l(short s7) {
        m(this.f21488b, s7);
        this.f21488b += 2;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void m(int i7, short s7) {
        d(i7 + 2);
        byte[] bArr = this.f21487a;
        bArr[i7] = (byte) (s7 & 255);
        bArr[i7 + 1] = (byte) ((s7 >> 8) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void n(int i7, float f7) {
        d(i7 + 4);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f7);
        byte[] bArr = this.f21487a;
        bArr[i7] = (byte) (iFloatToRawIntBits & 255);
        bArr[i7 + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i7 + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i7 + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void o(boolean z7) {
        u(this.f21488b, z7);
        this.f21488b++;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void p(int i7) {
        k(this.f21488b, i7);
        this.f21488b += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void q(byte[] bArr, int i7, int i8) {
        b(this.f21488b, bArr, i7, i8);
        this.f21488b += i8;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void r(long j7) {
        D(this.f21488b, j7);
        this.f21488b += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void u(int i7, boolean z7) {
        g(i7, z7 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.q
    public void w(int i7, double d7) {
        d(i7 + 8);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d7);
        int i8 = (int) jDoubleToRawLongBits;
        byte[] bArr = this.f21487a;
        bArr[i7] = (byte) (i8 & 255);
        bArr[i7 + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i8 >> 24) & 255);
        int i9 = (int) (jDoubleToRawLongBits >> 32);
        bArr[i7 + 4] = (byte) (i9 & 255);
        bArr[i7 + 5] = (byte) ((i9 >> 8) & 255);
        bArr[i7 + 6] = (byte) ((i9 >> 16) & 255);
        bArr[i7 + 7] = (byte) ((i9 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.p
    public boolean x(int i7) {
        return this.f21487a[i7] != 0;
    }

    public C1948a(int i7) {
        this(new byte[i7]);
    }

    public C1948a(byte[] bArr) {
        this.f21487a = bArr;
        this.f21488b = 0;
    }

    public C1948a(byte[] bArr, int i7) {
        this.f21487a = bArr;
        this.f21488b = i7;
    }
}
