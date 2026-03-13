package org.spongycastle.crypto.prng.drbg;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Hashtable;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.Mac;
import org.spongycastle.util.Integers;

/* JADX INFO: loaded from: classes6.dex */
class Utils {
    static final Hashtable maxSecurityStrengths;

    static {
        Hashtable hashtable = new Hashtable();
        maxSecurityStrengths = hashtable;
        hashtable.put("SHA-1", Integers.valueOf(128));
        hashtable.put("SHA-224", Integers.valueOf(192));
        hashtable.put("SHA-256", Integers.valueOf(256));
        hashtable.put("SHA-384", Integers.valueOf(256));
        hashtable.put("SHA-512", Integers.valueOf(256));
        hashtable.put("SHA-512/224", Integers.valueOf(192));
        hashtable.put("SHA-512/256", Integers.valueOf(256));
    }

    Utils() {
    }

    static int getMaxSecurityStrength(Digest digest) {
        return ((Integer) maxSecurityStrengths.get(digest.getAlgorithmName())).intValue();
    }

    static byte[] hash_df(Digest digest, byte[] bArr, int i7) {
        int i8 = (i7 + 7) / 8;
        byte[] bArr2 = new byte[i8];
        int digestSize = i8 / digest.getDigestSize();
        int digestSize2 = digest.getDigestSize();
        byte[] bArr3 = new byte[digestSize2];
        int i9 = 1;
        int i10 = 0;
        for (int i11 = 0; i11 <= digestSize; i11++) {
            digest.update((byte) i9);
            digest.update((byte) (i7 >> 24));
            digest.update((byte) (i7 >> 16));
            digest.update((byte) (i7 >> 8));
            digest.update((byte) i7);
            digest.update(bArr, 0, bArr.length);
            digest.doFinal(bArr3, 0);
            int i12 = i11 * digestSize2;
            int i13 = i8 - i12;
            if (i13 > digestSize2) {
                i13 = digestSize2;
            }
            System.arraycopy(bArr3, 0, bArr2, i12, i13);
            i9++;
        }
        int i14 = i7 % 8;
        if (i14 != 0) {
            int i15 = 8 - i14;
            int i16 = 0;
            while (i10 != i8) {
                int i17 = bArr2[i10] & 255;
                bArr2[i10] = (byte) ((i16 << (8 - i15)) | (i17 >>> i15));
                i10++;
                i16 = i17;
            }
        }
        return bArr2;
    }

    static boolean isTooLarge(byte[] bArr, int i7) {
        return bArr != null && bArr.length > i7;
    }

    static int getMaxSecurityStrength(Mac mac) {
        String algorithmName = mac.getAlgorithmName();
        return ((Integer) maxSecurityStrengths.get(algorithmName.substring(0, algorithmName.indexOf(RemoteSettings.FORWARD_SLASH_STRING)))).intValue();
    }
}
