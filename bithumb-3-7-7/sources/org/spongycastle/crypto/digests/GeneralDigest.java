package org.spongycastle.crypto.digests;

import kotlin.jvm.internal.C7394o;
import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.util.Memoable;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GeneralDigest implements ExtendedDigest, Memoable {
    private static final int BYTE_LENGTH = 64;
    private long byteCount;
    private final byte[] xBuf;
    private int xBufOff;

    protected GeneralDigest() {
        this.xBuf = new byte[4];
        this.xBufOff = 0;
    }

    protected void copyIn(GeneralDigest generalDigest) {
        byte[] bArr = generalDigest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = generalDigest.xBufOff;
        this.byteCount = generalDigest.byteCount;
    }

    public void finish() {
        long j7 = this.byteCount << 3;
        update(C7394o.f140444b);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        processLength(j7);
        processBlock();
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 64;
    }

    protected void populateState(byte[] bArr) {
        System.arraycopy(this.xBuf, 0, bArr, 0, this.xBufOff);
        Pack.intToBigEndian(this.xBufOff, bArr, 4);
        Pack.longToBigEndian(this.byteCount, bArr, 8);
    }

    protected abstract void processBlock();

    protected abstract void processLength(long j7);

    protected abstract void processWord(byte[] bArr, int i7);

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.byteCount = 0L;
        this.xBufOff = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i7 >= bArr.length) {
                return;
            }
            bArr[i7] = 0;
            i7++;
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b7) {
        byte[] bArr = this.xBuf;
        int i7 = this.xBufOff;
        int i8 = i7 + 1;
        this.xBufOff = i8;
        bArr[i7] = b7;
        if (i8 == bArr.length) {
            processWord(bArr, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    protected GeneralDigest(GeneralDigest generalDigest) {
        this.xBuf = new byte[4];
        copyIn(generalDigest);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i7, int i8) {
        int i9 = 0;
        int iMax = Math.max(0, i8);
        if (this.xBufOff != 0) {
            int i10 = 0;
            while (true) {
                if (i10 >= iMax) {
                    i9 = i10;
                    break;
                }
                byte[] bArr2 = this.xBuf;
                int i11 = this.xBufOff;
                int i12 = i11 + 1;
                this.xBufOff = i12;
                int i13 = i10 + 1;
                bArr2[i11] = bArr[i10 + i7];
                if (i12 == 4) {
                    processWord(bArr2, 0);
                    this.xBufOff = 0;
                    i9 = i13;
                    break;
                }
                i10 = i13;
            }
        }
        int i14 = ((iMax - i9) & (-4)) + i9;
        while (i9 < i14) {
            processWord(bArr, i7 + i9);
            i9 += 4;
        }
        while (i9 < iMax) {
            byte[] bArr3 = this.xBuf;
            int i15 = this.xBufOff;
            this.xBufOff = i15 + 1;
            bArr3[i15] = bArr[i9 + i7];
            i9++;
        }
        this.byteCount += (long) iMax;
    }

    protected GeneralDigest(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        this.xBuf = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.xBufOff = Pack.bigEndianToInt(bArr, 4);
        this.byteCount = Pack.bigEndianToLong(bArr, 8);
    }
}
