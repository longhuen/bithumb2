package com.raonsecure.oms.asm.utility;

import kotlin.w0;

/* JADX INFO: loaded from: classes5.dex */
class oms_cc extends oms_oc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f122348c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f122349f = -2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f122351o;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int[] f122352u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f122353v;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f122350s = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f122347b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    public oms_cc(int i7, byte[] bArr) {
        super.f122354u = bArr;
        this.f122352u = (i7 & 8) == 0 ? f122350s : f122347b;
        this.f122351o = 0;
        this.f122353v = 0;
    }

    @Override // com.raonsecure.oms.asm.utility.oms_oc
    public int L(int i7) {
        return ((i7 * 3) / 4) + 10;
    }

    @Override // com.raonsecure.oms.asm.utility.oms_oc
    public boolean L(byte[] bArr, int i7, int i8, boolean z7) {
        int i9 = this.f122351o;
        if (i9 == 6) {
            return false;
        }
        int i10 = i8 + i7;
        int i11 = this.f122353v;
        byte[] bArr2 = super.f122354u;
        int[] iArr = this.f122352u;
        int i12 = i11;
        int i13 = 0;
        int i14 = i9;
        int i15 = i7;
        while (i15 < i10) {
            if (i14 == 0) {
                while (true) {
                    int i16 = i15 + 4;
                    if (i16 > i10 || (i12 = (iArr[bArr[i15] & w0.f144910d] << 18) | (iArr[bArr[i15 + 1] & w0.f144910d] << 12) | (iArr[bArr[i15 + 2] & w0.f144910d] << 6) | iArr[bArr[i15 + 3] & w0.f144910d]) < 0) {
                        break;
                    }
                    bArr2[i13 + 2] = (byte) i12;
                    bArr2[i13 + 1] = (byte) (i12 >> 8);
                    bArr2[i13] = (byte) (i12 >> 16);
                    i15 = i16;
                    i13 += 3;
                }
                if (i15 >= i10) {
                    break;
                }
            }
            int i17 = bArr[i15] & w0.f144910d;
            i15++;
            int i18 = iArr[i17];
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 != 2) {
                        if (i14 != 3) {
                            if (i14 != 4) {
                                if (i14 == 5 && i18 != -1) {
                                    this.f122351o = 6;
                                    return false;
                                }
                            } else if (i18 == -2) {
                                i14++;
                            } else if (i18 != -1) {
                                this.f122351o = 6;
                                return false;
                            }
                        } else if (i18 >= 0) {
                            i12 = (i12 << 6) | i18;
                            bArr2[i13 + 2] = (byte) i12;
                            bArr2[i13 + 1] = (byte) (i12 >> 8);
                            bArr2[i13] = (byte) (i12 >> 16);
                            i13 += 3;
                            i14 = 0;
                        } else if (i18 == -2) {
                            bArr2[i13 + 1] = (byte) (i12 >> 2);
                            bArr2[i13] = (byte) (i12 >> 10);
                            i13 += 2;
                            i14 = 5;
                        } else if (i18 != -1) {
                            this.f122351o = 6;
                            return false;
                        }
                    } else if (i18 >= 0) {
                        i14++;
                        i12 = (i12 << 6) | i18;
                    } else if (i18 == -2) {
                        bArr2[i13] = (byte) (i12 >> 4);
                        i13++;
                        i14 = 4;
                    } else if (i18 != -1) {
                        this.f122351o = 6;
                        return false;
                    }
                } else if (i18 >= 0) {
                    i14++;
                    i12 = (i12 << 6) | i18;
                } else if (i18 != -1) {
                    this.f122351o = 6;
                    return false;
                }
            } else if (i18 >= 0) {
                i14++;
                i12 = i18;
            } else if (i18 != -1) {
                this.f122351o = 6;
                return false;
            }
        }
        if (!z7) {
            this.f122351o = i14;
            this.f122353v = i12;
            this.f122355x = i13;
            return true;
        }
        if (i14 == 1) {
            this.f122351o = 6;
            return false;
        }
        if (i14 == 2) {
            bArr2[i13] = (byte) (i12 >> 4);
            i13++;
        } else if (i14 == 3) {
            int i19 = i13 + 1;
            bArr2[i13] = (byte) (i12 >> 10);
            i13 += 2;
            bArr2[i19] = (byte) (i12 >> 2);
        } else if (i14 == 4) {
            this.f122351o = 6;
            return false;
        }
        this.f122351o = i14;
        this.f122355x = i13;
        return true;
    }
}
