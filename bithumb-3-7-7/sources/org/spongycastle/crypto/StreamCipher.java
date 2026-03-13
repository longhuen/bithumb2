package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface StreamCipher {
    String getAlgorithmName();

    void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException;

    int processBytes(byte[] bArr, int i7, int i8, byte[] bArr2, int i9) throws DataLengthException;

    void reset();

    byte returnByte(byte b7);
}
