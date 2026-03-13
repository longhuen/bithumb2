package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public interface DerivationFunction {
    int generateBytes(byte[] bArr, int i7, int i8) throws DataLengthException, IllegalArgumentException;

    void init(DerivationParameters derivationParameters);
}
