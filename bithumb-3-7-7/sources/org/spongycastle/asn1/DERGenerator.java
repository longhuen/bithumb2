package org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DERGenerator extends ASN1Generator {
    private boolean _isExplicit;
    private int _tagNo;
    private boolean _tagged;

    protected DERGenerator(OutputStream outputStream) {
        super(outputStream);
        this._tagged = false;
    }

    private void writeLength(OutputStream outputStream, int i7) throws IOException {
        if (i7 <= 127) {
            outputStream.write((byte) i7);
            return;
        }
        int i8 = i7;
        int i9 = 1;
        while (true) {
            i8 >>>= 8;
            if (i8 == 0) {
                break;
            } else {
                i9++;
            }
        }
        outputStream.write((byte) (i9 | 128));
        for (int i10 = (i9 - 1) * 8; i10 >= 0; i10 -= 8) {
            outputStream.write((byte) (i7 >> i10));
        }
    }

    void writeDEREncoded(OutputStream outputStream, int i7, byte[] bArr) throws IOException {
        outputStream.write(i7);
        writeLength(outputStream, bArr.length);
        outputStream.write(bArr);
    }

    public DERGenerator(OutputStream outputStream, int i7, boolean z7) {
        super(outputStream);
        this._tagged = true;
        this._isExplicit = z7;
        this._tagNo = i7;
    }

    void writeDEREncoded(int i7, byte[] bArr) throws IOException {
        if (this._tagged) {
            int i8 = this._tagNo;
            int i9 = i8 | 128;
            if (this._isExplicit) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                writeDEREncoded(byteArrayOutputStream, i7, bArr);
                writeDEREncoded(this._out, i8 | 160, byteArrayOutputStream.toByteArray());
                return;
            }
            if ((i7 & 32) != 0) {
                writeDEREncoded(this._out, i8 | 160, bArr);
                return;
            } else {
                writeDEREncoded(this._out, i9, bArr);
                return;
            }
        }
        writeDEREncoded(this._out, i7, bArr);
    }
}
