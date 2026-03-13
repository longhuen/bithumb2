package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public abstract class StreamBlockCipher implements BlockCipher, StreamCipher {
    private final BlockCipher cipher;

    protected StreamBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
    }

    protected abstract byte calculateByte(byte b7);

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i7, int i8, byte[] bArr2, int i9) throws DataLengthException {
        if (i9 + i8 > bArr2.length) {
            throw new DataLengthException("output buffer too short");
        }
        int i10 = i7 + i8;
        if (i10 > bArr.length) {
            throw new DataLengthException("input buffer too small");
        }
        while (i7 < i10) {
            bArr2[i9] = calculateByte(bArr[i7]);
            i9++;
            i7++;
        }
        return i8;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public final byte returnByte(byte b7) {
        return calculateByte(b7);
    }
}
