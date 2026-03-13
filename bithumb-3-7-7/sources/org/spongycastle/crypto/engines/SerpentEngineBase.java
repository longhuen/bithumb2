package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SerpentEngineBase implements BlockCipher {
    protected static final int BLOCK_SIZE = 16;
    static final int PHI = -1640531527;
    static final int ROUNDS = 32;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    protected int f154264X0;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    protected int f154265X1;

    /* JADX INFO: renamed from: X2, reason: collision with root package name */
    protected int f154266X2;

    /* JADX INFO: renamed from: X3, reason: collision with root package name */
    protected int f154267X3;
    protected boolean encrypting;
    protected int[] wKey;

    SerpentEngineBase() {
    }

    protected static int rotateLeft(int i7, int i8) {
        return (i7 >>> (-i8)) | (i7 << i8);
    }

    protected static int rotateRight(int i7, int i8) {
        return (i7 << (-i8)) | (i7 >>> i8);
    }

    protected final void LT() {
        int iRotateLeft = rotateLeft(this.f154264X0, 13);
        int iRotateLeft2 = rotateLeft(this.f154266X2, 3);
        int i7 = (this.f154265X1 ^ iRotateLeft) ^ iRotateLeft2;
        int i8 = (this.f154267X3 ^ iRotateLeft2) ^ (iRotateLeft << 3);
        this.f154265X1 = rotateLeft(i7, 1);
        int iRotateLeft3 = rotateLeft(i8, 7);
        this.f154267X3 = iRotateLeft3;
        this.f154264X0 = rotateLeft((iRotateLeft ^ this.f154265X1) ^ iRotateLeft3, 5);
        this.f154266X2 = rotateLeft((this.f154267X3 ^ iRotateLeft2) ^ (this.f154265X1 << 7), 22);
    }

    protected abstract void decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8);

    protected abstract void encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8);

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Serpent";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    protected final void ib0(int i7, int i8, int i9, int i10) {
        int i11 = ~i7;
        int i12 = i8 ^ i7;
        int i13 = (i11 | i12) ^ i10;
        int i14 = i9 ^ i13;
        int i15 = i12 ^ i14;
        this.f154266X2 = i15;
        int i16 = (i12 & i10) ^ i11;
        int i17 = (i15 & i16) ^ i13;
        this.f154265X1 = i17;
        int i18 = (i7 & i13) ^ (i17 | i14);
        this.f154267X3 = i18;
        this.f154264X0 = i18 ^ (i16 ^ i14);
    }

    protected final void ib1(int i7, int i8, int i9, int i10) {
        int i11 = i10 ^ i8;
        int i12 = i7 ^ (i8 & i11);
        int i13 = i11 ^ i12;
        int i14 = i9 ^ i13;
        this.f154267X3 = i14;
        int i15 = i8 ^ (i11 & i12);
        int i16 = i12 ^ (i14 | i15);
        this.f154265X1 = i16;
        int i17 = ~i16;
        int i18 = i15 ^ i14;
        this.f154264X0 = i17 ^ i18;
        this.f154266X2 = (i17 | i18) ^ i13;
    }

    protected final void ib2(int i7, int i8, int i9, int i10) {
        int i11 = i8 ^ i10;
        int i12 = ~i11;
        int i13 = i7 ^ i9;
        int i14 = i9 ^ i11;
        int i15 = (i8 & i14) ^ i13;
        this.f154264X0 = i15;
        int i16 = (((i7 | i12) ^ i10) | i13) ^ i11;
        this.f154267X3 = i16;
        int i17 = ~i14;
        int i18 = i16 | i15;
        this.f154265X1 = i17 ^ i18;
        this.f154266X2 = (i18 ^ i13) ^ (i10 & i17);
    }

    protected final void ib3(int i7, int i8, int i9, int i10) {
        int i11 = i7 | i8;
        int i12 = i8 ^ i9;
        int i13 = i7 ^ (i8 & i12);
        int i14 = i9 ^ i13;
        int i15 = i10 | i13;
        int i16 = i12 ^ i15;
        this.f154264X0 = i16;
        int i17 = (i15 | i12) ^ i10;
        this.f154266X2 = i14 ^ i17;
        int i18 = i11 ^ i17;
        int i19 = i13 ^ (i16 & i18);
        this.f154267X3 = i19;
        this.f154265X1 = i19 ^ (i18 ^ i16);
    }

    protected final void ib4(int i7, int i8, int i9, int i10) {
        int i11 = i8 ^ ((i9 | i10) & i7);
        int i12 = i9 ^ (i7 & i11);
        int i13 = i10 ^ i12;
        this.f154265X1 = i13;
        int i14 = ~i7;
        int i15 = (i12 & i13) ^ i11;
        this.f154267X3 = i15;
        int i16 = i10 ^ (i13 | i14);
        this.f154264X0 = i15 ^ i16;
        this.f154266X2 = (i14 ^ i13) ^ (i11 & i16);
    }

    protected final void ib5(int i7, int i8, int i9, int i10) {
        int i11 = ~i9;
        int i12 = (i8 & i11) ^ i10;
        int i13 = i7 & i12;
        int i14 = (i8 ^ i11) ^ i13;
        this.f154267X3 = i14;
        int i15 = i14 | i8;
        this.f154265X1 = i12 ^ (i7 & i15);
        int i16 = i10 | i7;
        this.f154264X0 = (i11 ^ i15) ^ i16;
        this.f154266X2 = ((i7 ^ i9) | i13) ^ (i8 & i16);
    }

    protected final void ib6(int i7, int i8, int i9, int i10) {
        int i11 = ~i7;
        int i12 = i7 ^ i8;
        int i13 = i9 ^ i12;
        int i14 = (i9 | i11) ^ i10;
        this.f154265X1 = i13 ^ i14;
        int i15 = i12 ^ (i13 & i14);
        int i16 = i14 ^ (i8 | i15);
        this.f154267X3 = i16;
        int i17 = i8 | i16;
        this.f154264X0 = i15 ^ i17;
        this.f154266X2 = (i10 & i11) ^ (i17 ^ i13);
    }

    protected final void ib7(int i7, int i8, int i9, int i10) {
        int i11 = (i7 & i8) | i9;
        int i12 = (i7 | i8) & i10;
        int i13 = i11 ^ i12;
        this.f154267X3 = i13;
        int i14 = i8 ^ i12;
        int i15 = ((i13 ^ (~i10)) | i14) ^ i7;
        this.f154265X1 = i15;
        int i16 = (i14 ^ i9) ^ (i10 | i15);
        this.f154264X0 = i16;
        this.f154266X2 = ((i7 & i13) ^ i16) ^ (i11 ^ i15);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.encrypting = z7;
            this.wKey = makeWorkingKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to " + getAlgorithmName() + " init - " + cipherParameters.getClass().getName());
    }

    protected final void inverseLT() {
        int iRotateRight = (rotateRight(this.f154266X2, 22) ^ this.f154267X3) ^ (this.f154265X1 << 7);
        int iRotateRight2 = rotateRight(this.f154264X0, 5) ^ this.f154265X1;
        int i7 = this.f154267X3;
        int i8 = iRotateRight2 ^ i7;
        int iRotateRight3 = rotateRight(i7, 7);
        int iRotateRight4 = rotateRight(this.f154265X1, 1);
        this.f154267X3 = (iRotateRight3 ^ iRotateRight) ^ (i8 << 3);
        this.f154265X1 = (iRotateRight4 ^ i8) ^ iRotateRight;
        this.f154266X2 = rotateRight(iRotateRight, 3);
        this.f154264X0 = rotateRight(i8, 13);
    }

    protected abstract int[] makeWorkingKey(byte[] bArr);

    @Override // org.spongycastle.crypto.BlockCipher
    public final int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (this.wKey == null) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i7 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.encrypting) {
            encryptBlock(bArr, i7, bArr2, i8);
            return 16;
        }
        decryptBlock(bArr, i7, bArr2, i8);
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }

    protected final void sb0(int i7, int i8, int i9, int i10) {
        int i11 = i7 ^ i10;
        int i12 = i9 ^ i11;
        int i13 = i8 ^ i12;
        int i14 = (i10 & i7) ^ i13;
        this.f154267X3 = i14;
        int i15 = i7 ^ (i8 & i11);
        this.f154266X2 = (i9 | i15) ^ i13;
        int i16 = (i12 ^ i15) & i14;
        this.f154265X1 = (~i12) ^ i16;
        this.f154264X0 = (~i15) ^ i16;
    }

    protected final void sb1(int i7, int i8, int i9, int i10) {
        int i11 = (~i7) ^ i8;
        int i12 = (i7 | i11) ^ i9;
        int i13 = i10 ^ i12;
        this.f154266X2 = i13;
        int i14 = i8 ^ (i10 | i11);
        int i15 = i13 ^ i11;
        int i16 = (i12 & i14) ^ i15;
        this.f154267X3 = i16;
        int i17 = i14 ^ i12;
        this.f154265X1 = i16 ^ i17;
        this.f154264X0 = i12 ^ (i17 & i15);
    }

    protected final void sb2(int i7, int i8, int i9, int i10) {
        int i11 = ~i7;
        int i12 = i8 ^ i10;
        int i13 = (i9 & i11) ^ i12;
        this.f154264X0 = i13;
        int i14 = i9 ^ i11;
        int i15 = i8 & (i9 ^ i13);
        int i16 = i14 ^ i15;
        this.f154267X3 = i16;
        int i17 = i7 ^ ((i15 | i10) & (i13 | i14));
        this.f154266X2 = i17;
        this.f154265X1 = (i17 ^ (i10 | i11)) ^ (i12 ^ i16);
    }

    protected final void sb3(int i7, int i8, int i9, int i10) {
        int i11 = i7 ^ i8;
        int i12 = i7 & i9;
        int i13 = i7 | i10;
        int i14 = i9 ^ i10;
        int i15 = i12 | (i11 & i13);
        int i16 = i14 ^ i15;
        this.f154266X2 = i16;
        int i17 = (i13 ^ i8) ^ i15;
        int i18 = i11 ^ (i14 & i17);
        this.f154264X0 = i18;
        int i19 = i18 & i16;
        this.f154265X1 = i17 ^ i19;
        this.f154267X3 = (i8 | i10) ^ (i14 ^ i19);
    }

    protected final void sb4(int i7, int i8, int i9, int i10) {
        int i11 = i7 ^ i10;
        int i12 = i9 ^ (i10 & i11);
        int i13 = i8 | i12;
        this.f154267X3 = i11 ^ i13;
        int i14 = ~i8;
        int i15 = (i11 | i14) ^ i12;
        this.f154264X0 = i15;
        int i16 = i14 ^ i11;
        int i17 = (i13 & i16) ^ (i15 & i7);
        this.f154266X2 = i17;
        this.f154265X1 = (i7 ^ i12) ^ (i16 & i17);
    }

    protected final void sb5(int i7, int i8, int i9, int i10) {
        int i11 = ~i7;
        int i12 = i7 ^ i8;
        int i13 = i7 ^ i10;
        int i14 = (i9 ^ i11) ^ (i12 | i13);
        this.f154264X0 = i14;
        int i15 = i10 & i14;
        int i16 = (i12 ^ i14) ^ i15;
        this.f154265X1 = i16;
        int i17 = i13 ^ (i14 | i11);
        this.f154266X2 = (i12 | i15) ^ i17;
        this.f154267X3 = (i17 & i16) ^ (i8 ^ i15);
    }

    protected final void sb6(int i7, int i8, int i9, int i10) {
        int i11 = ~i7;
        int i12 = i7 ^ i10;
        int i13 = i8 ^ i12;
        int i14 = i9 ^ (i11 | i12);
        int i15 = i8 ^ i14;
        this.f154265X1 = i15;
        int i16 = (i12 | i15) ^ i10;
        int i17 = (i14 & i16) ^ i13;
        this.f154266X2 = i17;
        int i18 = i16 ^ i14;
        this.f154264X0 = i17 ^ i18;
        this.f154267X3 = (i18 & i13) ^ (~i14);
    }

    protected final void sb7(int i7, int i8, int i9, int i10) {
        int i11 = i8 ^ i9;
        int i12 = (i9 & i11) ^ i10;
        int i13 = i7 ^ i12;
        int i14 = i8 ^ ((i10 | i11) & i13);
        this.f154265X1 = i14;
        int i15 = (i7 & i13) ^ i11;
        this.f154267X3 = i15;
        int i16 = (i14 | i12) ^ i13;
        int i17 = i12 ^ (i15 & i16);
        this.f154266X2 = i17;
        this.f154264X0 = (i15 & i17) ^ (~i16);
    }
}
