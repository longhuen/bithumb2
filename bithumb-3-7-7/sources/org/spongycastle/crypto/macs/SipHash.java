package org.spongycastle.crypto.macs;

import com.btckorea.bithumb.native_.presentation.wallet.fragment.WalletHistoryDepositDetailFragment;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class SipHash implements Mac {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f154307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f154308d;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected long f154309k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    protected long f154310k1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected long f154311m;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    protected long f154312v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected long f154313v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    protected long f154314v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    protected long f154315v3;
    protected int wordCount;
    protected int wordPos;

    public SipHash() {
        this.f154311m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
        this.f154307c = 2;
        this.f154308d = 4;
    }

    protected static long rotateLeft(long j7, int i7) {
        return (j7 >>> (-i7)) | (j7 << i7);
    }

    protected void applySipRounds(int i7) {
        long jRotateLeft = this.f154312v0;
        long jRotateLeft2 = this.f154313v1;
        long jRotateLeft3 = this.f154314v2;
        long jRotateLeft4 = this.f154315v3;
        for (int i8 = 0; i8 < i7; i8++) {
            long j7 = jRotateLeft + jRotateLeft2;
            long j8 = jRotateLeft3 + jRotateLeft4;
            long jRotateLeft5 = rotateLeft(jRotateLeft2, 13) ^ j7;
            long jRotateLeft6 = rotateLeft(jRotateLeft4, 16) ^ j8;
            long j9 = j8 + jRotateLeft5;
            jRotateLeft = rotateLeft(j7, 32) + jRotateLeft6;
            jRotateLeft2 = rotateLeft(jRotateLeft5, 17) ^ j9;
            jRotateLeft4 = rotateLeft(jRotateLeft6, 21) ^ jRotateLeft;
            jRotateLeft3 = rotateLeft(j9, 32);
        }
        this.f154312v0 = jRotateLeft;
        this.f154313v1 = jRotateLeft2;
        this.f154314v2 = jRotateLeft3;
        this.f154315v3 = jRotateLeft4;
    }

    public long doFinal() throws IllegalStateException, DataLengthException {
        long j7 = this.f154311m;
        int i7 = this.wordPos;
        this.f154311m = ((j7 >>> ((7 - i7) << 3)) >>> 8) | ((((long) ((this.wordCount << 3) + i7)) & 255) << 56);
        processMessageWord();
        this.f154314v2 ^= 255;
        applySipRounds(this.f154308d);
        long j8 = ((this.f154312v0 ^ this.f154313v1) ^ this.f154314v2) ^ this.f154315v3;
        reset();
        return j8;
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return "SipHash-" + this.f154307c + WalletHistoryDepositDetailFragment.f84427V4 + this.f154308d;
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("'params' must be an instance of KeyParameter");
        }
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        if (key.length != 16) {
            throw new IllegalArgumentException("'params' must be a 128-bit key");
        }
        this.f154309k0 = Pack.littleEndianToLong(key, 0);
        this.f154310k1 = Pack.littleEndianToLong(key, 8);
        reset();
    }

    protected void processMessageWord() {
        this.wordCount++;
        this.f154315v3 ^= this.f154311m;
        applySipRounds(this.f154307c);
        this.f154312v0 ^= this.f154311m;
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        long j7 = this.f154309k0;
        this.f154312v0 = 8317987319222330741L ^ j7;
        long j8 = this.f154310k1;
        this.f154313v1 = 7237128888997146477L ^ j8;
        this.f154314v2 = j7 ^ 7816392313619706465L;
        this.f154315v3 = 8387220255154660723L ^ j8;
        this.f154311m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b7) throws IllegalStateException {
        this.f154311m = (this.f154311m >>> 8) | ((((long) b7) & 255) << 56);
        int i7 = this.wordPos + 1;
        this.wordPos = i7;
        if (i7 == 8) {
            processMessageWord();
            this.wordPos = 0;
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i7, int i8) throws IllegalStateException, DataLengthException {
        int i9 = i8 & (-8);
        int i10 = this.wordPos;
        int i11 = 0;
        if (i10 == 0) {
            while (i11 < i9) {
                this.f154311m = Pack.littleEndianToLong(bArr, i7 + i11);
                processMessageWord();
                i11 += 8;
            }
            while (i11 < i8) {
                this.f154311m = (this.f154311m >>> 8) | ((((long) bArr[i7 + i11]) & 255) << 56);
                i11++;
            }
            this.wordPos = i8 - i9;
            return;
        }
        int i12 = i10 << 3;
        int i13 = 0;
        while (i13 < i9) {
            long jLittleEndianToLong = Pack.littleEndianToLong(bArr, i7 + i13);
            this.f154311m = (this.f154311m >>> (-i12)) | (jLittleEndianToLong << i12);
            processMessageWord();
            this.f154311m = jLittleEndianToLong;
            i13 += 8;
        }
        while (i13 < i8) {
            this.f154311m = (this.f154311m >>> 8) | ((((long) bArr[i7 + i13]) & 255) << 56);
            int i14 = this.wordPos + 1;
            this.wordPos = i14;
            if (i14 == 8) {
                processMessageWord();
                this.wordPos = 0;
            }
            i13++;
        }
    }

    public SipHash(int i7, int i8) {
        this.f154311m = 0L;
        this.wordPos = 0;
        this.wordCount = 0;
        this.f154307c = i7;
        this.f154308d = i8;
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i7) throws IllegalStateException, DataLengthException {
        Pack.longToLittleEndian(doFinal(), bArr, i7);
        return 8;
    }
}
