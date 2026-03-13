package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface Signer {
    byte[] generateSignature() throws DataLengthException, CryptoException;

    void init(boolean z7, CipherParameters cipherParameters);

    void reset();

    void update(byte b7);

    void update(byte[] bArr, int i7, int i8);

    boolean verifySignature(byte[] bArr);
}
