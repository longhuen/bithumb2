package org.spongycastle.asn1;

import java.io.IOException;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ASN1ApplicationSpecific extends ASN1Primitive {
    protected final boolean isConstructed;
    protected final byte[] octets;
    protected final int tag;

    ASN1ApplicationSpecific(boolean z7, int i7, byte[] bArr) {
        this.isConstructed = z7;
        this.tag = i7;
        this.octets = bArr;
    }

    public static ASN1ApplicationSpecific getInstance(Object obj) {
        if (obj == null || (obj instanceof ASN1ApplicationSpecific)) {
            return (ASN1ApplicationSpecific) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        try {
            return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
        } catch (IOException e7) {
            throw new IllegalArgumentException("Failed to construct object from byte[]: " + e7.getMessage());
        }
    }

    protected static int getLengthOfHeader(byte[] bArr) {
        byte b7 = bArr[1];
        int i7 = b7 & w0.f144910d;
        if (i7 == 128 || i7 <= 127) {
            return 2;
        }
        int i8 = b7 & C7394o.f140445c;
        if (i8 <= 4) {
            return i8 + 2;
        }
        throw new IllegalStateException("DER length more than 4 bytes: " + i8);
    }

    private byte[] replaceTagNumber(int i7, byte[] bArr) throws IOException {
        int i8;
        if ((bArr[0] & 31) == 31) {
            byte b7 = bArr[1];
            int i9 = b7 & w0.f144910d;
            if ((b7 & C7394o.f140445c) == 0) {
                throw new ASN1ParsingException("corrupted stream - invalid high tag number found");
            }
            i8 = 2;
            while (i9 >= 0 && (i9 & 128) != 0) {
                i9 = bArr[i8] & w0.f144910d;
                i8++;
            }
        } else {
            i8 = 1;
        }
        int length = bArr.length - i8;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, i8, bArr2, 1, length);
        bArr2[0] = (byte) i7;
        return bArr2;
    }

    @Override // org.spongycastle.asn1.ASN1Primitive
    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1ApplicationSpecific)) {
            return false;
        }
        ASN1ApplicationSpecific aSN1ApplicationSpecific = (ASN1ApplicationSpecific) aSN1Primitive;
        return this.isConstructed == aSN1ApplicationSpecific.isConstructed && this.tag == aSN1ApplicationSpecific.tag && Arrays.areEqual(this.octets, aSN1ApplicationSpecific.octets);
    }

    @Override // org.spongycastle.asn1.ASN1Primitive
    void encode(ASN1OutputStream aSN1OutputStream) throws IOException {
        aSN1OutputStream.writeEncoded(this.isConstructed ? 96 : 64, this.tag, this.octets);
    }

    @Override // org.spongycastle.asn1.ASN1Primitive
    int encodedLength() throws IOException {
        return StreamUtil.calculateTagLength(this.tag) + StreamUtil.calculateBodyLength(this.octets.length) + this.octets.length;
    }

    public int getApplicationTag() {
        return this.tag;
    }

    public byte[] getContents() {
        return this.octets;
    }

    public ASN1Primitive getObject() throws IOException {
        return new ASN1InputStream(getContents()).readObject();
    }

    @Override // org.spongycastle.asn1.ASN1Primitive, org.spongycastle.asn1.ASN1Object
    public int hashCode() {
        boolean z7 = this.isConstructed;
        return ((z7 ? 1 : 0) ^ this.tag) ^ Arrays.hashCode(this.octets);
    }

    @Override // org.spongycastle.asn1.ASN1Primitive
    public boolean isConstructed() {
        return this.isConstructed;
    }

    public ASN1Primitive getObject(int i7) throws IOException {
        if (i7 >= 31) {
            throw new IOException("unsupported tag number");
        }
        byte[] encoded = getEncoded();
        byte[] bArrReplaceTagNumber = replaceTagNumber(i7, encoded);
        if ((encoded[0] & 32) != 0) {
            bArrReplaceTagNumber[0] = (byte) (bArrReplaceTagNumber[0] | 32);
        }
        return new ASN1InputStream(bArrReplaceTagNumber).readObject();
    }
}
