package org.spongycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class BERGenerator extends ASN1Generator {
    private boolean _isExplicit;
    private int _tagNo;
    private boolean _tagged;

    protected BERGenerator(OutputStream outputStream) {
        super(outputStream);
        this._tagged = false;
    }

    private void writeHdr(int i7) throws IOException {
        this._out.write(i7);
        this._out.write(128);
    }

    @Override // org.spongycastle.asn1.ASN1Generator
    public OutputStream getRawOutputStream() {
        return this._out;
    }

    protected void writeBEREnd() throws IOException {
        this._out.write(0);
        this._out.write(0);
        if (this._tagged && this._isExplicit) {
            this._out.write(0);
            this._out.write(0);
        }
    }

    protected void writeBERHeader(int i7) throws IOException {
        if (!this._tagged) {
            writeHdr(i7);
            return;
        }
        int i8 = this._tagNo;
        int i9 = i8 | 128;
        if (this._isExplicit) {
            writeHdr(i8 | 160);
            writeHdr(i7);
        } else if ((i7 & 32) != 0) {
            writeHdr(i8 | 160);
        } else {
            writeHdr(i9);
        }
    }

    protected BERGenerator(OutputStream outputStream, int i7, boolean z7) {
        super(outputStream);
        this._tagged = true;
        this._isExplicit = z7;
        this._tagNo = i7;
    }
}
