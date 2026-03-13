package org.spongycastle.crypto.engines;

import java.math.BigInteger;
import org.spongycastle.util.Arrays;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class CramerShoupCiphertext {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    BigInteger f154242e;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    BigInteger f154243u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    BigInteger f154244u2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    BigInteger f154245v;

    public CramerShoupCiphertext() {
    }

    public BigInteger getE() {
        return this.f154242e;
    }

    public BigInteger getU1() {
        return this.f154243u1;
    }

    public BigInteger getU2() {
        return this.f154244u2;
    }

    public BigInteger getV() {
        return this.f154245v;
    }

    public void setE(BigInteger bigInteger) {
        this.f154242e = bigInteger;
    }

    public void setU1(BigInteger bigInteger) {
        this.f154243u1 = bigInteger;
    }

    public void setU2(BigInteger bigInteger) {
        this.f154244u2 = bigInteger;
    }

    public void setV(BigInteger bigInteger) {
        this.f154245v = bigInteger;
    }

    public byte[] toByteArray() {
        byte[] byteArray = this.f154243u1.toByteArray();
        int length = byteArray.length;
        byte[] byteArray2 = this.f154244u2.toByteArray();
        int length2 = byteArray2.length;
        byte[] byteArray3 = this.f154242e.toByteArray();
        int length3 = byteArray3.length;
        byte[] byteArray4 = this.f154245v.toByteArray();
        int length4 = byteArray4.length;
        byte[] bArr = new byte[length + length2 + length3 + length4 + 16];
        Pack.intToBigEndian(length, bArr, 0);
        System.arraycopy(byteArray, 0, bArr, 4, length);
        Pack.intToBigEndian(length2, bArr, 4 + length);
        int i7 = length + 8;
        System.arraycopy(byteArray2, 0, bArr, i7, length2);
        int i8 = i7 + length2;
        Pack.intToBigEndian(length3, bArr, i8);
        int i9 = i8 + 4;
        System.arraycopy(byteArray3, 0, bArr, i9, length3);
        int i10 = i9 + length3;
        Pack.intToBigEndian(length4, bArr, i10);
        System.arraycopy(byteArray4, 0, bArr, i10 + 4, length4);
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("u1: " + this.f154243u1.toString());
        stringBuffer.append("\nu2: " + this.f154244u2.toString());
        stringBuffer.append("\ne: " + this.f154242e.toString());
        stringBuffer.append("\nv: " + this.f154245v.toString());
        return stringBuffer.toString();
    }

    public CramerShoupCiphertext(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f154243u1 = bigInteger;
        this.f154244u2 = bigInteger2;
        this.f154242e = bigInteger3;
        this.f154245v = bigInteger4;
    }

    public CramerShoupCiphertext(byte[] bArr) {
        int iBigEndianToInt = Pack.bigEndianToInt(bArr, 0);
        int i7 = 4 + iBigEndianToInt;
        this.f154243u1 = new BigInteger(Arrays.copyOfRange(bArr, 4, i7));
        int i8 = iBigEndianToInt + 8;
        int iBigEndianToInt2 = Pack.bigEndianToInt(bArr, i7) + i8;
        this.f154244u2 = new BigInteger(Arrays.copyOfRange(bArr, i8, iBigEndianToInt2));
        int iBigEndianToInt3 = Pack.bigEndianToInt(bArr, iBigEndianToInt2);
        int i9 = iBigEndianToInt2 + 4;
        int i10 = iBigEndianToInt3 + i9;
        this.f154242e = new BigInteger(Arrays.copyOfRange(bArr, i9, i10));
        int iBigEndianToInt4 = Pack.bigEndianToInt(bArr, i10);
        int i11 = i10 + 4;
        this.f154245v = new BigInteger(Arrays.copyOfRange(bArr, i11, iBigEndianToInt4 + i11));
    }
}
