package org.spongycastle.crypto.prng.drbg;

/* JADX INFO: loaded from: classes6.dex */
public interface SP80090DRBG {
    int generate(byte[] bArr, byte[] bArr2, boolean z7);

    int getBlockSize();

    void reseed(byte[] bArr);
}
