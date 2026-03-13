package org.spongycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
abstract class LimitedInputStream extends InputStream {
    protected final InputStream _in;
    private int _limit;

    LimitedInputStream(InputStream inputStream, int i7) {
        this._in = inputStream;
        this._limit = i7;
    }

    int getRemaining() {
        return this._limit;
    }

    protected void setParentEofDetect(boolean z7) {
        InputStream inputStream = this._in;
        if (inputStream instanceof IndefiniteLengthInputStream) {
            ((IndefiniteLengthInputStream) inputStream).setEofOn00(z7);
        }
    }
}
