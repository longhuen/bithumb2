package org.spongycastle.crypto.prng;

/* JADX INFO: loaded from: classes6.dex */
public interface RandomGenerator {
    void addSeedMaterial(long j7);

    void addSeedMaterial(byte[] bArr);

    void nextBytes(byte[] bArr);

    void nextBytes(byte[] bArr, int i7, int i8);
}
