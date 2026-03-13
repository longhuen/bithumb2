package com.softsecurity.transkey.pbkdf;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static void a(Mac mac, byte[] bArr, int i7, byte[] bArr2, int i8) throws GeneralSecurityException {
        int macLength = mac.getMacLength();
        double d7 = i8;
        double d8 = macLength;
        if (d7 > (Math.pow(2.0d, 32.0d) - 1.0d) * d8) {
            throw new GeneralSecurityException(com.softsecurity.transkey.util.a.h("Aybivogyw<xyj<\u007fy}{gt3h|s3p|rt"));
        }
        byte[] bArr3 = new byte[macLength];
        byte[] bArr4 = new byte[macLength];
        byte[] bArr5 = new byte[bArr.length + 4];
        int iCeil = (int) Math.ceil(d7 / d8);
        int i9 = i8 - ((iCeil - 1) * macLength);
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int i10 = 1;
        while (i10 <= iCeil) {
            bArr5[bArr.length] = (byte) ((i10 >> 24) & 255);
            bArr5[bArr.length + 1] = (byte) ((i10 >> 16) & 255);
            bArr5[bArr.length + 2] = (byte) ((i10 >> 8) & 255);
            bArr5[bArr.length + 3] = (byte) (i10 & 255);
            mac.update(bArr5);
            mac.doFinal(bArr3, 0);
            System.arraycopy(bArr3, 0, bArr4, 0, macLength);
            for (int i11 = 1; i11 < i7; i11++) {
                mac.update(bArr3);
                mac.doFinal(bArr3, 0);
                for (int i12 = 0; i12 < macLength; i12++) {
                    bArr4[i12] = (byte) (bArr4[i12] ^ bArr3[i12]);
                }
            }
            System.arraycopy(bArr4, 0, bArr2, (i10 - 1) * macLength, i10 == iCeil ? i9 : macLength);
            i10++;
        }
    }

    public static byte[] b(String str, byte[] bArr, byte[] bArr2, int i7, int i8) throws GeneralSecurityException {
        Mac mac = Mac.getInstance(str);
        mac.init(new SecretKeySpec(bArr, str));
        byte[] bArr3 = new byte[i8];
        a(mac, bArr2, i7, bArr3, i8);
        return bArr3;
    }
}
