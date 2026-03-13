package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface Digest {
    int doFinal(byte[] bArr, int i7);

    String getAlgorithmName();

    int getDigestSize();

    void reset();

    void update(byte b7);

    void update(byte[] bArr, int i7, int i8);
}
