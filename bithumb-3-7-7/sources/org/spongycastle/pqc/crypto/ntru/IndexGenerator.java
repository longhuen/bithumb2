package org.spongycastle.pqc.crypto.ntru;

import kotlin.w0;
import org.spongycastle.crypto.Digest;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class IndexGenerator {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f154626N;
    private BitString buf;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f154627c;
    private int hLen;
    private Digest hashAlg;
    private boolean initialized;
    private int minCallsR;
    private byte[] seed;
    private int totLen = 0;
    private int remLen = 0;
    private int counter = 0;

    IndexGenerator(byte[] bArr, NTRUEncryptionParameters nTRUEncryptionParameters) {
        this.seed = bArr;
        this.f154626N = nTRUEncryptionParameters.f154631N;
        this.f154627c = nTRUEncryptionParameters.f154632c;
        this.minCallsR = nTRUEncryptionParameters.minCallsR;
        Digest digest = nTRUEncryptionParameters.hashAlg;
        this.hashAlg = digest;
        this.hLen = digest.getDigestSize();
        this.initialized = false;
    }

    private void appendHash(BitString bitString, byte[] bArr) {
        Digest digest = this.hashAlg;
        byte[] bArr2 = this.seed;
        digest.update(bArr2, 0, bArr2.length);
        putInt(this.hashAlg, this.counter);
        this.hashAlg.doFinal(bArr, 0);
        bitString.appendBits(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] copyOf(byte[] bArr, int i7) {
        byte[] bArr2 = new byte[i7];
        if (i7 >= bArr.length) {
            i7 = bArr.length;
        }
        System.arraycopy(bArr, 0, bArr2, 0, i7);
        return bArr2;
    }

    private void putInt(Digest digest, int i7) {
        digest.update((byte) (i7 >> 24));
        digest.update((byte) (i7 >> 16));
        digest.update((byte) (i7 >> 8));
        digest.update((byte) i7);
    }

    int nextIndex() {
        int leadingAsInt;
        int i7;
        int i8;
        int i9;
        if (!this.initialized) {
            this.buf = new BitString();
            byte[] bArr = new byte[this.hashAlg.getDigestSize()];
            while (true) {
                int i10 = this.counter;
                i9 = this.minCallsR;
                if (i10 >= i9) {
                    break;
                }
                appendHash(this.buf, bArr);
                this.counter++;
            }
            int i11 = i9 * 8 * this.hLen;
            this.totLen = i11;
            this.remLen = i11;
            this.initialized = true;
        }
        do {
            this.totLen += this.f154627c;
            BitString trailing = this.buf.getTrailing(this.remLen);
            int i12 = this.remLen;
            int i13 = this.f154627c;
            if (i12 < i13) {
                int i14 = i13 - i12;
                int i15 = this.counter;
                int i16 = this.hLen;
                int i17 = i15 + (((i14 + i16) - 1) / i16);
                byte[] bArr2 = new byte[this.hashAlg.getDigestSize()];
                while (this.counter < i17) {
                    appendHash(trailing, bArr2);
                    this.counter++;
                    int i18 = this.hLen;
                    if (i14 > i18 * 8) {
                        i14 -= i18 * 8;
                    }
                }
                this.remLen = (this.hLen * 8) - i14;
                BitString bitString = new BitString();
                this.buf = bitString;
                bitString.appendBits(bArr2);
            } else {
                this.remLen = i12 - i13;
            }
            leadingAsInt = trailing.getLeadingAsInt(this.f154627c);
            i7 = this.f154627c;
            i8 = this.f154626N;
        } while (leadingAsInt >= (1 << i7) - ((1 << i7) % i8));
        return leadingAsInt % i8;
    }

    public static class BitString {
        byte[] bytes = new byte[4];
        int lastByteBits;
        int numBytes;

        void appendBits(byte[] bArr) {
            for (int i7 = 0; i7 != bArr.length; i7++) {
                appendBits(bArr[i7]);
            }
        }

        public byte[] getBytes() {
            return Arrays.clone(this.bytes);
        }

        public int getLeadingAsInt(int i7) {
            int i8 = (((this.numBytes - 1) * 8) + this.lastByteBits) - i7;
            int i9 = i8 / 8;
            int i10 = i8 % 8;
            int i11 = (this.bytes[i9] & w0.f144910d) >>> i10;
            int i12 = 8 - i10;
            while (true) {
                i9++;
                if (i9 >= this.numBytes) {
                    return i11;
                }
                i11 |= (this.bytes[i9] & w0.f144910d) << i12;
                i12 += 8;
            }
        }

        public BitString getTrailing(int i7) {
            int i8;
            BitString bitString = new BitString();
            int i9 = (i7 + 7) / 8;
            bitString.numBytes = i9;
            bitString.bytes = new byte[i9];
            int i10 = 0;
            while (true) {
                i8 = bitString.numBytes;
                if (i10 >= i8) {
                    break;
                }
                bitString.bytes[i10] = this.bytes[i10];
                i10++;
            }
            int i11 = i7 % 8;
            bitString.lastByteBits = i11;
            if (i11 == 0) {
                bitString.lastByteBits = 8;
            } else {
                int i12 = 32 - i11;
                byte[] bArr = bitString.bytes;
                bArr[i8 - 1] = (byte) ((bArr[i8 - 1] << i12) >>> i12);
            }
            return bitString;
        }

        public void appendBits(byte b7) {
            int i7 = this.numBytes;
            byte[] bArr = this.bytes;
            if (i7 == bArr.length) {
                this.bytes = IndexGenerator.copyOf(bArr, bArr.length * 2);
            }
            int i8 = this.numBytes;
            if (i8 == 0) {
                this.numBytes = 1;
                this.bytes[0] = b7;
                this.lastByteBits = 8;
                return;
            }
            int i9 = this.lastByteBits;
            if (i9 == 8) {
                byte[] bArr2 = this.bytes;
                this.numBytes = i8 + 1;
                bArr2[i8] = b7;
                return;
            }
            byte[] bArr3 = this.bytes;
            int i10 = i8 - 1;
            byte b8 = bArr3[i10];
            int i11 = b7 & w0.f144910d;
            bArr3[i10] = (byte) ((i11 << i9) | b8);
            this.numBytes = i8 + 1;
            bArr3[i8] = (byte) (i11 >> (8 - i9));
        }
    }
}
