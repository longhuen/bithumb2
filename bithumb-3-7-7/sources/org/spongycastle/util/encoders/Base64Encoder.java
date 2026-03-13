package org.spongycastle.util.encoders;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.io.encoding.a;
import kotlin.w0;
import okio.k0;

/* JADX INFO: loaded from: classes6.dex */
public class Base64Encoder implements Encoder {
    protected final byte[] encodingTable = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    protected byte padding = a.f140210i;
    protected final byte[] decodingTable = new byte[128];

    public Base64Encoder() {
        initialiseDecodingTable();
    }

    private int decodeLastBlock(OutputStream outputStream, char c7, char c8, char c9, char c10) throws IOException {
        char c11 = this.padding;
        if (c9 == c11) {
            byte[] bArr = this.decodingTable;
            byte b7 = bArr[c7];
            byte b8 = bArr[c8];
            if ((b7 | b8) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b7 << 2) | (b8 >> 4));
            return 1;
        }
        if (c10 == c11) {
            byte[] bArr2 = this.decodingTable;
            byte b9 = bArr2[c7];
            byte b10 = bArr2[c8];
            byte b11 = bArr2[c9];
            if ((b9 | b10 | b11) < 0) {
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            outputStream.write((b9 << 2) | (b10 >> 4));
            outputStream.write((b10 << 4) | (b11 >> 2));
            return 2;
        }
        byte[] bArr3 = this.decodingTable;
        byte b12 = bArr3[c7];
        byte b13 = bArr3[c8];
        byte b14 = bArr3[c9];
        byte b15 = bArr3[c10];
        if ((b12 | b13 | b14 | b15) < 0) {
            throw new IOException("invalid characters encountered at end of base64 data");
        }
        outputStream.write((b12 << 2) | (b13 >> 4));
        outputStream.write((b13 << 4) | (b14 >> 2));
        outputStream.write((b14 << 6) | b15);
        return 3;
    }

    private boolean ignore(char c7) {
        return c7 == '\n' || c7 == '\r' || c7 == '\t' || c7 == ' ';
    }

    private int nextI(byte[] bArr, int i7, int i8) {
        while (i7 < i8 && ignore((char) bArr[i7])) {
            i7++;
        }
        return i7;
    }

    @Override // org.spongycastle.util.encoders.Encoder
    public int decode(byte[] bArr, int i7, int i8, OutputStream outputStream) throws IOException {
        int i9 = i8 + i7;
        while (i9 > i7 && ignore((char) bArr[i9 - 1])) {
            i9--;
        }
        int i10 = i9 - 4;
        int iNextI = nextI(bArr, i7, i10);
        int i11 = 0;
        while (iNextI < i10) {
            int i12 = iNextI + 1;
            byte b7 = this.decodingTable[bArr[iNextI]];
            int iNextI2 = nextI(bArr, i12, i10);
            int i13 = iNextI2 + 1;
            byte b8 = this.decodingTable[bArr[iNextI2]];
            int iNextI3 = nextI(bArr, i13, i10);
            int i14 = iNextI3 + 1;
            byte b9 = this.decodingTable[bArr[iNextI3]];
            int iNextI4 = nextI(bArr, i14, i10);
            int i15 = iNextI4 + 1;
            byte b10 = this.decodingTable[bArr[iNextI4]];
            if ((b7 | b8 | b9 | b10) < 0) {
                throw new IOException("invalid characters encountered in base64 data");
            }
            outputStream.write((b7 << 2) | (b8 >> 4));
            outputStream.write((b8 << 4) | (b9 >> 2));
            outputStream.write((b9 << 6) | b10);
            i11 += 3;
            iNextI = nextI(bArr, i15, i10);
        }
        return i11 + decodeLastBlock(outputStream, (char) bArr[i10], (char) bArr[i9 - 3], (char) bArr[i9 - 2], (char) bArr[i9 - 1]);
    }

    @Override // org.spongycastle.util.encoders.Encoder
    public int encode(byte[] bArr, int i7, int i8, OutputStream outputStream) throws IOException {
        int i9;
        int i10 = i8 % 3;
        int i11 = i8 - i10;
        int i12 = i7;
        while (true) {
            i9 = i7 + i11;
            if (i12 >= i9) {
                break;
            }
            int i13 = bArr[i12] & w0.f144910d;
            int i14 = bArr[i12 + 1] & w0.f144910d;
            byte b7 = bArr[i12 + 2];
            int i15 = b7 & w0.f144910d;
            outputStream.write(this.encodingTable[(i13 >>> 2) & 63]);
            outputStream.write(this.encodingTable[((i13 << 4) | (i14 >>> 4)) & 63]);
            outputStream.write(this.encodingTable[((i14 << 2) | (i15 >>> 6)) & 63]);
            outputStream.write(this.encodingTable[b7 & k0.f150821a]);
            i12 += 3;
        }
        if (i10 == 1) {
            int i16 = bArr[i9] & w0.f144910d;
            outputStream.write(this.encodingTable[(i16 >>> 2) & 63]);
            outputStream.write(this.encodingTable[(i16 << 4) & 63]);
            outputStream.write(this.padding);
            outputStream.write(this.padding);
        } else if (i10 == 2) {
            int i17 = bArr[i9] & w0.f144910d;
            int i18 = bArr[i9 + 1] & w0.f144910d;
            outputStream.write(this.encodingTable[(i17 >>> 2) & 63]);
            outputStream.write(this.encodingTable[((i17 << 4) | (i18 >>> 4)) & 63]);
            outputStream.write(this.encodingTable[(i18 << 2) & 63]);
            outputStream.write(this.padding);
        }
        return ((i11 / 3) * 4) + (i10 == 0 ? 0 : 4);
    }

    protected void initialiseDecodingTable() {
        int i7 = 0;
        int i8 = 0;
        while (true) {
            byte[] bArr = this.decodingTable;
            if (i8 >= bArr.length) {
                break;
            }
            bArr[i8] = -1;
            i8++;
        }
        while (true) {
            byte[] bArr2 = this.encodingTable;
            if (i7 >= bArr2.length) {
                return;
            }
            this.decodingTable[bArr2[i7]] = (byte) i7;
            i7++;
        }
    }

    private int nextI(String str, int i7, int i8) {
        while (i7 < i8 && ignore(str.charAt(i7))) {
            i7++;
        }
        return i7;
    }

    @Override // org.spongycastle.util.encoders.Encoder
    public int decode(String str, OutputStream outputStream) throws IOException {
        int length = str.length();
        while (length > 0 && ignore(str.charAt(length - 1))) {
            length--;
        }
        int i7 = length - 4;
        int i8 = 0;
        int iNextI = nextI(str, 0, i7);
        while (iNextI < i7) {
            int i9 = iNextI + 1;
            byte b7 = this.decodingTable[str.charAt(iNextI)];
            int iNextI2 = nextI(str, i9, i7);
            int i10 = iNextI2 + 1;
            byte b8 = this.decodingTable[str.charAt(iNextI2)];
            int iNextI3 = nextI(str, i10, i7);
            int i11 = iNextI3 + 1;
            byte b9 = this.decodingTable[str.charAt(iNextI3)];
            int iNextI4 = nextI(str, i11, i7);
            int i12 = iNextI4 + 1;
            byte b10 = this.decodingTable[str.charAt(iNextI4)];
            if ((b7 | b8 | b9 | b10) >= 0) {
                outputStream.write((b7 << 2) | (b8 >> 4));
                outputStream.write((b8 << 4) | (b9 >> 2));
                outputStream.write((b9 << 6) | b10);
                i8 += 3;
                iNextI = nextI(str, i12, i7);
            } else {
                throw new IOException("invalid characters encountered in base64 data");
            }
        }
        return i8 + decodeLastBlock(outputStream, str.charAt(i7), str.charAt(length - 3), str.charAt(length - 2), str.charAt(length - 1));
    }
}
