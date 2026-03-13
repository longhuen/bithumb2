package org.spongycastle.util.encoders;

/* JADX INFO: loaded from: classes6.dex */
public class BufferedEncoder {
    protected byte[] buf;
    protected int bufOff;
    protected Translator translator;

    public BufferedEncoder(Translator translator, int i7) {
        this.translator = translator;
        if (i7 % translator.getEncodedBlockSize() != 0) {
            throw new IllegalArgumentException("buffer size not multiple of input block size");
        }
        this.buf = new byte[i7];
        this.bufOff = 0;
    }

    public int processByte(byte b7, byte[] bArr, int i7) {
        byte[] bArr2 = this.buf;
        int i8 = this.bufOff;
        int i9 = i8 + 1;
        this.bufOff = i9;
        bArr2[i8] = b7;
        if (i9 != bArr2.length) {
            return 0;
        }
        int iEncode = this.translator.encode(bArr2, 0, bArr2.length, bArr, i7);
        this.bufOff = 0;
        return iEncode;
    }

    public int processBytes(byte[] bArr, int i7, int i8, byte[] bArr2, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        byte[] bArr3 = this.buf;
        int length = bArr3.length;
        int i10 = this.bufOff;
        int i11 = length - i10;
        int iEncode = 0;
        if (i8 > i11) {
            System.arraycopy(bArr, i7, bArr3, i10, i11);
            Translator translator = this.translator;
            byte[] bArr4 = this.buf;
            int iEncode2 = translator.encode(bArr4, 0, bArr4.length, bArr2, i9);
            this.bufOff = 0;
            int i12 = i8 - i11;
            int i13 = i7 + i11;
            int i14 = i9 + iEncode2;
            int length2 = i12 - (i12 % this.buf.length);
            iEncode = iEncode2 + this.translator.encode(bArr, i13, length2, bArr2, i14);
            i8 = i12 - length2;
            i7 = i13 + length2;
        }
        if (i8 != 0) {
            System.arraycopy(bArr, i7, this.buf, this.bufOff, i8);
            this.bufOff += i8;
        }
        return iEncode;
    }
}
