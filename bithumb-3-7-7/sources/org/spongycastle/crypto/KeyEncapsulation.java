package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface KeyEncapsulation {
    CipherParameters decrypt(byte[] bArr, int i7, int i8, int i9);

    CipherParameters encrypt(byte[] bArr, int i7, int i8);

    void init(CipherParameters cipherParameters);
}
