package org.spongycastle.asn1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.spongycastle.util.io.Streams;

/* JADX INFO: loaded from: classes6.dex */
class DefiniteLengthInputStream extends LimitedInputStream {
    private static final byte[] EMPTY_BYTES = new byte[0];
    private final int _originalLength;
    private int _remaining;

    DefiniteLengthInputStream(InputStream inputStream, int i7) {
        super(inputStream, i7);
        if (i7 < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this._originalLength = i7;
        this._remaining = i7;
        if (i7 == 0) {
            setParentEofDetect(true);
        }
    }

    @Override // org.spongycastle.asn1.LimitedInputStream
    int getRemaining() {
        return this._remaining;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this._remaining == 0) {
            return -1;
        }
        int i7 = this._in.read();
        if (i7 >= 0) {
            int i8 = this._remaining - 1;
            this._remaining = i8;
            if (i8 == 0) {
                setParentEofDetect(true);
            }
            return i7;
        }
        throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
    }

    byte[] toByteArray() throws IOException {
        int i7 = this._remaining;
        if (i7 == 0) {
            return EMPTY_BYTES;
        }
        byte[] bArr = new byte[i7];
        int fully = i7 - Streams.readFully(this._in, bArr);
        this._remaining = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = this._remaining;
        if (i9 == 0) {
            return -1;
        }
        int i10 = this._in.read(bArr, i7, Math.min(i8, i9));
        if (i10 >= 0) {
            int i11 = this._remaining - i10;
            this._remaining = i11;
            if (i11 == 0) {
                setParentEofDetect(true);
            }
            return i10;
        }
        throw new EOFException("DEF length " + this._originalLength + " object truncated by " + this._remaining);
    }
}
