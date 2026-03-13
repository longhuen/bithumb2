package org.spongycastle.crypto.params;

import org.spongycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes6.dex */
public class MGFParameters implements DerivationParameters {
    byte[] seed;

    public MGFParameters(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] getSeed() {
        return this.seed;
    }

    public MGFParameters(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i8];
        this.seed = bArr2;
        System.arraycopy(bArr, i7, bArr2, 0, i8);
    }
}
