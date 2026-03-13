package org.spongycastle.crypto.digests;

import androidx.recyclerview.widget.o;
import com.ahnlab.v3mobileplus.interfaces.i;
import com.posicube.reader.d;
import kotlin.jvm.internal.C7394o;
import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.crypto.tls.CipherSuite;
import org.spongycastle.math.Primes;
import org.spongycastle.util.Arrays;
import org.spongycastle.util.Memoable;

/* JADX INFO: loaded from: classes6.dex */
public final class WhirlpoolDigest implements ExtendedDigest, Memoable {
    private static final int BITCOUNT_ARRAY_SIZE = 32;
    private static final int BYTE_LENGTH = 64;
    private static final int DIGEST_LENGTH_BYTES = 64;
    private static final short[] EIGHT;
    private static final int REDUCTION_POLYNOMIAL = 285;
    private static final int ROUNDS = 10;
    private long[] _K;
    private long[] _L;
    private short[] _bitCount;
    private long[] _block;
    private byte[] _buffer;
    private int _bufferPos;
    private long[] _hash;
    private final long[] _rc;
    private long[] _state;
    private static final int[] SBOX = {24, 35, 198, 232, 135, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA256, 1, 79, 54, CipherSuite.TLS_DH_anon_WITH_AES_128_GCM_SHA256, 210, 245, 121, 111, 145, 82, 96, 188, 155, 142, 163, 12, 123, 53, 29, 224, 215, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, 46, 75, 254, 87, 21, 119, 55, 229, 159, 240, 74, 218, 88, 201, 41, 10, CipherSuite.TLS_PSK_WITH_NULL_SHA384, 160, 107, 133, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA256, 93, 16, 244, i.f33442j0, 62, 5, 103, 228, 39, 65, 139, CipherSuite.TLS_DH_anon_WITH_AES_256_GCM_SHA384, 125, 149, 216, 251, 238, 124, 102, 221, 23, 71, 158, 202, 45, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_128_CBC_SHA256, 7, CipherSuite.TLS_RSA_PSK_WITH_AES_256_GCM_SHA384, 90, 131, 51, 99, 2, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, 113, 200, 25, 73, 217, 242, 227, 91, 136, 154, 38, 50, CipherSuite.TLS_PSK_WITH_NULL_SHA256, 233, 15, 213, 128, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, d.f118715T, 52, 72, 255, 122, 144, 95, 32, 104, 26, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256, 180, 84, 147, 34, 100, 241, 115, 18, 64, 8, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA256, 236, 219, 161, 141, 61, 151, 0, 207, 43, 118, 130, 214, 27, CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA384, 175, 106, 80, 69, 243, 48, 239, 63, 85, 162, 234, 101, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 47, 192, 222, 28, 253, 77, 146, 117, 6, 138, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA256, 230, 14, 31, 98, 212, CipherSuite.TLS_PSK_WITH_AES_128_GCM_SHA256, 150, 249, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 37, 89, 132, 114, 57, 76, 94, 120, 56, 140, 209, CipherSuite.TLS_DH_DSS_WITH_AES_256_GCM_SHA384, 226, 97, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 33, 156, 30, 67, 199, 252, 4, 81, 153, 109, 13, o.f.f26872c, 223, 126, 36, 59, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 206, 17, 143, 78, CipherSuite.TLS_RSA_PSK_WITH_AES_256_CBC_SHA384, 235, 60, 129, 148, 247, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 19, 44, Primes.SMALL_FACTOR_LIMIT, 231, 110, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA256, 3, 86, 68, 127, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 42, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_128_CBC_SHA256, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 83, 220, 11, 157, 108, 49, 116, 246, 70, CipherSuite.TLS_RSA_PSK_WITH_AES_128_GCM_SHA256, 137, 20, 225, 22, 58, 105, 9, 112, CipherSuite.TLS_RSA_PSK_WITH_AES_128_CBC_SHA256, 208, 237, 204, 66, 152, CipherSuite.TLS_DH_DSS_WITH_AES_128_GCM_SHA256, 40, 92, 248, 134};

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private static final long[] f154190C0 = new long[256];

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private static final long[] f154191C1 = new long[256];

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    private static final long[] f154192C2 = new long[256];

    /* JADX INFO: renamed from: C3, reason: collision with root package name */
    private static final long[] f154193C3 = new long[256];

    /* JADX INFO: renamed from: C4, reason: collision with root package name */
    private static final long[] f154194C4 = new long[256];

    /* JADX INFO: renamed from: C5, reason: collision with root package name */
    private static final long[] f154195C5 = new long[256];

    /* JADX INFO: renamed from: C6, reason: collision with root package name */
    private static final long[] f154196C6 = new long[256];
    private static final long[] C7 = new long[256];

    static {
        short[] sArr = new short[32];
        EIGHT = sArr;
        sArr[31] = 8;
    }

    public WhirlpoolDigest() {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        for (int i7 = 0; i7 < 256; i7++) {
            int i8 = SBOX[i7];
            int iMaskWithReductionPolynomial = maskWithReductionPolynomial(i8 << 1);
            int iMaskWithReductionPolynomial2 = maskWithReductionPolynomial(iMaskWithReductionPolynomial << 1);
            int i9 = iMaskWithReductionPolynomial2 ^ i8;
            int iMaskWithReductionPolynomial3 = maskWithReductionPolynomial(iMaskWithReductionPolynomial2 << 1);
            int i10 = iMaskWithReductionPolynomial3 ^ i8;
            f154190C0[i7] = packIntoLong(i8, i8, iMaskWithReductionPolynomial2, i8, iMaskWithReductionPolynomial3, i9, iMaskWithReductionPolynomial, i10);
            f154191C1[i7] = packIntoLong(i10, i8, i8, iMaskWithReductionPolynomial2, i8, iMaskWithReductionPolynomial3, i9, iMaskWithReductionPolynomial);
            f154192C2[i7] = packIntoLong(iMaskWithReductionPolynomial, i10, i8, i8, iMaskWithReductionPolynomial2, i8, iMaskWithReductionPolynomial3, i9);
            f154193C3[i7] = packIntoLong(i9, iMaskWithReductionPolynomial, i10, i8, i8, iMaskWithReductionPolynomial2, i8, iMaskWithReductionPolynomial3);
            f154194C4[i7] = packIntoLong(iMaskWithReductionPolynomial3, i9, iMaskWithReductionPolynomial, i10, i8, i8, iMaskWithReductionPolynomial2, i8);
            f154195C5[i7] = packIntoLong(i8, iMaskWithReductionPolynomial3, i9, iMaskWithReductionPolynomial, i10, i8, i8, iMaskWithReductionPolynomial2);
            f154196C6[i7] = packIntoLong(iMaskWithReductionPolynomial2, i8, iMaskWithReductionPolynomial3, i9, iMaskWithReductionPolynomial, i10, i8, i8);
            C7[i7] = packIntoLong(i8, iMaskWithReductionPolynomial2, i8, iMaskWithReductionPolynomial3, i9, iMaskWithReductionPolynomial, i10, i8);
        }
        this._rc[0] = 0;
        for (int i11 = 1; i11 <= 10; i11++) {
            int i12 = (i11 - 1) * 8;
            this._rc[i11] = (((((((f154190C0[i12] & (-72057594037927936L)) ^ (f154191C1[i12 + 1] & 71776119061217280L)) ^ (f154192C2[i12 + 2] & 280375465082880L)) ^ (f154193C3[i12 + 3] & 1095216660480L)) ^ (f154194C4[i12 + 4] & 4278190080L)) ^ (f154195C5[i12 + 5] & 16711680)) ^ (f154196C6[i12 + 6] & 65280)) ^ (C7[i12 + 7] & 255);
        }
    }

    private long bytesToLongFromBuffer(byte[] bArr, int i7) {
        return (((long) bArr[i7 + 7]) & 255) | ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
    }

    private void convertLongToByteArray(long j7, byte[] bArr, int i7) {
        for (int i8 = 0; i8 < 8; i8++) {
            bArr[i7 + i8] = (byte) ((j7 >> (56 - (i8 * 8))) & 255);
        }
    }

    private byte[] copyBitLength() {
        byte[] bArr = new byte[32];
        for (int i7 = 0; i7 < 32; i7++) {
            bArr[i7] = (byte) (this._bitCount[i7] & 255);
        }
        return bArr;
    }

    private void finish() {
        byte[] bArrCopyBitLength = copyBitLength();
        byte[] bArr = this._buffer;
        int i7 = this._bufferPos;
        int i8 = i7 + 1;
        this._bufferPos = i8;
        bArr[i7] = (byte) (bArr[i7] | C7394o.f140444b);
        if (i8 == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        if (this._bufferPos > 32) {
            while (this._bufferPos != 0) {
                update((byte) 0);
            }
        }
        while (this._bufferPos <= 32) {
            update((byte) 0);
        }
        System.arraycopy(bArrCopyBitLength, 0, this._buffer, 32, bArrCopyBitLength.length);
        processFilledBuffer(this._buffer, 0);
    }

    private void increment() {
        int i7 = 0;
        for (int length = this._bitCount.length - 1; length >= 0; length--) {
            short[] sArr = this._bitCount;
            int i8 = (sArr[length] & 255) + EIGHT[length] + i7;
            i7 = i8 >>> 8;
            sArr[length] = (short) (i8 & 255);
        }
    }

    private int maskWithReductionPolynomial(int i7) {
        return ((long) i7) >= 256 ? i7 ^ REDUCTION_POLYNOMIAL : i7;
    }

    private long packIntoLong(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        return (((((((((long) i8) << 48) ^ (((long) i7) << 56)) ^ (((long) i9) << 40)) ^ (((long) i10) << 32)) ^ (((long) i11) << 24)) ^ (((long) i12) << 16)) ^ (((long) i13) << 8)) ^ ((long) i14);
    }

    private void processFilledBuffer(byte[] bArr, int i7) {
        for (int i8 = 0; i8 < this._state.length; i8++) {
            this._block[i8] = bytesToLongFromBuffer(this._buffer, i8 * 8);
        }
        processBlock();
        this._bufferPos = 0;
        Arrays.fill(this._buffer, (byte) 0);
    }

    @Override // org.spongycastle.util.Memoable
    public Memoable copy() {
        return new WhirlpoolDigest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        finish();
        for (int i8 = 0; i8 < 8; i8++) {
            convertLongToByteArray(this._hash[i8], bArr, (i8 * 8) + i7);
        }
        reset();
        return getDigestSize();
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Whirlpool";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 64;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 64;
    }

    protected void processBlock() {
        for (int i7 = 0; i7 < 8; i7++) {
            long[] jArr = this._state;
            long j7 = this._block[i7];
            long[] jArr2 = this._K;
            long j8 = this._hash[i7];
            jArr2[i7] = j8;
            jArr[i7] = j7 ^ j8;
        }
        int i8 = 1;
        while (i8 <= 10) {
            int i9 = 0;
            while (i9 < 8) {
                long[] jArr3 = this._L;
                jArr3[i9] = 0;
                long[] jArr4 = f154190C0;
                long[] jArr5 = this._K;
                long j9 = jArr4[((int) (jArr5[i9 & 7] >>> 56)) & 255];
                jArr3[i9] = j9;
                long j10 = f154191C1[((int) (jArr5[(i9 - 1) & 7] >>> 48)) & 255] ^ j9;
                jArr3[i9] = j10;
                long j11 = j10 ^ f154192C2[((int) (jArr5[(i9 - 2) & 7] >>> 40)) & 255];
                jArr3[i9] = j11;
                long j12 = j11 ^ f154193C3[((int) (jArr5[(i9 - 3) & 7] >>> 32)) & 255];
                jArr3[i9] = j12;
                long j13 = j12 ^ f154194C4[((int) (jArr5[(i9 - 4) & 7] >>> 24)) & 255];
                jArr3[i9] = j13;
                long j14 = j13 ^ f154195C5[((int) (jArr5[(i9 - 5) & 7] >>> 16)) & 255];
                jArr3[i9] = j14;
                long j15 = j14 ^ f154196C6[((int) (jArr5[(i9 - 6) & 7] >>> 8)) & 255];
                jArr3[i9] = j15;
                jArr3[i9] = j15 ^ C7[((int) jArr5[(i9 - 7) & 7]) & 255];
                i9++;
                i8 = i8;
            }
            int i10 = i8;
            long[] jArr6 = this._L;
            long[] jArr7 = this._K;
            System.arraycopy(jArr6, 0, jArr7, 0, jArr7.length);
            long[] jArr8 = this._K;
            jArr8[0] = jArr8[0] ^ this._rc[i10];
            for (int i11 = 0; i11 < 8; i11++) {
                long[] jArr9 = this._L;
                long j16 = this._K[i11];
                jArr9[i11] = j16;
                long[] jArr10 = f154190C0;
                long[] jArr11 = this._state;
                long j17 = jArr10[((int) (jArr11[i11 & 7] >>> 56)) & 255] ^ j16;
                jArr9[i11] = j17;
                long j18 = j17 ^ f154191C1[((int) (jArr11[(i11 - 1) & 7] >>> 48)) & 255];
                jArr9[i11] = j18;
                long j19 = j18 ^ f154192C2[((int) (jArr11[(i11 - 2) & 7] >>> 40)) & 255];
                jArr9[i11] = j19;
                long j20 = j19 ^ f154193C3[((int) (jArr11[(i11 - 3) & 7] >>> 32)) & 255];
                jArr9[i11] = j20;
                long j21 = j20 ^ f154194C4[((int) (jArr11[(i11 - 4) & 7] >>> 24)) & 255];
                jArr9[i11] = j21;
                long j22 = j21 ^ f154195C5[((int) (jArr11[(i11 - 5) & 7] >>> 16)) & 255];
                jArr9[i11] = j22;
                long j23 = j22 ^ f154196C6[((int) (jArr11[(i11 - 6) & 7] >>> 8)) & 255];
                jArr9[i11] = j23;
                jArr9[i11] = j23 ^ C7[((int) jArr11[(i11 - 7) & 7]) & 255];
            }
            long[] jArr12 = this._L;
            long[] jArr13 = this._state;
            System.arraycopy(jArr12, 0, jArr13, 0, jArr13.length);
            i8 = i10 + 1;
        }
        for (int i12 = 0; i12 < 8; i12++) {
            long[] jArr14 = this._hash;
            jArr14[i12] = jArr14[i12] ^ (this._state[i12] ^ this._block[i12]);
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this._bufferPos = 0;
        Arrays.fill(this._bitCount, (short) 0);
        Arrays.fill(this._buffer, (byte) 0);
        Arrays.fill(this._hash, 0L);
        Arrays.fill(this._K, 0L);
        Arrays.fill(this._L, 0L);
        Arrays.fill(this._block, 0L);
        Arrays.fill(this._state, 0L);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b7) {
        byte[] bArr = this._buffer;
        int i7 = this._bufferPos;
        bArr[i7] = b7;
        int i8 = i7 + 1;
        this._bufferPos = i8;
        if (i8 == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        increment();
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i7, int i8) {
        while (i8 > 0) {
            update(bArr[i7]);
            i7++;
            i8--;
        }
    }

    @Override // org.spongycastle.util.Memoable
    public void reset(Memoable memoable) {
        WhirlpoolDigest whirlpoolDigest = (WhirlpoolDigest) memoable;
        long[] jArr = whirlpoolDigest._rc;
        long[] jArr2 = this._rc;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        byte[] bArr = whirlpoolDigest._buffer;
        byte[] bArr2 = this._buffer;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this._bufferPos = whirlpoolDigest._bufferPos;
        short[] sArr = whirlpoolDigest._bitCount;
        short[] sArr2 = this._bitCount;
        System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
        long[] jArr3 = whirlpoolDigest._hash;
        long[] jArr4 = this._hash;
        System.arraycopy(jArr3, 0, jArr4, 0, jArr4.length);
        long[] jArr5 = whirlpoolDigest._K;
        long[] jArr6 = this._K;
        System.arraycopy(jArr5, 0, jArr6, 0, jArr6.length);
        long[] jArr7 = whirlpoolDigest._L;
        long[] jArr8 = this._L;
        System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
        long[] jArr9 = whirlpoolDigest._block;
        long[] jArr10 = this._block;
        System.arraycopy(jArr9, 0, jArr10, 0, jArr10.length);
        long[] jArr11 = whirlpoolDigest._state;
        long[] jArr12 = this._state;
        System.arraycopy(jArr11, 0, jArr12, 0, jArr12.length);
    }

    public WhirlpoolDigest(WhirlpoolDigest whirlpoolDigest) {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        reset(whirlpoolDigest);
    }
}
