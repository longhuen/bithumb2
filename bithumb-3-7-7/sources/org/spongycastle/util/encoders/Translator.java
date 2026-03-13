package org.spongycastle.util.encoders;

/* JADX INFO: loaded from: classes6.dex */
public interface Translator {
    int decode(byte[] bArr, int i7, int i8, byte[] bArr2, int i9);

    int encode(byte[] bArr, int i7, int i8, byte[] bArr2, int i9);

    int getDecodedBlockSize();

    int getEncodedBlockSize();
}
