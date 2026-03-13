package org.spongycastle.pqc.crypto.gmss;

import java.lang.reflect.Array;
import kotlin.w0;
import org.spongycastle.crypto.Digest;
import org.spongycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.spongycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes6.dex */
public class GMSSRootSig {
    private long big8;
    private int checksum;
    private int counter;
    private GMSSRandom gmssRandom;
    private byte[] hash;
    private int height;
    private int ii;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f154586k;
    private int keysize;
    private int mdsize;
    private Digest messDigestOTS;
    private int messagesize;
    private byte[] privateKeyOTS;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f154587r;
    private byte[] seed;
    private byte[] sign;
    private int steps;
    private int test;
    private long test8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f154588w;

    public GMSSRootSig(Digest digest, byte[][] bArr, int[] iArr) {
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        this.counter = iArr[0];
        this.test = iArr[1];
        this.ii = iArr[2];
        this.f154587r = iArr[3];
        this.steps = iArr[4];
        this.keysize = iArr[5];
        this.height = iArr[6];
        this.f154588w = iArr[7];
        this.checksum = iArr[8];
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        int i7 = this.f154588w;
        this.f154586k = (1 << i7) - 1;
        this.messagesize = (int) Math.ceil(((double) (digestSize << 3)) / ((double) i7));
        this.privateKeyOTS = bArr[0];
        this.seed = bArr[1];
        this.hash = bArr[2];
        this.sign = bArr[3];
        byte[] bArr2 = bArr[4];
        this.test8 = (((long) (bArr2[1] & w0.f144910d)) << 8) | ((long) (bArr2[0] & w0.f144910d)) | (((long) (bArr2[2] & w0.f144910d)) << 16) | (((long) (bArr2[3] & w0.f144910d)) << 24) | (((long) (bArr2[4] & w0.f144910d)) << 32) | (((long) (bArr2[5] & w0.f144910d)) << 40) | (((long) (bArr2[6] & w0.f144910d)) << 48) | (((long) (bArr2[7] & w0.f144910d)) << 56);
        this.big8 = ((long) (bArr2[8] & w0.f144910d)) | (((long) (bArr2[9] & w0.f144910d)) << 8) | (((long) (bArr2[10] & w0.f144910d)) << 16) | (((long) (bArr2[11] & w0.f144910d)) << 24) | (((long) (bArr2[12] & w0.f144910d)) << 32) | (((long) (bArr2[13] & w0.f144910d)) << 40) | (((long) (bArr2[14] & w0.f144910d)) << 48) | (((long) (bArr2[15] & w0.f144910d)) << 56);
    }

    private void oneStep() {
        int i7 = this.f154588w;
        if (8 % i7 == 0) {
            int i8 = this.test;
            if (i8 == 0) {
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
                int i9 = this.ii;
                if (i9 < this.mdsize) {
                    byte[] bArr = this.hash;
                    byte b7 = bArr[i9];
                    this.test = this.f154586k & b7;
                    bArr[i9] = (byte) (b7 >>> this.f154588w);
                } else {
                    int i10 = this.checksum;
                    this.test = this.f154586k & i10;
                    this.checksum = i10 >>> this.f154588w;
                }
            } else if (i8 > 0) {
                Digest digest = this.messDigestOTS;
                byte[] bArr2 = this.privateKeyOTS;
                digest.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr3;
                this.messDigestOTS.doFinal(bArr3, 0);
                this.test--;
            }
            if (this.test == 0) {
                byte[] bArr4 = this.privateKeyOTS;
                byte[] bArr5 = this.sign;
                int i11 = this.counter;
                int i12 = this.mdsize;
                System.arraycopy(bArr4, 0, bArr5, i11 * i12, i12);
                int i13 = this.counter + 1;
                this.counter = i13;
                if (i13 % (8 / this.f154588w) == 0) {
                    this.ii++;
                    return;
                }
                return;
            }
            return;
        }
        if (i7 < 8) {
            int i14 = this.test;
            if (i14 == 0) {
                int i15 = this.counter;
                if (i15 % 8 == 0) {
                    int i16 = this.ii;
                    int i17 = this.mdsize;
                    if (i16 < i17) {
                        this.big8 = 0L;
                        if (i15 < ((i17 / i7) << 3)) {
                            for (int i18 = 0; i18 < this.f154588w; i18++) {
                                long j7 = this.big8;
                                byte[] bArr6 = this.hash;
                                int i19 = this.ii;
                                this.big8 = j7 ^ ((long) ((bArr6[i19] & w0.f144910d) << (i18 << 3)));
                                this.ii = i19 + 1;
                            }
                        } else {
                            for (int i20 = 0; i20 < this.mdsize % this.f154588w; i20++) {
                                long j8 = this.big8;
                                byte[] bArr7 = this.hash;
                                int i21 = this.ii;
                                this.big8 = j8 ^ ((long) ((bArr7[i21] & w0.f144910d) << (i20 << 3)));
                                this.ii = i21 + 1;
                            }
                        }
                    }
                }
                if (this.counter == this.messagesize) {
                    this.big8 = this.checksum;
                }
                this.test = (int) (this.big8 & ((long) this.f154586k));
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else if (i14 > 0) {
                Digest digest2 = this.messDigestOTS;
                byte[] bArr8 = this.privateKeyOTS;
                digest2.update(bArr8, 0, bArr8.length);
                byte[] bArr9 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr9;
                this.messDigestOTS.doFinal(bArr9, 0);
                this.test--;
            }
            if (this.test == 0) {
                byte[] bArr10 = this.privateKeyOTS;
                byte[] bArr11 = this.sign;
                int i22 = this.counter;
                int i23 = this.mdsize;
                System.arraycopy(bArr10, 0, bArr11, i22 * i23, i23);
                this.big8 >>>= this.f154588w;
                this.counter++;
                return;
            }
            return;
        }
        if (i7 < 57) {
            long j9 = this.test8;
            if (j9 == 0) {
                this.big8 = 0L;
                this.ii = 0;
                int i24 = this.f154587r;
                int i25 = i24 % 8;
                int i26 = i24 >>> 3;
                int i27 = this.mdsize;
                if (i26 < i27) {
                    if (i24 <= (i27 << 3) - i7) {
                        int i28 = i24 + i7;
                        this.f154587r = i28;
                        i27 = (i28 + 7) >>> 3;
                    } else {
                        this.f154587r = i24 + i7;
                    }
                    while (i26 < i27) {
                        long j10 = this.big8;
                        int i29 = this.hash[i26] & w0.f144910d;
                        int i30 = this.ii;
                        this.big8 = j10 ^ ((long) (i29 << (i30 << 3)));
                        this.ii = i30 + 1;
                        i26++;
                    }
                    long j11 = this.big8 >>> i25;
                    this.big8 = j11;
                    this.test8 = j11 & ((long) this.f154586k);
                } else {
                    int i31 = this.checksum;
                    this.test8 = this.f154586k & i31;
                    this.checksum = i31 >>> i7;
                }
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else if (j9 > 0) {
                Digest digest3 = this.messDigestOTS;
                byte[] bArr12 = this.privateKeyOTS;
                digest3.update(bArr12, 0, bArr12.length);
                byte[] bArr13 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr13;
                this.messDigestOTS.doFinal(bArr13, 0);
                this.test8--;
            }
            if (this.test8 == 0) {
                byte[] bArr14 = this.privateKeyOTS;
                byte[] bArr15 = this.sign;
                int i32 = this.counter;
                int i33 = this.mdsize;
                System.arraycopy(bArr14, 0, bArr15, i32 * i33, i33);
                this.counter++;
            }
        }
    }

    public int getLog(int i7) {
        int i8 = 1;
        int i9 = 2;
        while (i9 < i7) {
            i9 <<= 1;
            i8++;
        }
        return i8;
    }

    public byte[] getSig() {
        return this.sign;
    }

    public byte[][] getStatByte() {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 5, this.mdsize);
        bArr[0] = this.privateKeyOTS;
        bArr[1] = this.seed;
        bArr[2] = this.hash;
        bArr[3] = this.sign;
        bArr[4] = getStatLong();
        return bArr;
    }

    public int[] getStatInt() {
        return new int[]{this.counter, this.test, this.ii, this.f154587r, this.steps, this.keysize, this.height, this.f154588w, this.checksum};
    }

    public byte[] getStatLong() {
        long j7 = this.test8;
        long j8 = this.big8;
        return new byte[]{(byte) (j7 & 255), (byte) ((j7 >> 8) & 255), (byte) ((j7 >> 16) & 255), (byte) ((j7 >> 24) & 255), (byte) ((j7 >> 32) & 255), (byte) ((j7 >> 40) & 255), (byte) ((j7 >> 48) & 255), (byte) ((j7 >> 56) & 255), (byte) (j8 & 255), (byte) ((j8 >> 8) & 255), (byte) ((j8 >> 16) & 255), (byte) ((j8 >> 24) & 255), (byte) ((j8 >> 32) & 255), (byte) ((j8 >> 40) & 255), (byte) ((j8 >> 48) & 255), (byte) (255 & (j8 >> 56))};
    }

    public void initSign(byte[] bArr, byte[] bArr2) {
        int i7;
        int i8;
        this.hash = new byte[this.mdsize];
        this.messDigestOTS.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
        this.hash = bArr3;
        this.messDigestOTS.doFinal(bArr3, 0);
        int i9 = this.mdsize;
        byte[] bArr4 = new byte[i9];
        System.arraycopy(this.hash, 0, bArr4, 0, i9);
        int log = getLog((this.messagesize << this.f154588w) + 1);
        int i10 = this.f154588w;
        int i11 = 8;
        if (8 % i10 == 0) {
            int i12 = 8 / i10;
            i7 = 0;
            for (int i13 = 0; i13 < this.mdsize; i13++) {
                for (int i14 = 0; i14 < i12; i14++) {
                    byte b7 = bArr4[i13];
                    i7 += this.f154586k & b7;
                    bArr4[i13] = (byte) (b7 >>> this.f154588w);
                }
            }
            int i15 = (this.messagesize << this.f154588w) - i7;
            this.checksum = i15;
            int i16 = 0;
            while (i16 < log) {
                i7 += this.f154586k & i15;
                int i17 = this.f154588w;
                i15 >>>= i17;
                i16 += i17;
            }
        } else if (i10 < 8) {
            int i18 = this.mdsize / i10;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i19 < i18) {
                long j7 = 0;
                for (int i22 = 0; i22 < this.f154588w; i22++) {
                    j7 ^= (long) ((bArr4[i20] & w0.f144910d) << (i22 << 3));
                    i20++;
                }
                int i23 = 0;
                while (i23 < i11) {
                    i21 += (int) (((long) this.f154586k) & j7);
                    j7 >>>= this.f154588w;
                    i23++;
                    i18 = i18;
                    i11 = 8;
                }
                i19++;
                i11 = 8;
            }
            int i24 = this.mdsize % this.f154588w;
            long j8 = 0;
            for (int i25 = 0; i25 < i24; i25++) {
                j8 ^= (long) ((bArr4[i20] & w0.f144910d) << (i25 << 3));
                i20++;
            }
            int i26 = i24 << 3;
            int i27 = 0;
            while (i27 < i26) {
                i21 += (int) (((long) this.f154586k) & j8);
                int i28 = this.f154588w;
                j8 >>>= i28;
                i27 += i28;
            }
            int i29 = (this.messagesize << this.f154588w) - i21;
            this.checksum = i29;
            i7 = i21;
            int i30 = 0;
            while (i30 < log) {
                i7 += this.f154586k & i29;
                int i31 = this.f154588w;
                i29 >>>= i31;
                i30 += i31;
            }
        } else if (i10 < 57) {
            int i32 = 0;
            int i33 = 0;
            while (true) {
                i8 = this.mdsize;
                int i34 = this.f154588w;
                if (i32 > (i8 << 3) - i34) {
                    break;
                }
                int i35 = i32 % 8;
                i32 += i34;
                int i36 = (i32 + 7) >>> 3;
                long j9 = 0;
                int i37 = 0;
                for (int i38 = i32 >>> 3; i38 < i36; i38++) {
                    j9 ^= (long) ((bArr4[i38] & w0.f144910d) << (i37 << 3));
                    i37++;
                }
                i33 = (int) (((long) i33) + ((j9 >>> i35) & ((long) this.f154586k)));
            }
            int i39 = i32 >>> 3;
            if (i39 < i8) {
                int i40 = i32 % 8;
                int i41 = 0;
                long j10 = 0;
                while (i39 < this.mdsize) {
                    j10 ^= (long) ((bArr4[i39] & w0.f144910d) << (i41 << 3));
                    i41++;
                    i39++;
                }
                i33 = (int) (((long) i33) + ((j10 >>> i40) & ((long) this.f154586k)));
            }
            int i42 = (this.messagesize << this.f154588w) - i33;
            this.checksum = i42;
            i7 = i33;
            int i43 = 0;
            while (i43 < log) {
                i7 += this.f154586k & i42;
                int i44 = this.f154588w;
                i42 >>>= i44;
                i43 += i44;
            }
        } else {
            i7 = 0;
        }
        int iCeil = this.messagesize + ((int) Math.ceil(((double) log) / ((double) this.f154588w)));
        this.keysize = iCeil;
        this.steps = (int) Math.ceil(((double) (iCeil + i7)) / ((double) (1 << this.height)));
        int i45 = this.keysize;
        int i46 = this.mdsize;
        this.sign = new byte[i45 * i46];
        this.counter = 0;
        this.test = 0;
        this.ii = 0;
        this.test8 = 0L;
        this.f154587r = 0;
        this.privateKeyOTS = new byte[i46];
        byte[] bArr5 = new byte[i46];
        this.seed = bArr5;
        System.arraycopy(bArr, 0, bArr5, 0, i46);
    }

    public String toString() {
        String str = "" + this.big8 + "  ";
        int[] statInt = getStatInt();
        byte[][] statByte = getStatByte();
        for (int i7 = 0; i7 < 9; i7++) {
            str = str + statInt[i7] + " ";
        }
        for (int i8 = 0; i8 < 5; i8++) {
            str = str + new String(Hex.encode(statByte[i8])) + " ";
        }
        return str;
    }

    public boolean updateSign() {
        for (int i7 = 0; i7 < this.steps; i7++) {
            if (this.counter < this.keysize) {
                oneStep();
            }
            if (this.counter == this.keysize) {
                return true;
            }
        }
        return false;
    }

    public GMSSRootSig(Digest digest, int i7, int i8) {
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        this.f154588w = i7;
        this.height = i8;
        this.f154586k = (1 << i7) - 1;
        this.messagesize = (int) Math.ceil(((double) (digestSize << 3)) / ((double) i7));
    }
}
