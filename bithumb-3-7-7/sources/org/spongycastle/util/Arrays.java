package org.spongycastle.util;

import java.math.BigInteger;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class Arrays {

    public static class Iterator<T> implements java.util.Iterator<T> {
        private final T[] dataArray;
        private int position = 0;

        public Iterator(T[] tArr) {
            this.dataArray = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.position < this.dataArray.length;
        }

        @Override // java.util.Iterator
        public T next() {
            int i7 = this.position;
            T[] tArr = this.dataArray;
            if (i7 != tArr.length) {
                this.position = i7 + 1;
                return tArr[i7];
            }
            throw new NoSuchElementException("Out of elements: " + this.position);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    private Arrays() {
    }

    public static byte[] append(byte[] bArr, byte b7) {
        if (bArr == null) {
            return new byte[]{b7};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[1 + length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        bArr2[length] = b7;
        return bArr2;
    }

    public static boolean areEqual(boolean[] zArr, boolean[] zArr2) {
        if (zArr == zArr2) {
            return true;
        }
        if (zArr == null || zArr2 == null || zArr.length != zArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 != zArr.length; i7++) {
            if (zArr[i7] != zArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] clone(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static byte[] concatenate(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return bArr2 != null ? clone(bArr2) : clone(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static boolean constantTimeAreEqual(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        int i7 = 0;
        for (int i8 = 0; i8 != bArr.length; i8++) {
            i7 |= bArr[i8] ^ bArr2[i8];
        }
        return i7 == 0;
    }

    public static boolean contains(short[] sArr, short s7) {
        for (short s8 : sArr) {
            if (s8 == s7) {
                return true;
            }
        }
        return false;
    }

    public static byte[] copyOf(byte[] bArr, int i7) {
        byte[] bArr2 = new byte[i7];
        if (i7 < bArr.length) {
            System.arraycopy(bArr, 0, bArr2, 0, i7);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        return bArr2;
    }

    public static byte[] copyOfRange(byte[] bArr, int i7, int i8) {
        int length = getLength(i7, i8);
        byte[] bArr2 = new byte[length];
        if (bArr.length - i7 < length) {
            System.arraycopy(bArr, i7, bArr2, 0, bArr.length - i7);
        } else {
            System.arraycopy(bArr, i7, bArr2, 0, length);
        }
        return bArr2;
    }

    public static void fill(byte[] bArr, byte b7) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr[i7] = b7;
        }
    }

    private static int getLength(int i7, int i8) {
        int i9 = i8 - i7;
        if (i9 >= 0) {
            return i9;
        }
        StringBuffer stringBuffer = new StringBuffer(i7);
        stringBuffer.append(" > ");
        stringBuffer.append(i8);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    public static int hashCode(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i7 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i7;
            }
            i7 = (i7 * 257) ^ bArr[length];
        }
    }

    public static byte[] prepend(byte[] bArr, byte b7) {
        if (bArr == null) {
            return new byte[]{b7};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = b7;
        return bArr2;
    }

    public static byte[] reverse(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i7 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return bArr2;
            }
            bArr2[length] = bArr[i7];
            i7++;
        }
    }

    public static char[] clone(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        char[] cArr2 = new char[cArr.length];
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        return cArr2;
    }

    public static boolean contains(int[] iArr, int i7) {
        for (int i8 : iArr) {
            if (i8 == i7) {
                return true;
            }
        }
        return false;
    }

    public static void fill(char[] cArr, char c7) {
        for (int i7 = 0; i7 < cArr.length; i7++) {
            cArr[i7] = c7;
        }
    }

    public static int hashCode(byte[] bArr, int i7, int i8) {
        if (bArr == null) {
            return 0;
        }
        int i9 = i8 + 1;
        while (true) {
            i8--;
            if (i8 < 0) {
                return i9;
            }
            i9 = (i9 * 257) ^ bArr[i7 + i8];
        }
    }

    public static boolean areEqual(char[] cArr, char[] cArr2) {
        if (cArr == cArr2) {
            return true;
        }
        if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 != cArr.length; i7++) {
            if (cArr[i7] != cArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i7 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i7;
            }
            i7 = (i7 * 257) ^ cArr[length];
        }
    }

    public static int[] reverse(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i7 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return iArr2;
            }
            iArr2[length] = iArr[i7];
            i7++;
        }
    }

    public static byte[] clone(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return null;
        }
        if (bArr2 != null && bArr2.length == bArr.length) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
            return bArr2;
        }
        return clone(bArr);
    }

    public static char[] copyOf(char[] cArr, int i7) {
        char[] cArr2 = new char[i7];
        if (i7 < cArr.length) {
            System.arraycopy(cArr, 0, cArr2, 0, i7);
        } else {
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        }
        return cArr2;
    }

    public static void fill(long[] jArr, long j7) {
        for (int i7 = 0; i7 < jArr.length; i7++) {
            jArr[i7] = j7;
        }
    }

    public static short[] append(short[] sArr, short s7) {
        if (sArr == null) {
            return new short[]{s7};
        }
        int length = sArr.length;
        short[] sArr2 = new short[1 + length];
        System.arraycopy(sArr, 0, sArr2, 0, length);
        sArr2[length] = s7;
        return sArr2;
    }

    public static byte[] concatenate(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr2 == null || bArr3 == null) {
            if (bArr == null) {
                return concatenate(bArr2, bArr3);
            }
            if (bArr2 == null) {
                return concatenate(bArr, bArr3);
            }
            return concatenate(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr4, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, bArr.length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static int[] copyOfRange(int[] iArr, int i7, int i8) {
        int length = getLength(i7, i8);
        int[] iArr2 = new int[length];
        if (iArr.length - i7 < length) {
            System.arraycopy(iArr, i7, iArr2, 0, iArr.length - i7);
        } else {
            System.arraycopy(iArr, i7, iArr2, 0, length);
        }
        return iArr2;
    }

    public static int hashCode(int[][] iArr) {
        int iHashCode = 0;
        for (int i7 = 0; i7 != iArr.length; i7++) {
            iHashCode = (iHashCode * 257) + hashCode(iArr[i7]);
        }
        return iHashCode;
    }

    public static short[] prepend(short[] sArr, short s7) {
        if (sArr == null) {
            return new short[]{s7};
        }
        int length = sArr.length;
        short[] sArr2 = new short[length + 1];
        System.arraycopy(sArr, 0, sArr2, 1, length);
        sArr2[0] = s7;
        return sArr2;
    }

    public static boolean areEqual(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 != bArr.length; i7++) {
            if (bArr[i7] != bArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static void fill(short[] sArr, short s7) {
        for (int i7 = 0; i7 < sArr.length; i7++) {
            sArr[i7] = s7;
        }
    }

    public static byte[][] clone(byte[][] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[][] bArr2 = new byte[length][];
        for (int i7 = 0; i7 != length; i7++) {
            bArr2[i7] = clone(bArr[i7]);
        }
        return bArr2;
    }

    public static int hashCode(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i7 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i7;
            }
            i7 = (i7 * 257) ^ iArr[length];
        }
    }

    public static int[] copyOf(int[] iArr, int i7) {
        int[] iArr2 = new int[i7];
        if (i7 < iArr.length) {
            System.arraycopy(iArr, 0, iArr2, 0, i7);
        } else {
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        }
        return iArr2;
    }

    public static void fill(int[] iArr, int i7) {
        for (int i8 = 0; i8 < iArr.length; i8++) {
            iArr[i8] = i7;
        }
    }

    public static boolean areEqual(int[] iArr, int[] iArr2) {
        if (iArr == iArr2) {
            return true;
        }
        if (iArr == null || iArr2 == null || iArr.length != iArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 != iArr.length; i7++) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static byte[][][] clone(byte[][][] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[][][] bArr2 = new byte[length][][];
        for (int i7 = 0; i7 != length; i7++) {
            bArr2[i7] = clone(bArr[i7]);
        }
        return bArr2;
    }

    public static int hashCode(int[] iArr, int i7, int i8) {
        if (iArr == null) {
            return 0;
        }
        int i9 = i8 + 1;
        while (true) {
            i8--;
            if (i8 < 0) {
                return i9;
            }
            i9 = (i9 * 257) ^ iArr[i7 + i8];
        }
    }

    public static int[] append(int[] iArr, int i7) {
        if (iArr == null) {
            return new int[]{i7};
        }
        int length = iArr.length;
        int[] iArr2 = new int[length + 1];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        iArr2[length] = i7;
        return iArr2;
    }

    public static long[] copyOfRange(long[] jArr, int i7, int i8) {
        int length = getLength(i7, i8);
        long[] jArr2 = new long[length];
        if (jArr.length - i7 < length) {
            System.arraycopy(jArr, i7, jArr2, 0, jArr.length - i7);
        } else {
            System.arraycopy(jArr, i7, jArr2, 0, length);
        }
        return jArr2;
    }

    public static int hashCode(long[] jArr) {
        if (jArr == null) {
            return 0;
        }
        int length = jArr.length;
        int i7 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i7;
            }
            long j7 = jArr[length];
            i7 = (((i7 * 257) ^ ((int) j7)) * 257) ^ ((int) (j7 >>> 32));
        }
    }

    public static int[] prepend(int[] iArr, int i7) {
        if (iArr == null) {
            return new int[]{i7};
        }
        int length = iArr.length;
        int[] iArr2 = new int[length + 1];
        System.arraycopy(iArr, 0, iArr2, 1, length);
        iArr2[0] = i7;
        return iArr2;
    }

    public static int[] clone(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static boolean areEqual(long[] jArr, long[] jArr2) {
        if (jArr == jArr2) {
            return true;
        }
        if (jArr == null || jArr2 == null || jArr.length != jArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 != jArr.length; i7++) {
            if (jArr[i7] != jArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] concatenate(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr != null && bArr2 != null && bArr3 != null && bArr4 != null) {
            byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
            System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr5, bArr.length, bArr2.length);
            System.arraycopy(bArr3, 0, bArr5, bArr.length + bArr2.length, bArr3.length);
            System.arraycopy(bArr4, 0, bArr5, bArr.length + bArr2.length + bArr3.length, bArr4.length);
            return bArr5;
        }
        if (bArr4 == null) {
            return concatenate(bArr, bArr2, bArr3);
        }
        if (bArr3 == null) {
            return concatenate(bArr, bArr2, bArr4);
        }
        if (bArr2 == null) {
            return concatenate(bArr, bArr3, bArr4);
        }
        return concatenate(bArr2, bArr3, bArr4);
    }

    public static long[] copyOf(long[] jArr, int i7) {
        long[] jArr2 = new long[i7];
        if (i7 < jArr.length) {
            System.arraycopy(jArr, 0, jArr2, 0, i7);
        } else {
            System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        }
        return jArr2;
    }

    public static int hashCode(long[] jArr, int i7, int i8) {
        if (jArr == null) {
            return 0;
        }
        int i9 = i8 + 1;
        while (true) {
            i8--;
            if (i8 < 0) {
                return i9;
            }
            long j7 = jArr[i7 + i8];
            i9 = (((i9 * 257) ^ ((int) j7)) * 257) ^ ((int) (j7 >>> 32));
        }
    }

    public static long[] clone(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        long[] jArr2 = new long[jArr.length];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        return jArr2;
    }

    public static int hashCode(short[][][] sArr) {
        int iHashCode = 0;
        for (int i7 = 0; i7 != sArr.length; i7++) {
            iHashCode = (iHashCode * 257) + hashCode(sArr[i7]);
        }
        return iHashCode;
    }

    public static boolean areEqual(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 != objArr.length; i7++) {
            Object obj = objArr[i7];
            Object obj2 = objArr2[i7];
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public static long[] clone(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            return null;
        }
        if (jArr2 != null && jArr2.length == jArr.length) {
            System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
            return jArr2;
        }
        return clone(jArr);
    }

    public static BigInteger[] copyOfRange(BigInteger[] bigIntegerArr, int i7, int i8) {
        int length = getLength(i7, i8);
        BigInteger[] bigIntegerArr2 = new BigInteger[length];
        if (bigIntegerArr.length - i7 < length) {
            System.arraycopy(bigIntegerArr, i7, bigIntegerArr2, 0, bigIntegerArr.length - i7);
        } else {
            System.arraycopy(bigIntegerArr, i7, bigIntegerArr2, 0, length);
        }
        return bigIntegerArr2;
    }

    public static int hashCode(short[][] sArr) {
        int iHashCode = 0;
        for (int i7 = 0; i7 != sArr.length; i7++) {
            iHashCode = (iHashCode * 257) + hashCode(sArr[i7]);
        }
        return iHashCode;
    }

    public static BigInteger[] copyOf(BigInteger[] bigIntegerArr, int i7) {
        BigInteger[] bigIntegerArr2 = new BigInteger[i7];
        if (i7 < bigIntegerArr.length) {
            System.arraycopy(bigIntegerArr, 0, bigIntegerArr2, 0, i7);
        } else {
            System.arraycopy(bigIntegerArr, 0, bigIntegerArr2, 0, bigIntegerArr.length);
        }
        return bigIntegerArr2;
    }

    public static int hashCode(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i7 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i7;
            }
            i7 = (i7 * 257) ^ (sArr[length] & 255);
        }
    }

    public static short[] clone(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        short[] sArr2 = new short[sArr.length];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        return sArr2;
    }

    public static int hashCode(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        int length = objArr.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ objArr[length].hashCode();
        }
    }

    public static BigInteger[] clone(BigInteger[] bigIntegerArr) {
        if (bigIntegerArr == null) {
            return null;
        }
        BigInteger[] bigIntegerArr2 = new BigInteger[bigIntegerArr.length];
        System.arraycopy(bigIntegerArr, 0, bigIntegerArr2, 0, bigIntegerArr.length);
        return bigIntegerArr2;
    }

    public static int[] concatenate(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return clone(iArr2);
        }
        if (iArr2 == null) {
            return clone(iArr);
        }
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        return iArr3;
    }
}
