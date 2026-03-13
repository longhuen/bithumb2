package org.spongycastle.crypto.prng;

import org.spongycastle.crypto.BlockCipher;

/* JADX INFO: loaded from: classes6.dex */
public class X931RNG {
    private static final int BLOCK128_MAX_BITS_REQUEST = 262144;
    private static final long BLOCK128_RESEED_MAX = 8388608;
    private static final int BLOCK64_MAX_BITS_REQUEST = 4096;
    private static final long BLOCK64_RESEED_MAX = 32768;
    private final byte[] DT;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final byte[] f154398I;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final byte[] f154399R;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private byte[] f154400V;
    private final BlockCipher engine;
    private final EntropySource entropySource;
    private long reseedCounter = 1;

    public X931RNG(BlockCipher blockCipher, byte[] bArr, EntropySource entropySource) {
        this.engine = blockCipher;
        this.entropySource = entropySource;
        byte[] bArr2 = new byte[blockCipher.getBlockSize()];
        this.DT = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f154398I = new byte[blockCipher.getBlockSize()];
        this.f154399R = new byte[blockCipher.getBlockSize()];
    }

    private void increment(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b7 = (byte) (bArr[length] + 1);
            bArr[length] = b7;
            if (b7 != 0) {
                return;
            }
        }
    }

    private static boolean isTooLarge(byte[] bArr, int i7) {
        return bArr != null && bArr.length > i7;
    }

    private void process(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i7 = 0; i7 != bArr.length; i7++) {
            bArr[i7] = (byte) (bArr2[i7] ^ bArr3[i7]);
        }
        this.engine.processBlock(bArr, 0, bArr, 0);
    }

    int generate(byte[] bArr, boolean z7) {
        if (this.f154399R.length == 8) {
            if (this.reseedCounter > BLOCK64_RESEED_MAX) {
                return -1;
            }
            if (isTooLarge(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else {
            if (this.reseedCounter > BLOCK128_RESEED_MAX) {
                return -1;
            }
            if (isTooLarge(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z7 || this.f154400V == null) {
            byte[] entropy = this.entropySource.getEntropy();
            this.f154400V = entropy;
            if (entropy.length != this.engine.getBlockSize()) {
                throw new IllegalStateException("Insufficient entropy returned");
            }
        }
        int length = bArr.length / this.f154399R.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.engine.processBlock(this.DT, 0, this.f154398I, 0);
            process(this.f154399R, this.f154398I, this.f154400V);
            process(this.f154400V, this.f154399R, this.f154398I);
            byte[] bArr2 = this.f154399R;
            System.arraycopy(bArr2, 0, bArr, bArr2.length * i7, bArr2.length);
            increment(this.DT);
        }
        int length2 = bArr.length - (this.f154399R.length * length);
        if (length2 > 0) {
            this.engine.processBlock(this.DT, 0, this.f154398I, 0);
            process(this.f154399R, this.f154398I, this.f154400V);
            process(this.f154400V, this.f154399R, this.f154398I);
            byte[] bArr3 = this.f154399R;
            System.arraycopy(bArr3, 0, bArr, length * bArr3.length, length2);
            increment(this.DT);
        }
        this.reseedCounter++;
        return bArr.length;
    }

    EntropySource getEntropySource() {
        return this.entropySource;
    }

    void reseed() {
        byte[] entropy = this.entropySource.getEntropy();
        this.f154400V = entropy;
        if (entropy.length != this.engine.getBlockSize()) {
            throw new IllegalStateException("Insufficient entropy returned");
        }
        this.reseedCounter = 1L;
    }
}
