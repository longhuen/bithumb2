package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface Wrapper {
    String getAlgorithmName();

    void init(boolean z7, CipherParameters cipherParameters);

    byte[] unwrap(byte[] bArr, int i7, int i8) throws InvalidCipherTextException;

    byte[] wrap(byte[] bArr, int i7, int i8);
}
