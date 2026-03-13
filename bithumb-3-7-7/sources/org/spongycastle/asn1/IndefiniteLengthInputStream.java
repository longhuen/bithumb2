package org.spongycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
class IndefiniteLengthInputStream extends LimitedInputStream {
    private int _b1;
    private int _b2;
    private boolean _eofOn00;
    private boolean _eofReached;

    IndefiniteLengthInputStream(InputStream inputStream, int i7) throws IOException {
        super(inputStream, i7);
        this._eofReached = false;
        this._eofOn00 = true;
        this._b1 = inputStream.read();
        int i8 = inputStream.read();
        this._b2 = i8;
        if (i8 < 0) {
            throw new EOFException();
        }
        checkForEof();
    }

    private boolean checkForEof() {
        if (!this._eofReached && this._eofOn00 && this._b1 == 0 && this._b2 == 0) {
            this._eofReached = true;
            setParentEofDetect(true);
        }
        return this._eofReached;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        if (this._eofOn00 || i8 < 3) {
            return super.read(bArr, i7, i8);
        }
        if (this._eofReached) {
            return -1;
        }
        int i9 = this._in.read(bArr, i7 + 2, i8 - 2);
        if (i9 < 0) {
            throw new EOFException();
        }
        bArr[i7] = (byte) this._b1;
        bArr[i7 + 1] = (byte) this._b2;
        this._b1 = this._in.read();
        int i10 = this._in.read();
        this._b2 = i10;
        if (i10 >= 0) {
            return i9 + 2;
        }
        throw new EOFException();
    }

    void setEofOn00(boolean z7) {
        this._eofOn00 = z7;
        checkForEof();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (checkForEof()) {
            return -1;
        }
        int i7 = this._in.read();
        if (i7 >= 0) {
            int i8 = this._b1;
            this._b1 = this._b2;
            this._b2 = i7;
            return i8;
        }
        throw new EOFException();
    }
}
