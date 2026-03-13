package org.spongycastle.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class KeyGenerationParameters {
    private SecureRandom random;
    private int strength;

    public KeyGenerationParameters(SecureRandom secureRandom, int i7) {
        this.random = secureRandom;
        this.strength = i7;
    }

    public SecureRandom getRandom() {
        return this.random;
    }

    public int getStrength() {
        return this.strength;
    }
}
