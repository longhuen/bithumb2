package org.spongycastle.pqc.math.linearalgebra;

/* JADX INFO: loaded from: classes6.dex */
public final class IntUtils {
    private IntUtils() {
    }

    public static int[] clone(int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static boolean equals(int[] iArr, int[] iArr2) {
        if (iArr.length != iArr2.length) {
            return false;
        }
        boolean z7 = true;
        for (int length = iArr.length - 1; length >= 0; length--) {
            z7 &= iArr[length] == iArr2[length];
        }
        return z7;
    }

    public static void fill(int[] iArr, int i7) {
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr[length] = i7;
        }
    }

    private static int partition(int[] iArr, int i7, int i8, int i9) {
        int i10 = iArr[i9];
        iArr[i9] = iArr[i8];
        iArr[i8] = i10;
        int i11 = i7;
        while (i7 < i8) {
            int i12 = iArr[i7];
            if (i12 <= i10) {
                int i13 = iArr[i11];
                iArr[i11] = i12;
                iArr[i7] = i13;
                i11++;
            }
            i7++;
        }
        int i14 = iArr[i11];
        iArr[i11] = iArr[i8];
        iArr[i8] = i14;
        return i11;
    }

    public static void quicksort(int[] iArr) {
        quicksort(iArr, 0, iArr.length - 1);
    }

    public static int[] subArray(int[] iArr, int i7, int i8) {
        int i9 = i8 - i7;
        int[] iArr2 = new int[i9];
        System.arraycopy(iArr, i7, iArr2, 0, i9);
        return iArr2;
    }

    public static String toHexString(int[] iArr) {
        return ByteUtils.toHexString(BigEndianConversions.toByteArray(iArr));
    }

    public static String toString(int[] iArr) {
        String str = "";
        for (int i7 : iArr) {
            str = str + i7 + " ";
        }
        return str;
    }

    public static void quicksort(int[] iArr, int i7, int i8) {
        if (i8 > i7) {
            int iPartition = partition(iArr, i7, i8, i8);
            quicksort(iArr, i7, iPartition - 1);
            quicksort(iArr, iPartition + 1, i8);
        }
    }
}
