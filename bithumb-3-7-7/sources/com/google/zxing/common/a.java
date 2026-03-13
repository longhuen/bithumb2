package com.google.zxing.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f103750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f103751b;

    public a() {
        this.f103751b = 0;
        this.f103750a = new int[1];
    }

    private void f(int i7) {
        if (i7 > (this.f103750a.length << 5)) {
            int[] iArrO = o(i7);
            int[] iArr = this.f103750a;
            System.arraycopy(iArr, 0, iArrO, 0, iArr.length);
            this.f103750a = iArrO;
        }
    }

    private static int[] o(int i7) {
        return new int[(i7 + 31) / 32];
    }

    public void a(boolean z7) {
        f(this.f103751b + 1);
        if (z7) {
            int[] iArr = this.f103750a;
            int i7 = this.f103751b;
            int i8 = i7 / 32;
            iArr[i8] = (1 << (i7 & 31)) | iArr[i8];
        }
        this.f103751b++;
    }

    public void b(a aVar) {
        int i7 = aVar.f103751b;
        f(this.f103751b + i7);
        for (int i8 = 0; i8 < i7; i8++) {
            a(aVar.h(i8));
        }
    }

    public void c(int i7, int i8) {
        if (i8 < 0 || i8 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        f(this.f103751b + i8);
        while (i8 > 0) {
            boolean z7 = true;
            if (((i7 >> (i8 - 1)) & 1) != 1) {
                z7 = false;
            }
            a(z7);
            i8--;
        }
    }

    public void d() {
        int length = this.f103750a.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f103750a[i7] = 0;
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f103750a.clone(), this.f103751b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f103751b == aVar.f103751b && Arrays.equals(this.f103750a, aVar.f103750a);
    }

    public void g(int i7) {
        int[] iArr = this.f103750a;
        int i8 = i7 / 32;
        iArr[i8] = (1 << (i7 & 31)) ^ iArr[i8];
    }

    public boolean h(int i7) {
        return ((1 << (i7 & 31)) & this.f103750a[i7 / 32]) != 0;
    }

    public int hashCode() {
        return (this.f103751b * 31) + Arrays.hashCode(this.f103750a);
    }

    public int[] i() {
        return this.f103750a;
    }

    public int j(int i7) {
        int i8 = this.f103751b;
        if (i7 >= i8) {
            return i8;
        }
        int i9 = i7 / 32;
        int i10 = (~((1 << (i7 & 31)) - 1)) & this.f103750a[i9];
        while (i10 == 0) {
            i9++;
            int[] iArr = this.f103750a;
            if (i9 == iArr.length) {
                return this.f103751b;
            }
            i10 = iArr[i9];
        }
        int iNumberOfTrailingZeros = (i9 << 5) + Integer.numberOfTrailingZeros(i10);
        int i11 = this.f103751b;
        return iNumberOfTrailingZeros > i11 ? i11 : iNumberOfTrailingZeros;
    }

    public int k(int i7) {
        int i8 = this.f103751b;
        if (i7 >= i8) {
            return i8;
        }
        int i9 = i7 / 32;
        int i10 = (~((1 << (i7 & 31)) - 1)) & (~this.f103750a[i9]);
        while (i10 == 0) {
            i9++;
            int[] iArr = this.f103750a;
            if (i9 == iArr.length) {
                return this.f103751b;
            }
            i10 = ~iArr[i9];
        }
        int iNumberOfTrailingZeros = (i9 << 5) + Integer.numberOfTrailingZeros(i10);
        int i11 = this.f103751b;
        return iNumberOfTrailingZeros > i11 ? i11 : iNumberOfTrailingZeros;
    }

    public int l() {
        return this.f103751b;
    }

    public int m() {
        return (this.f103751b + 7) / 8;
    }

    public boolean n(int i7, int i8, boolean z7) {
        if (i8 < i7 || i7 < 0 || i8 > this.f103751b) {
            throw new IllegalArgumentException();
        }
        if (i8 == i7) {
            return true;
        }
        int i9 = i8 - 1;
        int i10 = i7 / 32;
        int i11 = i9 / 32;
        int i12 = i10;
        while (i12 <= i11) {
            int i13 = (2 << (i12 >= i11 ? 31 & i9 : 31)) - (1 << (i12 > i10 ? 0 : i7 & 31));
            int i14 = this.f103750a[i12] & i13;
            if (!z7) {
                i13 = 0;
            }
            if (i14 != i13) {
                return false;
            }
            i12++;
        }
        return true;
    }

    public void p() {
        int[] iArr = new int[this.f103750a.length];
        int i7 = (this.f103751b - 1) / 32;
        int i8 = i7 + 1;
        for (int i9 = 0; i9 < i8; i9++) {
            long j7 = this.f103750a[i9];
            long j8 = ((j7 & 1431655765) << 1) | ((j7 >> 1) & 1431655765);
            long j9 = ((j8 & 858993459) << 2) | ((j8 >> 2) & 858993459);
            long j10 = ((j9 & 252645135) << 4) | ((j9 >> 4) & 252645135);
            long j11 = ((j10 & 16711935) << 8) | ((j10 >> 8) & 16711935);
            iArr[i7 - i9] = (int) (((j11 & okhttp3.internal.ws.g.f150449t) << 16) | ((j11 >> 16) & okhttp3.internal.ws.g.f150449t));
        }
        int i10 = this.f103751b;
        int i11 = i8 << 5;
        if (i10 != i11) {
            int i12 = i11 - i10;
            int i13 = iArr[0] >>> i12;
            for (int i14 = 1; i14 < i8; i14++) {
                int i15 = iArr[i14];
                iArr[i14 - 1] = i13 | (i15 << (32 - i12));
                i13 = i15 >>> i12;
            }
            iArr[i7] = i13;
        }
        this.f103750a = iArr;
    }

    public void q(int i7) {
        int[] iArr = this.f103750a;
        int i8 = i7 / 32;
        iArr[i8] = (1 << (i7 & 31)) | iArr[i8];
    }

    public void r(int i7, int i8) {
        this.f103750a[i7 / 32] = i8;
    }

    public void s(int i7, int i8) {
        if (i8 < i7 || i7 < 0 || i8 > this.f103751b) {
            throw new IllegalArgumentException();
        }
        if (i8 == i7) {
            return;
        }
        int i9 = i8 - 1;
        int i10 = i7 / 32;
        int i11 = i9 / 32;
        int i12 = i10;
        while (i12 <= i11) {
            int i13 = 31;
            int i14 = i12 > i10 ? 0 : i7 & 31;
            if (i12 >= i11) {
                i13 = 31 & i9;
            }
            int i15 = (2 << i13) - (1 << i14);
            int[] iArr = this.f103750a;
            iArr[i12] = i15 | iArr[i12];
            i12++;
        }
    }

    public void t(int i7, byte[] bArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < 8; i12++) {
                if (h(i7)) {
                    i11 |= 1 << (7 - i12);
                }
                i7++;
            }
            bArr[i8 + i10] = (byte) i11;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f103751b);
        for (int i7 = 0; i7 < this.f103751b; i7++) {
            if ((i7 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(h(i7) ? 'X' : org.apache.commons.lang3.k.f151057a);
        }
        return sb.toString();
    }

    public void u(a aVar) {
        if (this.f103751b != aVar.f103751b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i7 = 0;
        while (true) {
            int[] iArr = this.f103750a;
            if (i7 >= iArr.length) {
                return;
            }
            iArr[i7] = iArr[i7] ^ aVar.f103750a[i7];
            i7++;
        }
    }

    public a(int i7) {
        this.f103751b = i7;
        this.f103750a = o(i7);
    }

    a(int[] iArr, int i7) {
        this.f103750a = iArr;
        this.f103751b = i7;
    }
}
