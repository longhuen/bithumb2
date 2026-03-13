package org.spongycastle.crypto.prng;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public class FixedSecureRandom extends SecureRandom {
    private byte[] _data;
    private int _index;
    private int _intPad;

    public FixedSecureRandom(byte[] bArr) {
        this(false, new byte[][]{bArr});
    }

    private int nextValue() {
        byte[] bArr = this._data;
        int i7 = this._index;
        this._index = i7 + 1;
        return bArr[i7] & w0.f144910d;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i7) {
        byte[] bArr = new byte[i7];
        nextBytes(bArr);
        return bArr;
    }

    public boolean isExhausted() {
        return this._index == this._data.length;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(this._data, this._index, bArr, 0, bArr.length);
        this._index += bArr.length;
    }

    @Override // java.util.Random
    public int nextInt() {
        int iNextValue = (nextValue() << 24) | (nextValue() << 16);
        int i7 = this._intPad;
        if (i7 == 2) {
            this._intPad = i7 - 1;
        } else {
            iNextValue |= nextValue() << 8;
        }
        int i8 = this._intPad;
        if (i8 != 1) {
            return iNextValue | nextValue();
        }
        this._intPad = i8 - 1;
        return iNextValue;
    }

    @Override // java.util.Random
    public long nextLong() {
        return (((long) nextValue()) << 56) | (((long) nextValue()) << 48) | (((long) nextValue()) << 40) | (((long) nextValue()) << 32) | (((long) nextValue()) << 24) | (((long) nextValue()) << 16) | (((long) nextValue()) << 8) | ((long) nextValue());
    }

    public FixedSecureRandom(byte[][] bArr) {
        this(false, bArr);
    }

    public FixedSecureRandom(boolean z7, byte[] bArr) {
        this(z7, new byte[][]{bArr});
    }

    public FixedSecureRandom(boolean z7, byte[][] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i7 = 0; i7 != bArr.length; i7++) {
            try {
                byteArrayOutputStream.write(bArr[i7]);
            } catch (IOException unused) {
                throw new IllegalArgumentException("can't save value array.");
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        this._data = byteArray;
        if (z7) {
            this._intPad = byteArray.length % 4;
        }
    }
}
