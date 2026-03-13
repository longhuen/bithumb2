package org.spongycastle.math.raw;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Mont256 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154558M = 4294967295L;

    public static int inverse32(int i7) {
        int i8 = (2 - (i7 * i7)) * i7;
        int i9 = i8 * (2 - (i7 * i8));
        int i10 = i9 * (2 - (i7 * i9));
        return i10 * (2 - (i7 * i10));
    }

    public static void multAdd(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i7) {
        char c7 = 0;
        long j7 = ((long) iArr2[0]) & f154558M;
        int i8 = 0;
        int i9 = 0;
        while (i8 < 8) {
            long j8 = ((long) iArr3[c7]) & f154558M;
            long j9 = ((long) iArr[i8]) & f154558M;
            long j10 = j9 * j7;
            long j11 = (j10 & f154558M) + j8;
            long j12 = j7;
            long j13 = ((long) (((int) j11) * i7)) & f154558M;
            int i10 = i8;
            int i11 = i9;
            long j14 = (((long) iArr4[c7]) & f154558M) * j13;
            long j15 = ((j11 + (j14 & f154558M)) >>> 32) + (j10 >>> 32) + (j14 >>> 32);
            int i12 = 1;
            for (int i13 = 8; i12 < i13; i13 = 8) {
                long j16 = (((long) iArr2[i12]) & f154558M) * j9;
                long j17 = (((long) iArr4[i12]) & f154558M) * j13;
                long j18 = j15 + (j16 & f154558M) + (j17 & f154558M) + (((long) iArr3[i12]) & f154558M);
                iArr3[i12 - 1] = (int) j18;
                j15 = (j18 >>> 32) + (j16 >>> 32) + (j17 >>> 32);
                i12++;
                j13 = j13;
            }
            long j19 = j15 + (((long) i11) & f154558M);
            iArr3[7] = (int) j19;
            i9 = (int) (j19 >>> 32);
            i8 = i10 + 1;
            j7 = j12;
            c7 = 0;
        }
        if (i9 != 0 || Nat256.gte(iArr3, iArr4)) {
            Nat256.sub(iArr3, iArr4, iArr3);
        }
    }

    public static void multAddXF(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        char c7 = 0;
        long j7 = ((long) iArr2[0]) & f154558M;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= 8) {
                break;
            }
            long j8 = ((long) iArr[i7]) & f154558M;
            long j9 = (j8 * j7) + (((long) iArr3[c7]) & f154558M);
            long j10 = j9 & f154558M;
            long j11 = (j9 >>> 32) + j10;
            int i9 = 1;
            for (int i10 = 8; i9 < i10; i10 = 8) {
                long j12 = j7;
                long j13 = (((long) iArr2[i9]) & f154558M) * j8;
                long j14 = (((long) iArr4[i9]) & f154558M) * j10;
                long j15 = j11 + (j13 & f154558M) + (j14 & f154558M) + (((long) iArr3[i9]) & f154558M);
                iArr3[i9 - 1] = (int) j15;
                j11 = (j15 >>> 32) + (j13 >>> 32) + (j14 >>> 32);
                i9++;
                j7 = j12;
                j8 = j8;
                j10 = j10;
            }
            long j16 = j11 + (((long) i8) & f154558M);
            iArr3[7] = (int) j16;
            i8 = (int) (j16 >>> 32);
            i7++;
            j7 = j7;
            c7 = 0;
        }
        if (i8 != 0 || Nat256.gte(iArr3, iArr4)) {
            Nat256.sub(iArr3, iArr4, iArr3);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2, int i7) {
        char c7 = 0;
        int i8 = 0;
        while (i8 < 8) {
            int i9 = iArr[c7];
            long j7 = ((long) (i9 * i7)) & f154558M;
            long j8 = (((((long) iArr2[c7]) & f154558M) * j7) + (((long) i9) & f154558M)) >>> 32;
            int i10 = 1;
            while (i10 < 8) {
                long j9 = j8 + ((((long) iArr2[i10]) & f154558M) * j7) + (((long) iArr[i10]) & f154558M);
                iArr[i10 - 1] = (int) j9;
                j8 = j9 >>> 32;
                i10++;
                i8 = i8;
            }
            iArr[7] = (int) j8;
            i8++;
            c7 = 0;
        }
        if (Nat256.gte(iArr, iArr2)) {
            Nat256.sub(iArr, iArr2, iArr);
        }
    }

    public static void reduceXF(int[] iArr, int[] iArr2) {
        for (int i7 = 0; i7 < 8; i7++) {
            long j7 = ((long) iArr[0]) & f154558M;
            long j8 = j7;
            for (int i8 = 1; i8 < 8; i8++) {
                long j9 = j8 + ((((long) iArr2[i8]) & f154558M) * j7) + (((long) iArr[i8]) & f154558M);
                iArr[i8 - 1] = (int) j9;
                j8 = j9 >>> 32;
            }
            iArr[7] = (int) j8;
        }
        if (Nat256.gte(iArr, iArr2)) {
            Nat256.sub(iArr, iArr2, iArr);
        }
    }
}
