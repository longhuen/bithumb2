package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface Mac {
    int doFinal(byte[] bArr, int i7) throws IllegalStateException, DataLengthException;

    String getAlgorithmName();

    int getMacSize();

    void init(CipherParameters cipherParameters) throws IllegalArgumentException;

    void reset();

    void update(byte b7) throws IllegalStateException;

    void update(byte[] bArr, int i7, int i8) throws IllegalStateException, DataLengthException;
}
