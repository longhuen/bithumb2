package com.softsecurity.transkey.i;

import android.util.Base64;
import com.softsecurity.transkey.util.f;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f126636a = "TransKeyRSA";

    private static /* synthetic */ String a(int i7) {
        com.softsecurity.transkey.util.c cVarB = com.softsecurity.transkey.util.c.b();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i8 = 0; i8 < i7; i8++) {
            if (cVarB.e()) {
                stringBuffer.append((char) (cVarB.a(26) + 97));
            } else {
                stringBuffer.append(cVarB.a(10));
            }
        }
        return stringBuffer.toString();
    }

    public static String b(String str, String str2, byte[] bArr) {
        try {
            String strReplace = String.format(com.softsecurity.transkey.util.a.h("9`"), Base64.encodeToString(e(str, bArr), 0)).replace(f.a("s"), "");
            String strA = a(256 - strReplace.length());
            String strValueOf = String.valueOf(strReplace.length());
            String strValueOf2 = String.valueOf(str2.length());
            int length = strValueOf.length();
            int length2 = strValueOf2.length();
            int i7 = 0;
            while (i7 < 4 - length) {
                StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.util.a.h("#"));
                i7++;
                sbInsert.append(strValueOf);
                strValueOf = sbInsert.toString();
            }
            int i8 = 0;
            while (i8 < 4 - length2) {
                StringBuilder sbInsert2 = new StringBuilder().insert(0, f.a("I"));
                i8++;
                sbInsert2.append(strValueOf2);
                strValueOf2 = sbInsert2.toString();
            }
            StringBuilder sbInsert3 = new StringBuilder().insert(0, strValueOf);
            sbInsert3.append(strReplace);
            sbInsert3.append(strA);
            sbInsert3.append(strValueOf2);
            sbInsert3.append(str2);
            return sbInsert3.toString().replace(com.softsecurity.transkey.util.a.h("\u0019"), "");
        } catch (InvalidKeyException e7) {
            e7.printStackTrace();
            return e7.getMessage();
        } catch (NoSuchAlgorithmException e8) {
            e8.printStackTrace();
            return e8.getMessage();
        } catch (InvalidKeySpecException e9) {
            e9.printStackTrace();
            return e9.getMessage();
        } catch (NoSuchPaddingException e10) {
            e10.printStackTrace();
            return e10.getMessage();
        } catch (Exception e11) {
            e11.printStackTrace();
            return e11.getMessage();
        }
    }

    public static String c(String str, String str2, byte[] bArr, byte[] bArr2) {
        try {
            return d(b(str, str2, bArr), e(str, bArr2)).replace(f.a("s"), "");
        } catch (InvalidKeyException e7) {
            e7.printStackTrace();
            return e7.getMessage();
        } catch (NoSuchAlgorithmException e8) {
            e8.printStackTrace();
            return e8.getMessage();
        } catch (InvalidKeySpecException e9) {
            e9.printStackTrace();
            return e9.getMessage();
        } catch (NoSuchPaddingException e10) {
            e10.printStackTrace();
            return e10.getMessage();
        } catch (Exception e11) {
            e11.printStackTrace();
            return e11.getMessage();
        }
    }

    private static /* synthetic */ String d(String str, byte[] bArr) {
        String str2 = String.format(com.softsecurity.transkey.util.a.h("9`"), Base64.encodeToString(bArr, 0));
        StringBuilder sbInsert = new StringBuilder().insert(0, str);
        sbInsert.append(str2);
        return sbInsert.toString();
    }

    private static /* synthetic */ byte[] e(String str, byte[] bArr) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(com.softsecurity.transkey.util.a.h("AOR")).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        Cipher cipher = Cipher.getInstance(f.a("+\u00158i7)\u0017#V\u00162\u0005*w)'\u001d\"\u0010(\u001e"));
        cipher.init(1, publicKeyGeneratePublic);
        return cipher.doFinal(bArr);
    }
}
