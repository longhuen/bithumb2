package com.raonsecure.common.crypto;

import android.util.Base64;
import com.raonsecure.common.constant.OPAuthnrResultCode;
import com.raonsecure.common.error.OPException;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.common.pat_t;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class OPCryptoHelper {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f122091x = "OPCryptoHelper";

    public static byte[] decrypt(byte[] bArr, byte[] bArr2) throws OPException {
        OnePassLogger.d(f122091x, pat_t.m("0X7O-M "), OPAuthnrResultCode.m("6f$`1"));
        if (bArr2 == null) {
            OnePassLogger.e(f122091x, pat_t.m("1S7O-M "), OPAuthnrResultCode.m(".w<2,ae|0~)"));
            throw new OPException(pat_t.m("?X-\u001d=NtS!Q8"));
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, 0, bArr2.length, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(m());
        try {
            Cipher cipher = Cipher.getInstance(OPAuthnrResultCode.m("S\u0000AjQ\u0007QjB\u000eQ\u0016'\u0015s!v,|\""));
            cipher.init(2, secretKeySpec, ivParameterSpec);
            OnePassLogger.d(f122091x, pat_t.m("0X7O-M "), OPAuthnrResultCode.m(" |!"));
            return cipher.doFinal(bArr);
        } catch (Exception e7) {
            String strM = pat_t.m("0X7O-M ");
            StringBuilder sbInsert = new StringBuilder().insert(0, OPAuthnrResultCode.m("w=q b1{*|e(e"));
            sbInsert.append(e7.toString());
            OnePassLogger.e(f122091x, strM, sbInsert.toString());
            throw new OPException(e7.getMessage());
        }
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) throws OPException {
        OnePassLogger.d(f122091x, pat_t.m("1S7O-M "), OPAuthnrResultCode.m("6f$`1"));
        if (bArr2 == null) {
            OnePassLogger.e(f122091x, pat_t.m("1S7O-M "), OPAuthnrResultCode.m(".w<2,ae|0~)"));
            throw new OPException(pat_t.m("?X-\u001d=NtS!Q8"));
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, 0, bArr2.length, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(m());
        try {
            Cipher cipher = Cipher.getInstance(OPAuthnrResultCode.m("S\u0000AjQ\u0007QjB\u000eQ\u0016'\u0015s!v,|\""));
            cipher.init(1, secretKeySpec, ivParameterSpec);
            OnePassLogger.d(f122091x, pat_t.m("1S7O-M "), OPAuthnrResultCode.m(" |!"));
            return cipher.doFinal(bArr);
        } catch (Exception e7) {
            String strM = pat_t.m("1S7O-M ");
            StringBuilder sbInsert = new StringBuilder().insert(0, OPAuthnrResultCode.m("w=q b1{*|e(e"));
            sbInsert.append(e7.toString());
            OnePassLogger.e(f122091x, strM, sbInsert.toString());
            throw new OPException(e7.getMessage());
        }
    }

    public static byte[] hashWithSHA256(byte[] bArr) throws OPException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e7) {
            String strM = pat_t.m("U5N<j=I<n\u001c|f\bb");
            StringBuilder sbInsert = new StringBuilder().insert(0, OPAuthnrResultCode.m("w=q b1{*|e(e"));
            sbInsert.append(e7.toString());
            OnePassLogger.e(f122091x, strM, sbInsert.toString());
            throw new OPException(e7.getMessage());
        }
    }

    private static /* synthetic */ byte[] m() {
        return m(new String(Base64.decode(pat_t.m("~\u0002g\u0007h8o\u0007|\u0012E2\u007f\u0015g\f|\u0015\u007f\u0000h#\u0000i").getBytes(), 0)), m(OPAuthnrResultCode.m("`$}+a q0` ")));
    }

    private static /* synthetic */ byte[] m(String str, String str2) {
        byte[] bytes = str.getBytes();
        byte[] bytes2 = str2.getBytes();
        for (int i7 = 0; i7 < bytes.length; i7++) {
            bytes[i7] = (byte) (bytes[i7] ^ bytes2[i7 % bytes2.length]);
        }
        return bytes;
    }

    private static /* synthetic */ String m(String str) {
        try {
            String string = new BigInteger(1, MessageDigest.getInstance(pat_t.m("\u0019ya")).digest(str.getBytes())).toString(16);
            while (string.length() < 32) {
                StringBuilder sbInsert = new StringBuilder().insert(0, "0");
                sbInsert.append(string);
                string = sbInsert.toString();
            }
            return string;
        } catch (NoSuchAlgorithmException e7) {
            throw new RuntimeException(e7);
        }
    }
}
