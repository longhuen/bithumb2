package org.spongycastle.crypto.tls;

/* JADX INFO: loaded from: classes6.dex */
public class ByteQueue {
    private static final int DEFAULT_CAPACITY = 1024;
    private int available;
    private byte[] databuf;
    private int skipped;

    public ByteQueue() {
        this(1024);
    }

    public static int nextTwoPow(int i7) {
        int i8 = i7 | (i7 >> 1);
        int i9 = i8 | (i8 >> 2);
        int i10 = i9 | (i9 >> 4);
        int i11 = i10 | (i10 >> 8);
        return (i11 | (i11 >> 16)) + 1;
    }

    public void addData(byte[] bArr, int i7, int i8) {
        int i9 = this.skipped;
        int i10 = this.available;
        if (i9 + i10 + i8 > this.databuf.length) {
            int iNextTwoPow = nextTwoPow(i10 + i8);
            byte[] bArr2 = this.databuf;
            if (iNextTwoPow > bArr2.length) {
                byte[] bArr3 = new byte[iNextTwoPow];
                System.arraycopy(bArr2, this.skipped, bArr3, 0, this.available);
                this.databuf = bArr3;
            } else {
                System.arraycopy(bArr2, this.skipped, bArr2, 0, this.available);
            }
            this.skipped = 0;
        }
        System.arraycopy(bArr, i7, this.databuf, this.skipped + this.available, i8);
        this.available += i8;
    }

    public int available() {
        return this.available;
    }

    public void read(byte[] bArr, int i7, int i8, int i9) {
        if (bArr.length - i7 >= i8) {
            if (this.available - i9 < i8) {
                throw new IllegalStateException("Not enough data to read");
            }
            System.arraycopy(this.databuf, this.skipped + i9, bArr, i7, i8);
        } else {
            throw new IllegalArgumentException("Buffer size of " + bArr.length + " is too small for a read of " + i8 + " bytes");
        }
    }

    public void removeData(int i7) {
        int i8 = this.available;
        if (i7 <= i8) {
            this.available = i8 - i7;
            this.skipped += i7;
            return;
        }
        throw new IllegalStateException("Cannot remove " + i7 + " bytes, only got " + this.available);
    }

    public int size() {
        return this.available;
    }

    public ByteQueue(int i7) {
        this.skipped = 0;
        this.available = 0;
        this.databuf = new byte[i7];
    }

    public void removeData(byte[] bArr, int i7, int i8, int i9) {
        read(bArr, i7, i8, i9);
        removeData(i9 + i8);
    }

    public byte[] removeData(int i7, int i8) {
        byte[] bArr = new byte[i7];
        removeData(bArr, 0, i7, i8);
        return bArr;
    }
}
