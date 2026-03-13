package com.raonsecure.oms.auth.utility.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class oms_za {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f122961c = 65535;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f122962f = 64;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f122963u = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f122964v = 65;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f122965w = 32;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f122966x = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f122967z = 65;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f122969e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f122971o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f122972q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f122974s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f122975t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f122968b = new int[65];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int[] f122973r = new int[65];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f122970i = new int[131];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int[] f122976y = new int[66];

    public static int m(int[] iArr, int i7) {
        int i8;
        while (true) {
            i8 = iArr[i7 - 1];
            if (i8 != 0 || i7 < 0) {
                break;
            }
            i7--;
        }
        return ((-16777216) & i8) != 0 ? i7 << 2 : (16711680 & i8) != 0 ? (i7 << 2) - 1 : (65280 & i8) != 0 ? (i7 << 2) - 2 : (i7 << 2) - 3;
    }

    public int L(int i7, int i8, int i9, int i10) {
        int i11 = i8 & Integer.MIN_VALUE;
        for (int i12 = 1; i12 <= 32; i12++) {
            i8 = (i8 << 1) ^ ((i9 >>> (32 - i12)) & 1);
            i7 <<= 1;
            if (i11 != 0) {
                i7 ^= 1;
                i8 -= i10;
                i11 = 0;
            }
            if ((i8 & Integer.MIN_VALUE) != 0) {
                if ((((long) i8) & 4294967295L) >= (4294967295L & ((long) i10))) {
                    i7 ^= 1;
                    i8 -= i10;
                } else {
                    i11 = 1;
                }
            }
        }
        return i7;
    }

    public int j(int[] iArr, int i7, int[] iArr2, int i8) {
        if (i7 > i8) {
            return 1;
        }
        if (i7 < i8) {
            return -1;
        }
        for (int i9 = i7 - 1; i9 >= 0; i9--) {
            int i10 = iArr[i9];
            long j7 = ((long) i10) & 4294967295L;
            int i11 = iArr2[i9];
            if (j7 > (((long) i11) & 4294967295L)) {
                return 1;
            }
            if ((((long) i10) & 4294967295L) < (4294967295L & ((long) i11))) {
                return -1;
            }
        }
        return 0;
    }

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'H');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'V');
        }
        return new String(cArr);
    }

    public int j(int[] iArr, int[] iArr2) {
        return L(iArr, iArr.length, iArr2, iArr2.length);
    }

    public int m(int[] iArr, int i7, int[] iArr2, int i8) {
        L();
        if (i7 < i8) {
            iArr2 = iArr;
            iArr = iArr2;
            i8 = i7;
            i7 = i8;
        }
        int i9 = i7 + 1;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            L(iArr2[i10], i11);
            int i12 = this.f122971o;
            int i13 = this.f122972q;
            L(iArr[i10], i12);
            this.f122973r[i10] = this.f122971o;
            i10++;
            i11 = this.f122972q + i13;
        }
        while (i10 < i7) {
            L(iArr[i10], i11);
            this.f122973r[i10] = this.f122971o;
            i10++;
            i11 = this.f122972q;
        }
        if (i11 != 0) {
            this.f122973r[i10] = i11;
        } else {
            this.f122973r[i10] = 0;
        }
        while (this.f122973r[i9 - 1] == 0 && i9 > 1) {
            i9--;
        }
        return i9;
    }

    void L() {
        this.f122971o = 0;
        this.f122972q = 0;
        this.f122975t = 0;
        this.f122974s = 0;
        this.f122969e = 0;
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public int[] m815j(int[] iArr, int[] iArr2) {
        return m812L(iArr, iArr.length, iArr2, iArr2.length);
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public int[] m814j(int[] iArr, int i7, int[] iArr2, int i8) {
        if (j(iArr, i7, iArr2, i8) < 0) {
            int[] iArr3 = new int[i7];
            System.arraycopy(iArr, 0, iArr3, 0, i7);
            return iArr3;
        }
        m815j(iArr, iArr2);
        int[] iArr4 = new int[i8];
        System.arraycopy(this.f122976y, 0, iArr4, 0, i8);
        return iArr4;
    }

    public void L(int i7, int i8) {
        int i9 = (int) ((((long) i7) & 4294967295L) + (4294967295L & ((long) i8)));
        this.f122975t = i9;
        this.f122972q = ((i7 & i8) | ((i7 ^ i8) & (~i9))) >>> 31;
        this.f122971o = i9;
    }

    public int j(int[] iArr, int i7) {
        int i8;
        int[] iArr2 = new int[33];
        int[] iArr3 = new int[131];
        int i9 = i7 >>> 1;
        for (int i10 = 0; i10 < 131; i10++) {
            iArr3[i10] = 0;
        }
        int i11 = 0;
        while (true) {
            i8 = i7 * 2;
            if (i11 >= i8) {
                break;
            }
            this.f122970i[i11] = 0;
            i11++;
        }
        int i12 = i9 * 2;
        System.arraycopy(m811L(iArr, i9), 0, this.f122970i, 0, i12);
        int[] iArr4 = new int[i9];
        System.arraycopy(iArr, i9, iArr4, 0, i9);
        System.arraycopy(m811L(iArr4, i9), 0, this.f122970i, i7, i12);
        if (j(iArr, i9, iArr4, i9) >= 0) {
            System.arraycopy(this.f122968b, 0, iArr2, 0, L(iArr, i9, iArr4, i9));
        } else {
            System.arraycopy(this.f122968b, 0, iArr2, 0, L(iArr4, i9, iArr, i9));
        }
        int i13 = i7 + i9;
        int[] iArr5 = new int[i13];
        System.arraycopy(this.f122970i, i7, iArr5, 0, i7);
        int iM = m(this.f122970i, i7, iArr5, i7);
        System.arraycopy(this.f122973r, 0, iArr3, 0, iM);
        System.arraycopy(this.f122970i, i9, iArr5, 0, i13);
        System.arraycopy(this.f122973r, 0, this.f122970i, i9, m(iArr5, i13, iArr3, iM));
        System.arraycopy(m811L(iArr2, i9), 0, iArr3, 0, i12);
        System.arraycopy(this.f122970i, i9, iArr5, 0, i13);
        System.arraycopy(this.f122968b, 0, this.f122970i, i9, L(iArr5, i13, iArr3, i12));
        return i8;
    }

    public void L(int i7, int i8, int i9) {
        int i10 = i7 >>> 16;
        int i11 = i7 & 65535;
        int i12 = i8 >>> 16;
        int i13 = i8 & 65535;
        int i14 = (int) ((((long) (i11 * i13)) & 4294967295L) + ((long) (i9 & 65535)));
        int i15 = i13 * i10;
        int i16 = i11 * i12;
        int i17 = i10 * i12;
        int i18 = (i14 >>> 16) + (i15 & 65535) + (i16 & 65535) + (i9 >>> 16);
        this.f122974s = (i18 << 16) ^ (65535 & i14);
        this.f122969e = (int) ((((long) i17) & 4294967295L) + ((long) (i18 >>> 16)) + ((long) (i15 >>> 16)) + ((long) (i16 >>> 16)));
    }

    public int L(int[] iArr, int[] iArr2) {
        return j(iArr, iArr.length, iArr2, iArr2.length);
    }

    public int L(int[] iArr, int i7, int[] iArr2, int i8) {
        L();
        int iJ = j(iArr, i7, iArr2, i8);
        if (iJ != 1) {
            if (iJ != 0) {
                return -1;
            }
            this.f122968b[0] = 0;
            return 1;
        }
        int i9 = 0;
        int i10 = 1;
        while (i9 < i8) {
            L(~iArr2[i9], i10);
            int i11 = this.f122971o;
            int i12 = this.f122972q;
            L(iArr[i9], i11);
            this.f122968b[i9] = this.f122971o;
            i9++;
            i10 = this.f122972q + i12;
        }
        while (i9 < i7) {
            this.f122968b[i9] = i10 != 0 ? iArr[i9] : iArr[i9] - 1;
            i10 = (i10 == 0 && iArr[i9] == 0) ? 0 : 1;
            i9++;
        }
        while (this.f122968b[i7 - 1] == 0 && i7 > 1) {
            i7--;
        }
        return i7;
    }

    public int m(int[] iArr, int[] iArr2) {
        return m(iArr, iArr.length, iArr, iArr.length);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public int[] m816m(int[] iArr, int i7, int[] iArr2, int i8) {
        int[] iArr3 = new int[i7 + i8];
        L();
        int i9 = 0;
        while (i9 < i7) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < i8) {
                int i12 = i9 + i10;
                L(iArr[i9], iArr2[i10], iArr3[i12]);
                int i13 = this.f122974s;
                int i14 = this.f122969e;
                L(i13, i11);
                iArr3[i12] = this.f122971o;
                i10++;
                i11 = this.f122972q + i14;
            }
            int i15 = i9 + i8;
            i9++;
            iArr3[i15] = i11;
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public int[] m817m(int[] iArr, int[] iArr2) {
        return m817m(iArr, iArr2);
    }

    public int[] m(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        int i10;
        int[] iArrM = new int[66];
        int iL = L(iArr3, i9);
        System.arraycopy(m(this.f122970i, iArr3, iL, i9), 0, iArrM, 0, i9);
        int i11 = i8;
        while (true) {
            i10 = i11 - 1;
            if (iArr2[i10] != 0) {
                break;
            }
            i11--;
        }
        int i12 = 31;
        while ((((long) iArr2[i10]) & (1 << i12)) == 0) {
            i12--;
        }
        while (i10 >= 0) {
            for (int i13 = i12 - 1; i13 >= 0; i13--) {
                iArrM = m(this.f122970i, iArr3, iL, i9);
                if ((((long) iArr2[i10]) & (1 << i13)) != 0) {
                    iArrM = m(this.f122970i, iArr3, iL, i9);
                }
            }
            i10--;
            i12 = 32;
        }
        for (int i14 = 0; i14 < 131; i14++) {
            this.f122970i[i14] = 0;
        }
        System.arraycopy(iArrM, 0, this.f122970i, 0, i9);
        return m(this.f122970i, iArr3, iL, i9);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public int[] m812L(int[] iArr, int i7, int[] iArr2, int i8) {
        int i9;
        int i10;
        int i11;
        int[] iArr3 = new int[66];
        int[] iArr4 = new int[131];
        int[] iArr5 = new int[i7 << 2];
        int[] iArr6 = new int[3];
        L();
        int i12 = 0;
        int i13 = i8;
        System.arraycopy(iArr2, 0, iArr3, 0, i13);
        while (true) {
            i9 = i13 - 1;
            if (iArr3[i9] != 0) {
                break;
            }
            i13--;
        }
        int i14 = 0;
        while ((iArr3[i9] & Integer.MIN_VALUE) == 0) {
            for (int i15 = i9; i15 >= 0; i15--) {
                if ((iArr3[i15] & Integer.MIN_VALUE) != 0) {
                    int i16 = i15 + 1;
                    iArr3[i16] = iArr3[i16] ^ 1;
                }
                iArr3[i15] = iArr3[i15] << 1;
            }
            i14++;
        }
        if (i14 > 0) {
            iArr[i7] = 0;
            for (int i17 = i7 - 1; i17 >= 0; i17--) {
                int i18 = i17 + 1;
                iArr[i18] = iArr[i18] ^ (iArr[i17] >> (32 - i14));
                iArr[i17] = iArr[i17] << i14;
            }
            i10 = i7 + 1;
        } else {
            i10 = i7;
        }
        while (true) {
            i11 = i10 - 1;
            if (iArr[i11] != 0) {
                break;
            }
            i10--;
        }
        if (i10 >= i13) {
            int i19 = 0;
            while (i19 < i13) {
                int i20 = (i19 + i10) - i13;
                int i21 = iArr3[i19];
                i19++;
                iArr4[i20] = i21;
            }
        }
        int[] iArr7 = new int[3];
        while (i11 >= i13) {
            int i22 = iArr[i11];
            int i23 = iArr3[i9];
            if (i22 == i23) {
                iArr5[i11 - i13] = -1;
            } else {
                int i24 = i11 - i13;
                iArr5[i24] = L(iArr5[i24], i22, iArr[i11 - 1], i23);
            }
            int i25 = i11 - i13;
            int i26 = i13 - 2;
            L(iArr5[i25], iArr3[i26], i12);
            iArr6[i12] = this.f122974s;
            L(iArr5[i25], iArr3[i9], this.f122969e);
            iArr6[1] = this.f122974s;
            iArr6[2] = this.f122969e;
            int i27 = 0;
            System.arraycopy(iArr, i11 - 2, iArr7, 0, 3);
            for (int i28 = 3; j(iArr6, i28, iArr7, i28) > 0; i28 = 3) {
                int i29 = iArr5[i25] - 1;
                iArr5[i25] = i29;
                L(i29, iArr3[i26], i27);
                iArr6[i27] = this.f122974s;
                L(iArr5[i25], iArr3[i9], this.f122969e);
                iArr6[1] = this.f122974s;
                iArr6[2] = this.f122969e;
                i27 = 0;
            }
            iArr4[i25] = 0;
            int i30 = 0;
            while (i30 < i13) {
                int i31 = (i30 + i11) - i13;
                L(iArr5[i25], iArr3[i30], iArr4[i31]);
                iArr4[i31] = this.f122974s;
                i30++;
                iArr4[i31 + 1] = this.f122969e;
                iArr6 = iArr6;
            }
            int[] iArr8 = iArr6;
            int i32 = 1;
            int i33 = 0;
            while (i33 <= i11) {
                L(~iArr4[i33], i32);
                int i34 = this.f122971o;
                int i35 = this.f122972q;
                L(iArr[i33], i34);
                iArr[i33] = this.f122971o;
                i33++;
                i32 = this.f122972q + i35;
            }
            if (i32 == 0) {
                int i36 = 0;
                while (i36 < i13) {
                    int i37 = (i36 + i11) - i13;
                    int i38 = iArr3[i36];
                    i36++;
                    iArr4[i37] = i38;
                }
                int i39 = 0;
                while (i39 <= i11) {
                    L(iArr4[i39], i32);
                    int i40 = this.f122971o;
                    int i41 = this.f122972q;
                    L(iArr[i39], i40);
                    iArr[i39] = this.f122971o;
                    i39++;
                    i32 = this.f122972q + i41;
                }
                iArr5[i25] = iArr5[i25] - 1;
            }
            i11--;
            iArr6 = iArr8;
            i12 = 0;
        }
        System.arraycopy(iArr, 0, this.f122976y, 0, i13);
        if (i14 != 0) {
            int[] iArr9 = this.f122976y;
            iArr9[0] = iArr9[0] >>> i14;
            for (int i42 = 1; i42 < i13; i42++) {
                int[] iArr10 = this.f122976y;
                int i43 = i42 - 1;
                iArr10[i43] = iArr10[i43] ^ (iArr10[i42] << (32 - i14));
                iArr10[i42] = iArr10[i42] >>> i14;
            }
        }
        return iArr5;
    }

    public int[] m(int[] iArr, int[] iArr2, int i7, int i8) {
        int i9;
        int length = i8 * 2;
        int[] iArr3 = new int[length + 1];
        L();
        if (iArr.length < length) {
            length = iArr.length;
        }
        System.arraycopy(iArr, 0, iArr3, 0, length);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i9 = 1;
            if (i10 >= i8) {
                break;
            }
            int i12 = iArr3[i10] * i7;
            int i13 = 0;
            while (i13 < i8) {
                int i14 = i10 + i13;
                L(iArr2[i13], i12, iArr3[i14]);
                int i15 = this.f122974s;
                int i16 = this.f122969e;
                L(i15, i11);
                iArr3[i14] = this.f122971o;
                i13++;
                i11 = this.f122972q + i16;
            }
            while (i11 != 0) {
                int i17 = i10 + i13;
                L(iArr3[i17], i11);
                i13++;
                iArr3[i17] = this.f122971o;
                i11 = this.f122972q;
            }
            i10++;
        }
        int i18 = i8 + 1;
        int[] iArr4 = new int[i18];
        System.arraycopy(iArr3, i8, iArr4, 0, i18);
        System.arraycopy(iArr4, 0, iArr3, 0, i18);
        if (j(iArr3, i8, iArr2, i8) >= 0) {
            int i19 = 0;
            while (i19 < i8) {
                L(~iArr2[i19], i9);
                int i20 = this.f122971o;
                int i21 = this.f122972q;
                L(iArr3[i19], i20);
                iArr3[i19] = this.f122971o;
                i19++;
                i9 = i21 + this.f122972q;
            }
        }
        int[] iArr5 = new int[i8];
        System.arraycopy(iArr3, 0, iArr5, 0, i8);
        return iArr5;
    }

    public int m(int[] iArr) {
        return j(iArr, iArr.length);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public int[] m811L(int[] iArr, int i7) {
        int i8 = i7 * 2;
        int[] iArr2 = new int[i8];
        L();
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            iArr2[i10] = 0;
        }
        int i11 = 1;
        while (i11 < i7) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = i11 + i12;
                L(iArr[i12], iArr[i11], iArr2[i14]);
                int i15 = this.f122974s;
                int i16 = this.f122969e;
                L(i15, i13);
                iArr2[i14] = this.f122971o;
                i12++;
                i13 = this.f122972q + i16;
            }
            int i17 = i11 << 1;
            i11++;
            iArr2[i17] = i13;
        }
        for (int i18 = (i7 << 1) - 2; i18 > 0; i18--) {
            if ((iArr2[i18] & Integer.MIN_VALUE) != 0) {
                int i19 = i18 + 1;
                iArr2[i19] = iArr2[i19] ^ 1;
            }
            iArr2[i18] = iArr2[i18] << 1;
        }
        int i20 = 0;
        while (i9 < i7) {
            int i21 = iArr[i9];
            int i22 = i9 << 1;
            L(i21, i21, iArr2[i22]);
            int i23 = this.f122974s;
            int i24 = this.f122969e;
            L(i23, i20);
            iArr2[i22] = this.f122971o;
            int i25 = i22 + 1;
            L(iArr2[i25], this.f122972q + i24);
            i9++;
            iArr2[i25] = this.f122971o;
            i20 = this.f122972q;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public int[] m810L(int[] iArr) {
        return m811L(iArr, iArr.length);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public int[] m813L(int[] iArr, int[] iArr2) {
        return m814j(iArr, iArr.length, iArr2, iArr2.length);
    }

    public int[] L(int[] iArr, int[] iArr2, int[] iArr3) {
        return m(iArr, iArr.length, iArr2, iArr2.length, iArr3, iArr3.length);
    }

    public int L(int[] iArr, int i7) {
        int[] iArr2 = new int[131];
        int i8 = 2;
        int i9 = 2;
        int i10 = 1;
        int i11 = 0;
        while (i8 <= 32) {
            if ((((long) (iArr[0] * i10)) & 4294967295L & ((long) ((-1) >>> (32 - i8)))) >= (4294967295L & ((long) i9))) {
                i10 += i9;
            }
            i11 = i10;
            i9 <<= 1;
            i8++;
            i10 = i11;
        }
        for (int i12 = 0; i12 < i7 * 2; i12++) {
            iArr2[i12] = 0;
        }
        int i13 = i7 << 1;
        iArr2[i13] = 1;
        int[] iArrM812L = m812L(iArr2, i13 + 1, iArr, i7);
        int[] iArr3 = this.f122970i;
        System.arraycopy(iArrM812L, 0, iArr3, 0, iArr3.length);
        return (~i11) + 1;
    }

    public int L(int[] iArr) {
        return L(iArr, iArr.length);
    }

    public int[] L(int[] iArr, int[] iArr2, int[] iArr3, int i7, int i8) {
        int[] iArr4 = iArr;
        int[] iArr5 = iArr2;
        int i9 = i8 + 1;
        int[] iArr6 = new int[i9];
        char c7 = 0;
        int i10 = 0;
        while (i10 < iArr4.length) {
            long j7 = ((((long) iArr4[i10]) & 4294967295L) * (((long) iArr5[c7]) & 4294967295L)) + (((long) iArr6[c7]) & 4294967295L);
            long j8 = (((long) i7) * j7) & 4294967295L;
            int i11 = i10;
            long j9 = ((((((long) iArr3[c7]) & 4294967295L) * j8) + (j7 & 4294967295L)) >>> 32) + (j7 >>> 32);
            int i12 = 1;
            while (i12 < iArr5.length) {
                long j10 = ((((long) iArr4[i11]) & 4294967295L) * (((long) iArr5[i12]) & 4294967295L)) + (((long) iArr6[i12]) & 4294967295L);
                long j11 = j9 + ((((long) iArr3[i12]) & 4294967295L) * j8) + (j10 & 4294967295L);
                iArr6[i12 - 1] = (int) (j11 & 4294967295L);
                i12++;
                j9 = (j11 >>> 32) + (j10 >>> 32);
                iArr4 = iArr;
                iArr5 = iArr2;
                j8 = j8;
            }
            long j12 = j8;
            while (i12 < i8) {
                long j13 = j9 + (j12 * (((long) iArr3[i12]) & 4294967295L)) + (((long) iArr6[i12]) & 4294967295L);
                iArr6[i12 - 1] = (int) (j13 & 4294967295L);
                i12++;
                j9 = j13 >>> 32;
            }
            long j14 = j9 + (((long) iArr6[i12]) & 4294967295L);
            iArr6[i12 - 1] = (int) (j14 & 4294967295L);
            i10 = i11 + 1;
            iArr6[i12] = (int) ((j14 >>> 32) & 4294967295L);
            iArr4 = iArr;
            iArr5 = iArr2;
            c7 = 0;
        }
        while (i10 < i8) {
            int i13 = iArr6[0];
            long j15 = ((long) i13) * ((long) i7);
            long j16 = ((((long) iArr3[0]) * j15) + ((long) i13)) >>> 32;
            int i14 = 1;
            while (i14 < i8) {
                long j17 = j16 + (((long) iArr3[i14]) * j15) + ((long) iArr6[i14]);
                iArr6[i14 - 1] = (int) j17;
                i14++;
                j16 = j17 >>> 32;
                j15 = j15;
            }
            long j18 = j16 + ((long) iArr6[i14]);
            iArr6[i14 - 1] = (int) j18;
            i10++;
            iArr6[i14] = (int) (j18 >>> 32);
        }
        while (iArr6[i9 - 1] == 0 && i9 > 1) {
            i9--;
        }
        if (j(iArr6, i9, iArr3, i8) >= 0) {
            int iL = L(iArr6, i9, iArr3, i8);
            int[] iArr7 = new int[iL];
            System.arraycopy(this.f122968b, 0, iArr7, 0, iL);
            return iArr7;
        }
        int[] iArr8 = new int[i9];
        System.arraycopy(iArr6, 0, iArr8, 0, i9);
        return iArr8;
    }

    public int[] L(int[] iArr, int[] iArr2, int i7, int i8) {
        long j7;
        int i9;
        int[] iArr3 = new int[(iArr.length << 1) + 1];
        int i10 = 1;
        while (true) {
            j7 = 0;
            i9 = 0;
            if (i10 >= iArr.length) {
                break;
            }
            while (i9 < i10) {
                int i11 = i10;
                long j8 = (((long) iArr[i10]) & 4294967295L) * (((long) iArr[i9]) & 4294967295L);
                int i12 = i11 + i9;
                long j9 = j7 + j8 + (((long) iArr3[i12]) & 4294967295L);
                iArr3[i12] = (int) (j9 & 4294967295L);
                i9++;
                j7 = j9 >>> 32;
                i10 = i11;
            }
            int i13 = i10;
            i10 = i13 + 1;
            iArr3[i13 << 1] = (int) (j7 & 4294967295L);
        }
        int i14 = 1;
        int length = (iArr.length - 1) << 1;
        while (length > 0) {
            if ((iArr3[length] & Integer.MIN_VALUE) != 0) {
                int i15 = length + 1;
                iArr3[i15] = iArr3[i15] ^ i14;
            }
            iArr3[length] = iArr3[length] << i14;
            length--;
            i14 = 1;
        }
        int i16 = 0;
        while (i16 < iArr.length) {
            int i17 = iArr[i16];
            long j10 = (((long) i17) & 4294967295L) * (((long) i17) & 4294967295L);
            int i18 = i16 << 1;
            long j11 = j7 + j10 + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) (j11 & 4294967295L);
            int i19 = i18 + 1;
            long j12 = (j11 >>> 32) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) (j12 & 4294967295L);
            i16++;
            j7 = j12 >>> 32;
        }
        int i20 = 0;
        while (i20 < i8) {
            int i21 = iArr3[i9];
            long j13 = ((((long) i21) & 4294967295L) * (((long) i7) & 4294967295L)) & 4294967295L;
            long j14 = (((((long) iArr2[i9]) & 4294967295L) * j13) + (((long) i21) & 4294967295L)) >>> 32;
            int i22 = 1;
            while (i22 < i8) {
                long j15 = j14 + ((((long) iArr2[i22]) & 4294967295L) * j13) + (((long) iArr3[i22]) & 4294967295L);
                iArr3[i22 - 1] = (int) (j15 & 4294967295L);
                i22++;
                j14 = j15 >>> 32;
            }
            while (i22 <= (iArr.length << 1) - i20) {
                long j16 = j14 + (((long) iArr3[i22]) & 4294967295L);
                iArr3[i22 - 1] = (int) (j16 & 4294967295L);
                i22++;
                j14 = j16 >>> 32;
            }
            i20++;
            iArr3[i22 - 1] = (int) (j14 & 4294967295L);
            i9 = 0;
        }
        int i23 = i8 + 1;
        while (iArr3[i23 - 1] == 0 && i23 > 1) {
            i23--;
        }
        if (j(iArr3, i23, iArr2, i8) >= 0) {
            int iL = L(iArr3, i23, iArr2, i8);
            int[] iArr4 = new int[iL];
            System.arraycopy(this.f122968b, 0, iArr4, 0, iL);
            return iArr4;
        }
        int[] iArr5 = new int[i23];
        System.arraycopy(iArr3, 0, iArr5, 0, i23);
        return iArr5;
    }

    public int[] L(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        int[] iArr4;
        int i10;
        int[] iArr5 = {2, 4, 8, 16, 32, 64};
        int[][] iArr6 = new int[64][];
        byte[] bArr = new byte[i8 * 32];
        int i11 = 0;
        for (int i12 = i8 - 1; i12 >= 0; i12--) {
            for (int i13 = 31; i13 >= 0; i13--) {
                if ((iArr2[i12] & (1 << i13)) != 0) {
                    i11++;
                    bArr[(i12 * 32) + i13] = 1;
                }
            }
        }
        int length = (iArr2.length * 32) - 1;
        while (bArr[length] == 0 && length > 0) {
            length--;
        }
        int i14 = i11 > 100 ? 5 : 4;
        int iL = L(iArr3, i9);
        int length2 = this.f122976y.length;
        while (true) {
            iArr4 = this.f122976y;
            if (iArr4[length2 - 1] != 0 || length2 <= 1) {
                break;
            }
            length2--;
        }
        int[] iArr7 = new int[length2];
        System.arraycopy(iArr4, 0, iArr7, 0, length2);
        if (L(iArr, iArr3) > 0) {
            i10 = iL;
            iArr6[0] = L(L(m(iArr, iArr3, iL, i9), iArr7, iArr3, iL, i9), iArr7, iArr3, i10, i9);
        } else {
            i10 = iL;
            iArr6[0] = L(iArr, iArr7, iArr3, i10, i9);
        }
        int i15 = i10;
        int[] iArrL = L(iArr6[0], iArr3, i15, i9);
        int[] iArrM = m(this.f122976y, iArr3, i15, i9);
        int i16 = 1;
        while (i16 < iArr5[i14 - 2]) {
            int i17 = i16;
            int[] iArrL2 = L(iArr6[i16 - 1], iArrL, iArr3, i15, i9);
            i16 = i17 + 1;
            iArr6[i17] = iArrL2;
            i15 = i15;
        }
        int i18 = i15;
        int[] iArrL3 = iArrM;
        while (length >= 0) {
            if (bArr[length] != 0) {
                int i19 = 1;
                byte b7 = 1;
                while (i19 < i14) {
                    int i20 = length - i19;
                    if (i20 < 0) {
                        break;
                    }
                    i19++;
                    b7 = (byte) (((byte) (b7 << 1)) ^ bArr[i20]);
                }
                int i21 = i19;
                while ((b7 & 1) == 0) {
                    i21--;
                    b7 = (byte) (b7 >>> 1);
                }
                int[] iArrL4 = iArrL3;
                int i22 = 0;
                while (i22 < i21) {
                    i22++;
                    iArrL4 = L(iArrL4, iArr3, i18, i9);
                }
                iArrL3 = L(iArrL4, iArr6[b7 >>> 1], iArr3, i18, i9);
                length -= i21;
            } else {
                length--;
                iArrL3 = L(iArrL3, iArr3, i18, i9);
            }
        }
        return m(iArrL3, iArr3, i18, i9);
    }

    public int L(int[] iArr, int[] iArr2, int i7) {
        int iL;
        boolean z7;
        int iL2;
        int[] iArr3 = new int[33];
        int[] iArr4 = new int[33];
        int[] iArr5 = new int[131];
        int i8 = i7 >>> 1;
        int i9 = 0;
        while (true) {
            int[] iArr6 = this.f122970i;
            if (i9 >= iArr6.length) {
                break;
            }
            iArr6[i9] = 0;
            i9++;
        }
        System.arraycopy(iArr, i8, iArr3, 0, i8);
        System.arraycopy(iArr2, i8, iArr4, 0, i8);
        int i10 = i8 * 2;
        System.arraycopy(m816m(iArr3, i8, iArr4, i8), 0, this.f122970i, i7, i10);
        System.arraycopy(m816m(iArr, i8, iArr2, i8), 0, this.f122970i, 0, i10);
        if (j(iArr, i8, iArr3, i8) >= 0) {
            iL = L(iArr, i8, iArr3, i8);
            System.arraycopy(this.f122968b, 0, iArr3, 0, iL);
            z7 = false;
        } else {
            iL = L(iArr3, i8, iArr, i8);
            System.arraycopy(this.f122968b, 0, iArr3, 0, iL);
            z7 = true;
        }
        if (j(iArr2, i8, iArr4, i8) >= 0) {
            iL2 = L(iArr2, i8, iArr4, i8);
            System.arraycopy(this.f122968b, 0, iArr4, 0, iL2);
        } else {
            iL2 = L(iArr4, i8, iArr2, i8);
            System.arraycopy(this.f122968b, 0, iArr4, 0, iL2);
            z7 = !z7;
        }
        int[] iArr7 = new int[i7];
        int i11 = i7 * 2;
        int[] iArr8 = new int[i11];
        System.arraycopy(this.f122970i, 0, iArr8, 0, i7);
        System.arraycopy(this.f122970i, i7, iArr7, 0, i7);
        int iM = m(iArr7, i7, iArr8, i7);
        System.arraycopy(this.f122973r, 0, iArr5, 0, iM);
        int i12 = i7 + i8;
        System.arraycopy(this.f122970i, i8, iArr8, 0, i12);
        System.arraycopy(this.f122973r, 0, this.f122970i, i8, m(iArr8, i12, iArr5, iM));
        int[] iArrM816m = m816m(iArr3, iL, iArr4, iL2);
        System.arraycopy(this.f122970i, i8, iArr8, 0, i12);
        if (z7) {
            System.arraycopy(this.f122973r, 0, this.f122970i, i8, m(iArr8, i12, iArrM816m, iL + iL2));
        } else {
            System.arraycopy(this.f122968b, 0, this.f122970i, i8, L(iArr8, i12, iArrM816m, iL + iL2));
        }
        return i11;
    }
}
