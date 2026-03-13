package org.spongycastle.crypto.params;

/* JADX INFO: loaded from: classes6.dex */
public class DESedeParameters extends DESParameters {
    public static final int DES_EDE_KEY_LENGTH = 24;

    public DESedeParameters(byte[] bArr) {
        super(bArr);
        if (isWeakKey(bArr, 0, bArr.length)) {
            throw new IllegalArgumentException("attempt to create weak DESede key");
        }
    }

    public static boolean isReal2Key(byte[] bArr, int i7) {
        boolean z7 = false;
        for (int i8 = i7; i8 != i7 + 8; i8++) {
            if (bArr[i8] != bArr[i8 + 8]) {
                z7 = true;
            }
        }
        return z7;
    }

    public static boolean isReal3Key(byte[] bArr, int i7) {
        int i8 = i7;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            boolean z10 = true;
            if (i8 == i7 + 8) {
                break;
            }
            byte b7 = bArr[i8];
            byte b8 = bArr[i8 + 8];
            z7 |= b7 != b8;
            byte b9 = bArr[i8 + 16];
            z8 |= b7 != b9;
            if (b8 == b9) {
                z10 = false;
            }
            z9 |= z10;
            i8++;
        }
        return z7 && z8 && z9;
    }

    public static boolean isRealEDEKey(byte[] bArr, int i7) {
        return bArr.length == 16 ? isReal2Key(bArr, i7) : isReal3Key(bArr, i7);
    }

    public static boolean isWeakKey(byte[] bArr, int i7, int i8) {
        while (i7 < i8) {
            if (DESParameters.isWeakKey(bArr, i7)) {
                return true;
            }
            i7 += 8;
        }
        return false;
    }

    public static boolean isWeakKey(byte[] bArr, int i7) {
        return isWeakKey(bArr, i7, bArr.length - i7);
    }
}
