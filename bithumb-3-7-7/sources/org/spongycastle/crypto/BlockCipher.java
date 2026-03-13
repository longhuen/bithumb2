package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface BlockCipher {
    String getAlgorithmName();

    int getBlockSize();

    void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException;

    int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException;

    void reset();
}
