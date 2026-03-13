package org.spongycastle.crypto.prng;

/* JADX INFO: loaded from: classes6.dex */
public interface EntropySource {
    int entropySize();

    byte[] getEntropy();

    boolean isPredictionResistant();
}
