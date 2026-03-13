package com.google.zxing.common;

import com.scichart.core.utility.r;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f103753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f103754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f103755d;

    public b(int i7) {
        this(i7, i7);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f103753b * (this.f103752a + 1));
        for (int i7 = 0; i7 < this.f103753b; i7++) {
            for (int i8 = 0; i8 < this.f103752a; i8++) {
                sb.append(e(i8, i7) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public static b m(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        boolean[] zArr = new boolean[str.length()];
        int length = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = -1;
        int i10 = 0;
        while (length < str.length()) {
            if (str.charAt(length) == '\n' || str.charAt(length) == '\r') {
                if (i7 > i8) {
                    if (i9 == -1) {
                        i9 = i7 - i8;
                    } else if (i7 - i8 != i9) {
                        throw new IllegalArgumentException("row lengths do not match");
                    }
                    i10++;
                    i8 = i7;
                }
                length++;
            } else {
                if (str.substring(length, str2.length() + length).equals(str2)) {
                    length += str2.length();
                    zArr[i7] = true;
                } else {
                    if (!str.substring(length, str3.length() + length).equals(str3)) {
                        throw new IllegalArgumentException("illegal character encountered: " + str.substring(length));
                    }
                    length += str3.length();
                    zArr[i7] = false;
                }
                i7++;
            }
        }
        if (i7 > i8) {
            if (i9 == -1) {
                i9 = i7 - i8;
            } else if (i7 - i8 != i9) {
                throw new IllegalArgumentException("row lengths do not match");
            }
            i10++;
        }
        b bVar = new b(i9, i10);
        for (int i11 = 0; i11 < i7; i11++) {
            if (zArr[i11]) {
                bVar.o(i11 % i9, i11 / i9);
            }
        }
        return bVar;
    }

    public void b() {
        int length = this.f103755d.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f103755d[i7] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f103752a, this.f103753b, this.f103754c, (int[]) this.f103755d.clone());
    }

    public void d(int i7, int i8) {
        int i9 = (i8 * this.f103754c) + (i7 / 32);
        int[] iArr = this.f103755d;
        iArr[i9] = (1 << (i7 & 31)) ^ iArr[i9];
    }

    public boolean e(int i7, int i8) {
        return ((this.f103755d[(i8 * this.f103754c) + (i7 / 32)] >>> (i7 & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f103752a == bVar.f103752a && this.f103753b == bVar.f103753b && this.f103754c == bVar.f103754c && Arrays.equals(this.f103755d, bVar.f103755d);
    }

    public int[] f() {
        int length = this.f103755d.length - 1;
        while (length >= 0 && this.f103755d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i7 = this.f103754c;
        int i8 = length / i7;
        int i9 = (length % i7) << 5;
        int i10 = 31;
        while ((this.f103755d[length] >>> i10) == 0) {
            i10--;
        }
        return new int[]{i9 + i10, i8};
    }

    public int[] g() {
        int i7 = this.f103752a;
        int i8 = this.f103753b;
        int i9 = -1;
        int i10 = -1;
        for (int i11 = 0; i11 < this.f103753b; i11++) {
            int i12 = 0;
            while (true) {
                int i13 = this.f103754c;
                if (i12 < i13) {
                    int i14 = this.f103755d[(i13 * i11) + i12];
                    if (i14 != 0) {
                        if (i11 < i8) {
                            i8 = i11;
                        }
                        if (i11 > i10) {
                            i10 = i11;
                        }
                        int i15 = i12 << 5;
                        if (i15 < i7) {
                            int i16 = 0;
                            while ((i14 << (31 - i16)) == 0) {
                                i16++;
                            }
                            int i17 = i16 + i15;
                            if (i17 < i7) {
                                i7 = i17;
                            }
                        }
                        if (i15 + 31 > i9) {
                            int i18 = 31;
                            while ((i14 >>> i18) == 0) {
                                i18--;
                            }
                            int i19 = i15 + i18;
                            if (i19 > i9) {
                                i9 = i19;
                            }
                        }
                    }
                    i12++;
                }
            }
        }
        if (i9 < i7 || i10 < i8) {
            return null;
        }
        return new int[]{i7, i8, (i9 - i7) + 1, (i10 - i8) + 1};
    }

    public int h() {
        return this.f103753b;
    }

    public int hashCode() {
        int i7 = this.f103752a;
        return (((((((i7 * 31) + i7) * 31) + this.f103753b) * 31) + this.f103754c) * 31) + Arrays.hashCode(this.f103755d);
    }

    public a i(int i7, a aVar) {
        if (aVar == null || aVar.l() < this.f103752a) {
            aVar = new a(this.f103752a);
        } else {
            aVar.d();
        }
        int i8 = i7 * this.f103754c;
        for (int i9 = 0; i9 < this.f103754c; i9++) {
            aVar.r(i9 << 5, this.f103755d[i8 + i9]);
        }
        return aVar;
    }

    public int j() {
        return this.f103754c;
    }

    public int[] k() {
        int[] iArr;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            iArr = this.f103755d;
            if (i8 >= iArr.length || iArr[i8] != 0) {
                break;
            }
            i8++;
        }
        if (i8 == iArr.length) {
            return null;
        }
        int i9 = this.f103754c;
        int i10 = i8 / i9;
        int i11 = (i8 % i9) << 5;
        while ((iArr[i8] << (31 - i7)) == 0) {
            i7++;
        }
        return new int[]{i11 + i7, i10};
    }

    public int l() {
        return this.f103752a;
    }

    public void n() {
        int iL = l();
        int iH = h();
        a aVar = new a(iL);
        a aVar2 = new a(iL);
        for (int i7 = 0; i7 < (iH + 1) / 2; i7++) {
            aVar = i(i7, aVar);
            int i8 = (iH - 1) - i7;
            aVar2 = i(i8, aVar2);
            aVar.p();
            aVar2.p();
            q(i7, aVar2);
            q(i8, aVar);
        }
    }

    public void o(int i7, int i8) {
        int i9 = (i8 * this.f103754c) + (i7 / 32);
        int[] iArr = this.f103755d;
        iArr[i9] = (1 << (i7 & 31)) | iArr[i9];
    }

    public void p(int i7, int i8, int i9, int i10) {
        if (i8 < 0 || i7 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i10 <= 0 || i9 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i11 = i9 + i7;
        int i12 = i10 + i8;
        if (i12 > this.f103753b || i11 > this.f103752a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i8 < i12) {
            int i13 = this.f103754c * i8;
            for (int i14 = i7; i14 < i11; i14++) {
                int[] iArr = this.f103755d;
                int i15 = (i14 / 32) + i13;
                iArr[i15] = iArr[i15] | (1 << (i14 & 31));
            }
            i8++;
        }
    }

    public void q(int i7, a aVar) {
        int[] iArrI = aVar.i();
        int[] iArr = this.f103755d;
        int i8 = this.f103754c;
        System.arraycopy(iArrI, 0, iArr, i7 * i8, i8);
    }

    public String r(String str, String str2) {
        return a(str, str2, r.f125598a);
    }

    @Deprecated
    public String s(String str, String str2, String str3) {
        return a(str, str2, str3);
    }

    public void t(int i7, int i8) {
        int i9 = (i8 * this.f103754c) + (i7 / 32);
        int[] iArr = this.f103755d;
        iArr[i9] = (~(1 << (i7 & 31))) & iArr[i9];
    }

    public String toString() {
        return r("X ", "  ");
    }

    public void u(b bVar) {
        if (this.f103752a != bVar.l() || this.f103753b != bVar.h() || this.f103754c != bVar.j()) {
            throw new IllegalArgumentException("input matrix dimensions do not match");
        }
        a aVar = new a((this.f103752a / 32) + 1);
        for (int i7 = 0; i7 < this.f103753b; i7++) {
            int i8 = this.f103754c * i7;
            int[] iArrI = bVar.i(i7, aVar).i();
            for (int i9 = 0; i9 < this.f103754c; i9++) {
                int[] iArr = this.f103755d;
                int i10 = i8 + i9;
                iArr[i10] = iArr[i10] ^ iArrI[i9];
            }
        }
    }

    public b(int i7, int i8) {
        if (i7 <= 0 || i8 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f103752a = i7;
        this.f103753b = i8;
        int i9 = (i7 + 31) / 32;
        this.f103754c = i9;
        this.f103755d = new int[i9 * i8];
    }

    private b(int i7, int i8, int i9, int[] iArr) {
        this.f103752a = i7;
        this.f103753b = i8;
        this.f103754c = i9;
        this.f103755d = iArr;
    }
}
