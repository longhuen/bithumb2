package org.spongycastle.crypto.prng;

/* JADX INFO: loaded from: classes6.dex */
public class EntropyUtil {
    public static byte[] generateSeed(EntropySource entropySource, int i7) {
        byte[] bArr = new byte[i7];
        if (i7 * 8 <= entropySource.entropySize()) {
            System.arraycopy(entropySource.getEntropy(), 0, bArr, 0, i7);
        } else {
            int iEntropySize = entropySource.entropySize() / 8;
            for (int i8 = 0; i8 < i7; i8 += iEntropySize) {
                byte[] entropy = entropySource.getEntropy();
                int i9 = i7 - i8;
                if (entropy.length <= i9) {
                    System.arraycopy(entropy, 0, bArr, i8, entropy.length);
                } else {
                    System.arraycopy(entropy, 0, bArr, i8, i9);
                }
            }
        }
        return bArr;
    }
}
