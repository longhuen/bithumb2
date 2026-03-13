package org.spongycastle.pqc.math.linearalgebra;

/* JADX INFO: loaded from: classes6.dex */
public final class ByteUtils {
    private static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private ByteUtils() {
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
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static int deepHashCode(byte[] bArr) {
        int i7 = 1;
        for (byte b7 : bArr) {
            i7 = (i7 * 31) + b7;
        }
        return i7;
    }

    public static boolean equals(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2 == null;
        }
        if (bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        boolean z7 = true;
        for (int length = bArr.length - 1; length >= 0; length--) {
            z7 &= bArr[length] == bArr2[length];
        }
        return z7;
    }

    public static byte[] fromHexString(String str) {
        char[] charArray = str.toUpperCase().toCharArray();
        int i7 = 0;
        for (char c7 : charArray) {
            if ((c7 >= '0' && c7 <= '9') || (c7 >= 'A' && c7 <= 'F')) {
                i7++;
            }
        }
        byte[] bArr = new byte[(i7 + 1) >> 1];
        int i8 = i7 & 1;
        for (char c8 : charArray) {
            if (c8 >= '0' && c8 <= '9') {
                int i9 = i8 >> 1;
                byte b7 = (byte) (bArr[i9] << 4);
                bArr[i9] = b7;
                bArr[i9] = (byte) ((c8 - '0') | b7);
            } else if (c8 >= 'A' && c8 <= 'F') {
                int i10 = i8 >> 1;
                byte b8 = (byte) (bArr[i10] << 4);
                bArr[i10] = b8;
                bArr[i10] = (byte) ((c8 - '7') | b8);
            }
            i8++;
        }
        return bArr;
    }

    public static byte[][] split(byte[] bArr, int i7) throws ArrayIndexOutOfBoundsException {
        if (i7 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        byte[][] bArr2 = {new byte[i7], new byte[bArr.length - i7]};
        System.arraycopy(bArr, 0, bArr2[0], 0, i7);
        System.arraycopy(bArr, i7, bArr2[1], 0, bArr.length - i7);
        return bArr2;
    }

    public static byte[] subArray(byte[] bArr, int i7, int i8) {
        int i9 = i8 - i7;
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return bArr2;
    }

    public static String toBinaryString(byte[] bArr) {
        String str = "";
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b7 = bArr[i7];
            for (int i8 = 0; i8 < 8; i8++) {
                str = str + ((b7 >>> i8) & 1);
            }
            if (i7 != bArr.length - 1) {
                str = str + " ";
            }
        }
        return str;
    }

    public static char[] toCharArray(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            cArr[i7] = (char) bArr[i7];
        }
        return cArr;
    }

    public static String toHexString(byte[] bArr) {
        String str = "";
        for (int i7 = 0; i7 < bArr.length; i7++) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            char[] cArr = HEX_CHARS;
            sb.append(cArr[(bArr[i7] >>> 4) & 15]);
            str = sb.toString() + cArr[bArr[i7] & 15];
        }
        return str;
    }

    public static byte[] xor(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int length = bArr.length - 1; length >= 0; length--) {
            bArr3[length] = (byte) (bArr[length] ^ bArr2[length]);
        }
        return bArr3;
    }

    public static int deepHashCode(byte[][] bArr) {
        int iDeepHashCode = 1;
        for (byte[] bArr2 : bArr) {
            iDeepHashCode = (iDeepHashCode * 31) + deepHashCode(bArr2);
        }
        return iDeepHashCode;
    }

    public static byte[] subArray(byte[] bArr, int i7) {
        return subArray(bArr, i7, bArr.length);
    }

    public static byte[] concatenate(byte[][] bArr) {
        int length = bArr[0].length;
        byte[] bArr2 = new byte[bArr.length * length];
        int i7 = 0;
        for (byte[] bArr3 : bArr) {
            System.arraycopy(bArr3, 0, bArr2, i7, length);
            i7 += length;
        }
        return bArr2;
    }

    public static boolean equals(byte[][] bArr, byte[][] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        boolean zEquals = true;
        for (int length = bArr.length - 1; length >= 0; length--) {
            zEquals &= equals(bArr[length], bArr2[length]);
        }
        return zEquals;
    }

    public static String toHexString(byte[] bArr, String str, String str2) {
        String str3 = new String(str);
        for (int i7 = 0; i7 < bArr.length; i7++) {
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            char[] cArr = HEX_CHARS;
            sb.append(cArr[(bArr[i7] >>> 4) & 15]);
            str3 = sb.toString() + cArr[bArr[i7] & 15];
            if (i7 < bArr.length - 1) {
                str3 = str3 + str2;
            }
        }
        return str3;
    }

    public static int deepHashCode(byte[][][] bArr) {
        int iDeepHashCode = 1;
        for (byte[][] bArr2 : bArr) {
            iDeepHashCode = (iDeepHashCode * 31) + deepHashCode(bArr2);
        }
        return iDeepHashCode;
    }

    public static boolean equals(byte[][][] bArr, byte[][][] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        boolean zEquals = true;
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte[][] bArr3 = bArr[length];
            if (bArr3.length != bArr2[length].length) {
                return false;
            }
            for (int length2 = bArr3.length - 1; length2 >= 0; length2--) {
                zEquals &= equals(bArr[length][length2], bArr2[length][length2]);
            }
        }
        return zEquals;
    }
}
