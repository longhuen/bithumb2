package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f150966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f150967b;

    public c(int i7) {
        this.f150966a = i7;
        int i8 = 0;
        if (i7 != 0) {
            while ((i7 & 1) == 0) {
                i8++;
                i7 >>= 1;
            }
        }
        this.f150967b = i8;
    }

    public int a(int i7) {
        return i7 & (~this.f150966a);
    }

    public byte b(byte b7) {
        return (byte) a(b7);
    }

    public short c(short s7) {
        return (short) a(s7);
    }

    public int d(int i7) {
        return i7 & this.f150966a;
    }

    public short e(short s7) {
        return (short) d(s7);
    }

    public short f(short s7) {
        return (short) g(s7);
    }

    public int g(int i7) {
        return d(i7) >> this.f150967b;
    }

    public boolean h(int i7) {
        int i8 = this.f150966a;
        return (i7 & i8) == i8;
    }

    public boolean i(int i7) {
        return (i7 & this.f150966a) != 0;
    }

    public int j(int i7) {
        return i7 | this.f150966a;
    }

    public int k(int i7, boolean z7) {
        return z7 ? j(i7) : a(i7);
    }

    public byte l(byte b7) {
        return (byte) j(b7);
    }

    public byte m(byte b7, boolean z7) {
        return z7 ? l(b7) : b(b7);
    }

    public short n(short s7) {
        return (short) j(s7);
    }

    public short o(short s7, boolean z7) {
        return z7 ? n(s7) : c(s7);
    }

    public short p(short s7, short s8) {
        return (short) q(s7, s8);
    }

    public int q(int i7, int i8) {
        int i9 = this.f150966a;
        return (i7 & (~i9)) | ((i8 << this.f150967b) & i9);
    }
}
