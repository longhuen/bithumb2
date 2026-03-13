package com.softsecurity.transkey.sha;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static byte[] a(String str, byte[] bArr, int i7) {
        byte[] bArr2 = new byte[64];
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        c cVar = new c();
        if (i7 > 64) {
            byte[] bArrM = cVar.m(bArr);
            i7 = bArrM.length;
            for (int i8 = 0; i8 < i7; i8++) {
                bArr4[i8] = bArrM[i8];
            }
        } else {
            for (int i9 = 0; i9 < i7; i9++) {
                bArr4[i9] = bArr[i9];
            }
        }
        while (i7 < 64) {
            bArr4[i7] = 0;
            i7++;
        }
        for (int i10 = 0; i10 < 64; i10++) {
            bArr2[i10] = (byte) (bArr4[i10] ^ 54);
            bArr3[i10] = (byte) (bArr4[i10] ^ 92);
        }
        return cVar.m(b(bArr3, cVar.m(b(bArr2, str.getBytes()))));
    }

    private static /* synthetic */ byte[] b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        int i7 = 0;
        for (int i8 = 0; i8 < bArr.length; i8++) {
            bArr3[i8] = bArr[i8];
        }
        while (i7 < bArr2.length) {
            int length = bArr.length + i7;
            byte b7 = bArr2[i7];
            i7++;
            bArr3[length] = b7;
        }
        return bArr3;
    }
}
