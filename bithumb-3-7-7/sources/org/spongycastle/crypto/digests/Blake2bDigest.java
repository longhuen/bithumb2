package org.spongycastle.crypto.digests;

import android.R;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class Blake2bDigest implements ExtendedDigest {
    private static final int BLOCK_LENGTH_BYTES = 128;
    private static final long[] blake2b_IV = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    private static final byte[][] blake2b_sigma = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, oms_ab.f122597c, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, oms_ab.f122597c, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, oms_ab.f122597c, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, oms_ab.f122597c, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, oms_ab.f122597c, 6, 8, 3, 13}, new byte[]{2, oms_ab.f122597c, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{oms_ab.f122597c, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, oms_ab.f122597c, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, oms_ab.f122597c, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, oms_ab.f122597c, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, oms_ab.f122597c, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, oms_ab.f122597c, 0, 2, 11, 7, 5, 3}};
    private static int rOUNDS = 12;
    private byte[] buffer;
    private int bufferPos;
    private long[] chainValue;
    private int digestLength;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f154088f0;
    private long[] internalState;
    private byte[] key;
    private int keyLength;
    private byte[] personalization;
    private byte[] salt;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private long f154089t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private long f154090t1;

    public Blake2bDigest() {
        this(512);
    }

    private void G(long j7, long j8, int i7, int i8, int i9, int i10) {
        long[] jArr = this.internalState;
        long j9 = jArr[i7] + jArr[i8] + j7;
        jArr[i7] = j9;
        jArr[i10] = rotr64(jArr[i10] ^ j9, 32);
        long[] jArr2 = this.internalState;
        long j10 = jArr2[i9] + jArr2[i10];
        jArr2[i9] = j10;
        jArr2[i8] = rotr64(j10 ^ jArr2[i8], 24);
        long[] jArr3 = this.internalState;
        long j11 = jArr3[i7] + jArr3[i8] + j8;
        jArr3[i7] = j11;
        jArr3[i10] = rotr64(jArr3[i10] ^ j11, 16);
        long[] jArr4 = this.internalState;
        long j12 = jArr4[i9] + jArr4[i10];
        jArr4[i9] = j12;
        jArr4[i8] = rotr64(j12 ^ jArr4[i8], 63);
    }

    private final long bytes2long(byte[] bArr, int i7) {
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    private void compress(byte[] bArr, int i7) {
        initializeInternalState();
        long[] jArr = new long[16];
        int i8 = 0;
        for (int i9 = 0; i9 < 16; i9++) {
            jArr[i9] = bytes2long(bArr, (i9 * 8) + i7);
        }
        for (int i10 = 0; i10 < rOUNDS; i10++) {
            byte[][] bArr2 = blake2b_sigma;
            byte[] bArr3 = bArr2[i10];
            G(jArr[bArr3[0]], jArr[bArr3[1]], 0, 4, 8, 12);
            byte[] bArr4 = bArr2[i10];
            G(jArr[bArr4[2]], jArr[bArr4[3]], 1, 5, 9, 13);
            byte[] bArr5 = bArr2[i10];
            G(jArr[bArr5[4]], jArr[bArr5[5]], 2, 6, 10, 14);
            byte[] bArr6 = bArr2[i10];
            G(jArr[bArr6[6]], jArr[bArr6[7]], 3, 7, 11, 15);
            byte[] bArr7 = bArr2[i10];
            G(jArr[bArr7[8]], jArr[bArr7[9]], 0, 5, 10, 15);
            byte[] bArr8 = bArr2[i10];
            G(jArr[bArr8[10]], jArr[bArr8[11]], 1, 6, 11, 12);
            byte[] bArr9 = bArr2[i10];
            G(jArr[bArr9[12]], jArr[bArr9[13]], 2, 7, 8, 13);
            byte[] bArr10 = bArr2[i10];
            G(jArr[bArr10[14]], jArr[bArr10[15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.chainValue;
            if (i8 >= jArr2.length) {
                return;
            }
            long j7 = jArr2[i8];
            long[] jArr3 = this.internalState;
            jArr2[i8] = (j7 ^ jArr3[i8]) ^ jArr3[i8 + 8];
            i8++;
        }
    }

    private void init() {
        if (this.chainValue == null) {
            long[] jArr = {jArr[0] ^ ((long) ((this.digestLength | (this.keyLength << 8)) | R.attr.theme)), jArr[1], jArr[2], jArr[3], j, jArr[5], 0, 0};
            this.chainValue = jArr;
            long[] jArr2 = blake2b_IV;
            long j7 = jArr2[4];
            byte[] bArr = this.salt;
            if (bArr != null) {
                jArr[4] = j7 ^ bytes2long(bArr, 0);
                long[] jArr3 = this.chainValue;
                jArr3[5] = jArr3[5] ^ bytes2long(this.salt, 8);
            }
            long[] jArr4 = this.chainValue;
            long j8 = jArr2[6];
            jArr4[6] = j8;
            jArr4[7] = jArr2[7];
            byte[] bArr2 = this.personalization;
            if (bArr2 != null) {
                jArr4[6] = bytes2long(bArr2, 0) ^ j8;
                long[] jArr5 = this.chainValue;
                jArr5[7] = jArr5[7] ^ bytes2long(this.personalization, 8);
            }
        }
    }

    private void initializeInternalState() {
        long[] jArr = this.chainValue;
        System.arraycopy(jArr, 0, this.internalState, 0, jArr.length);
        long[] jArr2 = blake2b_IV;
        System.arraycopy(jArr2, 0, this.internalState, this.chainValue.length, 4);
        long[] jArr3 = this.internalState;
        jArr3[12] = this.f154089t0 ^ jArr2[4];
        jArr3[13] = this.f154090t1 ^ jArr2[5];
        jArr3[14] = this.f154088f0 ^ jArr2[6];
        jArr3[15] = jArr2[7];
    }

    private final byte[] long2bytes(long j7) {
        return new byte[]{(byte) j7, (byte) (j7 >> 8), (byte) (j7 >> 16), (byte) (j7 >> 24), (byte) (j7 >> 32), (byte) (j7 >> 40), (byte) (j7 >> 48), (byte) (j7 >> 56)};
    }

    private long rotr64(long j7, int i7) {
        return (j7 << (64 - i7)) | (j7 >>> i7);
    }

    public void clearKey() {
        byte[] bArr = this.key;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            Arrays.fill(this.buffer, (byte) 0);
        }
    }

    public void clearSalt() {
        byte[] bArr = this.salt;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        long[] jArr;
        int i8;
        this.f154088f0 = -1L;
        long j7 = this.f154089t0;
        int i9 = this.bufferPos;
        long j8 = j7 + ((long) i9);
        this.f154089t0 = j8;
        if (j8 < 0 && i9 > (-j8)) {
            this.f154090t1++;
        }
        compress(this.buffer, 0);
        Arrays.fill(this.buffer, (byte) 0);
        Arrays.fill(this.internalState, 0L);
        int i10 = 0;
        while (true) {
            jArr = this.chainValue;
            if (i10 >= jArr.length || (i8 = i10 * 8) >= this.digestLength) {
                break;
            }
            byte[] bArrLong2bytes = long2bytes(jArr[i10]);
            int i11 = this.digestLength;
            if (i8 < i11 - 8) {
                System.arraycopy(bArrLong2bytes, 0, bArr, i8 + i7, 8);
            } else {
                System.arraycopy(bArrLong2bytes, 0, bArr, i7 + i8, i11 - i8);
            }
            i10++;
        }
        Arrays.fill(jArr, 0L);
        reset();
        return this.digestLength;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Blake2b";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 128;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.bufferPos = 0;
        this.f154088f0 = 0L;
        this.f154089t0 = 0L;
        this.f154090t1 = 0L;
        this.chainValue = null;
        byte[] bArr = this.key;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
            this.bufferPos = 128;
        }
        init();
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b7) {
        int i7 = this.bufferPos;
        if (128 - i7 != 0) {
            this.buffer[i7] = b7;
            this.bufferPos = i7 + 1;
            return;
        }
        long j7 = this.f154089t0 + 128;
        this.f154089t0 = j7;
        if (j7 == 0) {
            this.f154090t1++;
        }
        compress(this.buffer, 0);
        Arrays.fill(this.buffer, (byte) 0);
        this.buffer[0] = b7;
        this.bufferPos = 1;
    }

    public Blake2bDigest(Blake2bDigest blake2bDigest) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f154089t0 = 0L;
        this.f154090t1 = 0L;
        this.f154088f0 = 0L;
        this.bufferPos = blake2bDigest.bufferPos;
        this.buffer = Arrays.clone(blake2bDigest.buffer);
        this.keyLength = blake2bDigest.keyLength;
        this.key = Arrays.clone(blake2bDigest.key);
        this.digestLength = blake2bDigest.digestLength;
        this.chainValue = Arrays.clone(blake2bDigest.chainValue);
        this.personalization = Arrays.clone(this.personalization);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i7, int i8) {
        int i9;
        if (bArr == null || i8 == 0) {
            return;
        }
        int i10 = this.bufferPos;
        if (i10 != 0) {
            i9 = 128 - i10;
            if (i9 < i8) {
                System.arraycopy(bArr, i7, this.buffer, i10, i9);
                long j7 = this.f154089t0 + 128;
                this.f154089t0 = j7;
                if (j7 == 0) {
                    this.f154090t1++;
                }
                compress(this.buffer, 0);
                this.bufferPos = 0;
                Arrays.fill(this.buffer, (byte) 0);
            } else {
                System.arraycopy(bArr, i7, this.buffer, i10, i8);
                this.bufferPos += i8;
                return;
            }
        } else {
            i9 = 0;
        }
        int i11 = i8 + i7;
        int i12 = i11 - 128;
        int i13 = i7 + i9;
        while (i13 < i12) {
            long j8 = this.f154089t0 + 128;
            this.f154089t0 = j8;
            if (j8 == 0) {
                this.f154090t1++;
            }
            compress(bArr, i13);
            i13 += 128;
        }
        int i14 = i11 - i13;
        System.arraycopy(bArr, i13, this.buffer, 0, i14);
        this.bufferPos += i14;
    }

    public Blake2bDigest(int i7) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f154089t0 = 0L;
        this.f154090t1 = 0L;
        this.f154088f0 = 0L;
        if (i7 != 160 && i7 != 256 && i7 != 384 && i7 != 512) {
            throw new IllegalArgumentException("Blake2b digest restricted to one of [160, 256, 384, 512]");
        }
        this.buffer = new byte[128];
        this.keyLength = 0;
        this.digestLength = i7 / 8;
        init();
    }

    public Blake2bDigest(byte[] bArr) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f154089t0 = 0L;
        this.f154090t1 = 0L;
        this.f154088f0 = 0L;
        this.buffer = new byte[128];
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.key = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            if (bArr.length <= 64) {
                this.keyLength = bArr.length;
                System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
                this.bufferPos = 128;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        this.digestLength = 64;
        init();
    }

    public Blake2bDigest(byte[] bArr, int i7, byte[] bArr2, byte[] bArr3) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f154089t0 = 0L;
        this.f154090t1 = 0L;
        this.f154088f0 = 0L;
        this.buffer = new byte[128];
        if (i7 >= 1 && i7 <= 64) {
            this.digestLength = i7;
            if (bArr2 != null) {
                if (bArr2.length == 16) {
                    byte[] bArr4 = new byte[16];
                    this.salt = bArr4;
                    System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
                } else {
                    throw new IllegalArgumentException("salt length must be exactly 16 bytes");
                }
            }
            if (bArr3 != null) {
                if (bArr3.length == 16) {
                    byte[] bArr5 = new byte[16];
                    this.personalization = bArr5;
                    System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
                } else {
                    throw new IllegalArgumentException("personalization length must be exactly 16 bytes");
                }
            }
            if (bArr != null) {
                byte[] bArr6 = new byte[bArr.length];
                this.key = bArr6;
                System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
                if (bArr.length <= 64) {
                    this.keyLength = bArr.length;
                    System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
                    this.bufferPos = 128;
                } else {
                    throw new IllegalArgumentException("Keys > 64 are not supported");
                }
            }
            init();
            return;
        }
        throw new IllegalArgumentException("Invalid digest length (required: 1 - 64)");
    }
}
