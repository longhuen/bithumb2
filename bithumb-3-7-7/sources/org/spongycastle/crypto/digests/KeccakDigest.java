package org.spongycastle.crypto.digests;

import com.google.firebase.database.core.ValidationPath;
import kotlin.jvm.internal.C7394o;
import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class KeccakDigest implements ExtendedDigest {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    long[] f154102C;
    protected int bitsAvailableForSqueezing;
    protected int bitsInQueue;
    long[] chiC;
    protected byte[] chunk;
    protected byte[] dataQueue;
    protected int fixedOutputLength;
    protected byte[] oneByte;
    protected int rate;
    protected boolean squeezing;
    protected byte[] state;
    long[] tempA;
    private static long[] KeccakRoundConstants = keccakInitializeRoundConstants();
    private static int[] KeccakRhoOffsets = keccakInitializeRhoOffsets();

    public KeccakDigest() {
        this(288);
    }

    private void KeccakAbsorb(byte[] bArr, byte[] bArr2, int i7) {
        keccakPermutationAfterXor(bArr, bArr2, i7);
    }

    private void KeccakExtract(byte[] bArr, byte[] bArr2, int i7) {
        System.arraycopy(bArr, 0, bArr2, 0, i7 * 8);
    }

    private void KeccakExtract1024bits(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, 128);
    }

    private static boolean LFSR86540(byte[] bArr) {
        byte b7 = bArr[0];
        boolean z7 = (b7 & 1) != 0;
        if ((b7 & C7394o.f140444b) != 0) {
            bArr[0] = (byte) ((b7 << 1) ^ 113);
        } else {
            bArr[0] = (byte) (b7 << 1);
        }
        return z7;
    }

    private void absorbQueue() {
        KeccakAbsorb(this.state, this.dataQueue, this.rate / 8);
        this.bitsInQueue = 0;
    }

    private void chi(long[] jArr) {
        for (int i7 = 0; i7 < 5; i7++) {
            int i8 = 0;
            while (i8 < 5) {
                int i9 = i7 * 5;
                int i10 = i8 + 1;
                this.chiC[i8] = jArr[i8 + i9] ^ ((~jArr[(i10 % 5) + i9]) & jArr[((i8 + 2) % 5) + i9]);
                i8 = i10;
            }
            for (int i11 = 0; i11 < 5; i11++) {
                jArr[(i7 * 5) + i11] = this.chiC[i11];
            }
        }
    }

    private void clearDataQueueSection(int i7, int i8) {
        for (int i9 = i7; i9 != i7 + i8; i9++) {
            this.dataQueue[i9] = 0;
        }
    }

    private void fromBytesToWords(long[] jArr, byte[] bArr) {
        for (int i7 = 0; i7 < 25; i7++) {
            jArr[i7] = 0;
            int i8 = i7 * 8;
            for (int i9 = 0; i9 < 8; i9++) {
                jArr[i7] = jArr[i7] | ((((long) bArr[i8 + i9]) & 255) << (i9 * 8));
            }
        }
    }

    private void fromWordsToBytes(byte[] bArr, long[] jArr) {
        for (int i7 = 0; i7 < 25; i7++) {
            int i8 = i7 * 8;
            for (int i9 = 0; i9 < 8; i9++) {
                bArr[i8 + i9] = (byte) ((jArr[i7] >>> (i9 * 8)) & 255);
            }
        }
    }

    private void init(int i7) {
        if (i7 == 128) {
            initSponge(1344, 256);
            return;
        }
        if (i7 == 224) {
            initSponge(1152, 448);
            return;
        }
        if (i7 == 256) {
            initSponge(1088, 512);
            return;
        }
        if (i7 == 288) {
            initSponge(1024, 576);
        } else if (i7 == 384) {
            initSponge(832, ValidationPath.MAX_PATH_LENGTH_BYTES);
        } else {
            if (i7 != 512) {
                throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
            }
            initSponge(576, 1024);
        }
    }

    private void initSponge(int i7, int i8) {
        if (i7 + i8 != 1600) {
            throw new IllegalStateException("rate + capacity != 1600");
        }
        if (i7 <= 0 || i7 >= 1600 || i7 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.rate = i7;
        Arrays.fill(this.state, (byte) 0);
        Arrays.fill(this.dataQueue, (byte) 0);
        this.bitsInQueue = 0;
        this.squeezing = false;
        this.bitsAvailableForSqueezing = 0;
        this.fixedOutputLength = i8 / 2;
        this.chunk = new byte[i7 / 8];
        this.oneByte = new byte[1];
    }

    private void iota(long[] jArr, int i7) {
        jArr[0] = jArr[0] ^ KeccakRoundConstants[i7];
    }

    private static int[] keccakInitializeRhoOffsets() {
        int[] iArr = new int[25];
        int i7 = 0;
        iArr[0] = 0;
        int i8 = 0;
        int i9 = 1;
        while (i7 < 24) {
            int i10 = i7 + 1;
            iArr[(i9 % 5) + ((i8 % 5) * 5)] = (((i7 + 2) * i10) / 2) % 64;
            int i11 = i8 % 5;
            i8 = ((i9 * 2) + (i8 * 3)) % 5;
            i9 = i11;
            i7 = i10;
        }
        return iArr;
    }

    private static long[] keccakInitializeRoundConstants() {
        long[] jArr = new long[24];
        byte[] bArr = {1};
        for (int i7 = 0; i7 < 24; i7++) {
            jArr[i7] = 0;
            for (int i8 = 0; i8 < 7; i8++) {
                int i9 = (1 << i8) - 1;
                if (LFSR86540(bArr)) {
                    jArr[i7] = jArr[i7] ^ (1 << i9);
                }
            }
        }
        return jArr;
    }

    private void keccakPermutation(byte[] bArr) {
        long[] jArr = new long[bArr.length / 8];
        fromBytesToWords(jArr, bArr);
        keccakPermutationOnWords(jArr);
        fromWordsToBytes(bArr, jArr);
    }

    private void keccakPermutationAfterXor(byte[] bArr, byte[] bArr2, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            bArr[i8] = (byte) (bArr[i8] ^ bArr2[i8]);
        }
        keccakPermutation(bArr);
    }

    private void keccakPermutationOnWords(long[] jArr) {
        for (int i7 = 0; i7 < 24; i7++) {
            theta(jArr);
            rho(jArr);
            pi(jArr);
            chi(jArr);
            iota(jArr, i7);
        }
    }

    private void padAndSwitchToSqueezingPhase() {
        int i7 = this.bitsInQueue;
        int i8 = i7 + 1;
        int i9 = this.rate;
        if (i8 == i9) {
            byte[] bArr = this.dataQueue;
            int i10 = i7 / 8;
            bArr[i10] = (byte) ((1 << (i7 % 8)) | bArr[i10]);
            absorbQueue();
            clearDataQueueSection(0, this.rate / 8);
        } else {
            clearDataQueueSection((i7 + 7) / 8, (i9 / 8) - ((i7 + 7) / 8));
            byte[] bArr2 = this.dataQueue;
            int i11 = this.bitsInQueue;
            int i12 = i11 / 8;
            bArr2[i12] = (byte) ((1 << (i11 % 8)) | bArr2[i12]);
        }
        byte[] bArr3 = this.dataQueue;
        int i13 = this.rate;
        int i14 = (i13 - 1) / 8;
        bArr3[i14] = (byte) ((1 << ((i13 - 1) % 8)) | bArr3[i14]);
        absorbQueue();
        int i15 = this.rate;
        if (i15 == 1024) {
            KeccakExtract1024bits(this.state, this.dataQueue);
            this.bitsAvailableForSqueezing = 1024;
        } else {
            KeccakExtract(this.state, this.dataQueue, i15 / 64);
            this.bitsAvailableForSqueezing = this.rate;
        }
        this.squeezing = true;
    }

    private void pi(long[] jArr) {
        long[] jArr2 = this.tempA;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        for (int i7 = 0; i7 < 5; i7++) {
            for (int i8 = 0; i8 < 5; i8++) {
                jArr[((((i7 * 2) + (i8 * 3)) % 5) * 5) + i8] = this.tempA[(i8 * 5) + i7];
            }
        }
    }

    private void rho(long[] jArr) {
        long j7;
        for (int i7 = 0; i7 < 5; i7++) {
            for (int i8 = 0; i8 < 5; i8++) {
                int i9 = (i8 * 5) + i7;
                int i10 = KeccakRhoOffsets[i9];
                if (i10 != 0) {
                    long j8 = jArr[i9];
                    j7 = (j8 >>> (64 - i10)) ^ (j8 << i10);
                } else {
                    j7 = jArr[i9];
                }
                jArr[i9] = j7;
            }
        }
    }

    private void theta(long[] jArr) {
        for (int i7 = 0; i7 < 5; i7++) {
            this.f154102C[i7] = 0;
            for (int i8 = 0; i8 < 5; i8++) {
                long[] jArr2 = this.f154102C;
                jArr2[i7] = jArr2[i7] ^ jArr[(i8 * 5) + i7];
            }
        }
        int i9 = 0;
        while (i9 < 5) {
            long[] jArr3 = this.f154102C;
            int i10 = i9 + 1;
            long j7 = jArr3[i10 % 5];
            long j8 = ((j7 >>> 63) ^ (j7 << 1)) ^ jArr3[(i9 + 4) % 5];
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = (i11 * 5) + i9;
                jArr[i12] = jArr[i12] ^ j8;
            }
            i9 = i10;
        }
    }

    protected void absorb(byte[] bArr, int i7, long j7) {
        if (this.bitsInQueue % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue.");
        }
        if (this.squeezing) {
            throw new IllegalStateException("attempt to absorb while squeezing.");
        }
        long j8 = 0;
        while (j8 < j7) {
            int i8 = this.bitsInQueue;
            long j9 = 8;
            if (i8 == 0) {
                int i9 = this.rate;
                if (j7 >= i9 && j8 <= j7 - ((long) i9)) {
                    long j10 = (j7 - j8) / ((long) i9);
                    long j11 = 0;
                    while (j11 < j10) {
                        byte[] bArr2 = this.chunk;
                        System.arraycopy(bArr, (int) (((long) i7) + (j8 / j9) + (((long) bArr2.length) * j11)), bArr2, 0, bArr2.length);
                        byte[] bArr3 = this.state;
                        byte[] bArr4 = this.chunk;
                        KeccakAbsorb(bArr3, bArr4, bArr4.length);
                        j11++;
                        j9 = 8;
                    }
                    j8 += j10 * ((long) this.rate);
                }
            }
            int i10 = (int) (j7 - j8);
            int i11 = i10 + i8;
            int i12 = this.rate;
            if (i11 > i12) {
                i10 = i12 - i8;
            }
            int i13 = i10 % 8;
            int i14 = i10 - i13;
            System.arraycopy(bArr, ((int) (j8 / 8)) + i7, this.dataQueue, i8 / 8, i14 / 8);
            int i15 = this.bitsInQueue + i14;
            this.bitsInQueue = i15;
            j8 += (long) i14;
            if (i15 == this.rate) {
                absorbQueue();
            }
            if (i13 > 0) {
                byte[] bArr5 = this.dataQueue;
                int i16 = this.bitsInQueue;
                bArr5[i16 / 8] = (byte) (((1 << i13) - 1) & bArr[i7 + ((int) (j8 / 8))]);
                this.bitsInQueue = i16 + i13;
                j8 += (long) i13;
            }
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        squeeze(bArr, i7, this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Keccak-" + this.fixedOutputLength;
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.rate / 8;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.fixedOutputLength / 8;
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        init(this.fixedOutputLength);
    }

    protected void squeeze(byte[] bArr, int i7, long j7) {
        if (!this.squeezing) {
            padAndSwitchToSqueezingPhase();
        }
        long j8 = 0;
        if (j7 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j8 < j7) {
            if (this.bitsAvailableForSqueezing == 0) {
                keccakPermutation(this.state);
                int i8 = this.rate;
                if (i8 == 1024) {
                    KeccakExtract1024bits(this.state, this.dataQueue);
                    this.bitsAvailableForSqueezing = 1024;
                } else {
                    KeccakExtract(this.state, this.dataQueue, i8 / 64);
                    this.bitsAvailableForSqueezing = this.rate;
                }
            }
            int i9 = this.bitsAvailableForSqueezing;
            long j9 = j7 - j8;
            int i10 = ((long) i9) > j9 ? (int) j9 : i9;
            System.arraycopy(this.dataQueue, (this.rate - i9) / 8, bArr, ((int) (j8 / 8)) + i7, i10 / 8);
            this.bitsAvailableForSqueezing -= i10;
            j8 += (long) i10;
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b7) {
        byte[] bArr = this.oneByte;
        bArr[0] = b7;
        absorb(bArr, 0, 8L);
    }

    public KeccakDigest(int i7) {
        this.state = new byte[200];
        this.dataQueue = new byte[192];
        this.f154102C = new long[5];
        this.tempA = new long[25];
        this.chiC = new long[5];
        init(i7);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i7, int i8) {
        absorb(bArr, i7, ((long) i8) * 8);
    }

    protected int doFinal(byte[] bArr, int i7, byte b7, int i8) {
        if (i8 > 0) {
            byte[] bArr2 = this.oneByte;
            bArr2[0] = b7;
            absorb(bArr2, 0, i8);
        }
        squeeze(bArr, i7, this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    public KeccakDigest(KeccakDigest keccakDigest) {
        byte[] bArr = new byte[200];
        this.state = bArr;
        this.dataQueue = new byte[192];
        this.f154102C = new long[5];
        this.tempA = new long[25];
        this.chiC = new long[5];
        byte[] bArr2 = keccakDigest.state;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = keccakDigest.dataQueue;
        System.arraycopy(bArr3, 0, this.dataQueue, 0, bArr3.length);
        this.rate = keccakDigest.rate;
        this.bitsInQueue = keccakDigest.bitsInQueue;
        this.fixedOutputLength = keccakDigest.fixedOutputLength;
        this.squeezing = keccakDigest.squeezing;
        this.bitsAvailableForSqueezing = keccakDigest.bitsAvailableForSqueezing;
        this.chunk = Arrays.clone(keccakDigest.chunk);
        this.oneByte = Arrays.clone(keccakDigest.oneByte);
    }
}
