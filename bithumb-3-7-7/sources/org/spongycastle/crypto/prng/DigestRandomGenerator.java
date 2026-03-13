package org.spongycastle.crypto.prng;

import org.spongycastle.crypto.Digest;

/* JADX INFO: loaded from: classes6.dex */
public class DigestRandomGenerator implements RandomGenerator {
    private static long CYCLE_COUNT = 10;
    private Digest digest;
    private byte[] seed;
    private byte[] state;
    private long seedCounter = 1;
    private long stateCounter = 1;

    public DigestRandomGenerator(Digest digest) {
        this.digest = digest;
        this.seed = new byte[digest.getDigestSize()];
        this.state = new byte[digest.getDigestSize()];
    }

    private void cycleSeed() {
        digestUpdate(this.seed);
        long j7 = this.seedCounter;
        this.seedCounter = 1 + j7;
        digestAddCounter(j7);
        digestDoFinal(this.seed);
    }

    private void digestAddCounter(long j7) {
        for (int i7 = 0; i7 != 8; i7++) {
            this.digest.update((byte) j7);
            j7 >>>= 8;
        }
    }

    private void digestDoFinal(byte[] bArr) {
        this.digest.doFinal(bArr, 0);
    }

    private void digestUpdate(byte[] bArr) {
        this.digest.update(bArr, 0, bArr.length);
    }

    private void generateState() {
        long j7 = this.stateCounter;
        this.stateCounter = 1 + j7;
        digestAddCounter(j7);
        digestUpdate(this.state);
        digestUpdate(this.seed);
        digestDoFinal(this.state);
        if (this.stateCounter % CYCLE_COUNT == 0) {
            cycleSeed();
        }
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] bArr) {
        synchronized (this) {
            digestUpdate(bArr);
            digestUpdate(this.seed);
            digestDoFinal(this.seed);
        }
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr) {
        nextBytes(bArr, 0, bArr.length);
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr, int i7, int i8) {
        synchronized (this) {
            try {
                generateState();
                int i9 = i8 + i7;
                int i10 = 0;
                while (i7 != i9) {
                    if (i10 == this.state.length) {
                        generateState();
                        i10 = 0;
                    }
                    bArr[i7] = this.state[i10];
                    i7++;
                    i10++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long j7) {
        synchronized (this) {
            digestAddCounter(j7);
            digestUpdate(this.seed);
            digestDoFinal(this.seed);
        }
    }
}
