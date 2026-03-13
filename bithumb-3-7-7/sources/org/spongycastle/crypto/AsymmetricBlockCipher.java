package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface AsymmetricBlockCipher {
    int getInputBlockSize();

    int getOutputBlockSize();

    void init(boolean z7, CipherParameters cipherParameters);

    byte[] processBlock(byte[] bArr, int i7, int i8) throws InvalidCipherTextException;
}
