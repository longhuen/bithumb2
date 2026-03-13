package org.spongycastle.crypto.params;

/* JADX INFO: loaded from: classes6.dex */
public class IESWithCipherParameters extends IESParameters {
    private int cipherKeySize;

    public IESWithCipherParameters(byte[] bArr, byte[] bArr2, int i7, int i8) {
        super(bArr, bArr2, i7);
        this.cipherKeySize = i8;
    }

    public int getCipherKeySize() {
        return this.cipherKeySize;
    }
}
