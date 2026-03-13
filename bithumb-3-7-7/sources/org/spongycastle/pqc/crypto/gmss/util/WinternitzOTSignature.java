package org.spongycastle.pqc.crypto.gmss.util;

import java.lang.reflect.Array;
import kotlin.w0;
import org.spongycastle.crypto.Digest;

/* JADX INFO: loaded from: classes6.dex */
public class WinternitzOTSignature {
    private int checksumsize;
    private GMSSRandom gmssRandom;
    private int keysize;
    private int mdsize;
    private Digest messDigestOTS;
    private int messagesize;
    private byte[][] privateKeyOTS;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f154590w;

    public WinternitzOTSignature(byte[] bArr, Digest digest, int i7) {
        this.f154590w = i7;
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        int digestSize = this.messDigestOTS.getDigestSize();
        this.mdsize = digestSize;
        double d7 = i7;
        int iCeil = (int) Math.ceil(((double) (digestSize << 3)) / d7);
        this.messagesize = iCeil;
        int log = getLog((iCeil << i7) + 1);
        this.checksumsize = log;
        int iCeil2 = this.messagesize + ((int) Math.ceil(((double) log) / d7));
        this.keysize = iCeil2;
        this.privateKeyOTS = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, iCeil2, this.mdsize);
        int i8 = this.mdsize;
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, 0, bArr2, 0, i8);
        for (int i9 = 0; i9 < this.keysize; i9++) {
            this.privateKeyOTS[i9] = this.gmssRandom.nextSeed(bArr2);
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

    public byte[][] getPrivateKey() {
        return this.privateKeyOTS;
    }

    public byte[] getPublicKey() {
        int i7 = this.keysize;
        int i8 = this.mdsize;
        int i9 = i7 * i8;
        byte[] bArr = new byte[i9];
        byte[] bArr2 = new byte[i8];
        int i10 = 1 << this.f154590w;
        for (int i11 = 0; i11 < this.keysize; i11++) {
            Digest digest = this.messDigestOTS;
            byte[] bArr3 = this.privateKeyOTS[i11];
            digest.update(bArr3, 0, bArr3.length);
            byte[] bArr4 = new byte[this.messDigestOTS.getDigestSize()];
            this.messDigestOTS.doFinal(bArr4, 0);
            for (int i12 = 2; i12 < i10; i12++) {
                this.messDigestOTS.update(bArr4, 0, bArr4.length);
                bArr4 = new byte[this.messDigestOTS.getDigestSize()];
                this.messDigestOTS.doFinal(bArr4, 0);
            }
            int i13 = this.mdsize;
            System.arraycopy(bArr4, 0, bArr, i13 * i11, i13);
        }
        this.messDigestOTS.update(bArr, 0, i9);
        byte[] bArr5 = new byte[this.messDigestOTS.getDigestSize()];
        this.messDigestOTS.doFinal(bArr5, 0);
        return bArr5;
    }

    public byte[] getSignature(byte[] bArr) {
        int i7;
        int i8 = this.keysize;
        int i9 = this.mdsize;
        byte[] bArr2 = new byte[i8 * i9];
        byte[] bArr3 = new byte[i9];
        this.messDigestOTS.update(bArr, 0, bArr.length);
        int digestSize = this.messDigestOTS.getDigestSize();
        byte[] bArr4 = new byte[digestSize];
        this.messDigestOTS.doFinal(bArr4, 0);
        int i10 = this.f154590w;
        int i11 = 8;
        if (8 % i10 == 0) {
            int i12 = 8 / i10;
            int i13 = (1 << i10) - 1;
            byte[] bArr5 = new byte[this.mdsize];
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < digestSize; i16++) {
                for (int i17 = 0; i17 < i12; i17++) {
                    int i18 = bArr4[i16] & i13;
                    i14 += i18;
                    System.arraycopy(this.privateKeyOTS[i15], 0, bArr5, 0, this.mdsize);
                    while (i18 > 0) {
                        this.messDigestOTS.update(bArr5, 0, bArr5.length);
                        bArr5 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr5, 0);
                        i18--;
                    }
                    int i19 = this.mdsize;
                    System.arraycopy(bArr5, 0, bArr2, i15 * i19, i19);
                    bArr4[i16] = (byte) (bArr4[i16] >>> this.f154590w);
                    i15++;
                }
            }
            int i20 = (this.messagesize << this.f154590w) - i14;
            int i21 = 0;
            while (i21 < this.checksumsize) {
                System.arraycopy(this.privateKeyOTS[i15], 0, bArr5, 0, this.mdsize);
                for (int i22 = i20 & i13; i22 > 0; i22--) {
                    this.messDigestOTS.update(bArr5, 0, bArr5.length);
                    bArr5 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr5, 0);
                }
                int i23 = this.mdsize;
                System.arraycopy(bArr5, 0, bArr2, i15 * i23, i23);
                int i24 = this.f154590w;
                i20 >>>= i24;
                i15++;
                i21 += i24;
            }
        } else if (i10 < 8) {
            int i25 = this.mdsize;
            int i26 = i25 / i10;
            int i27 = (1 << i10) - 1;
            byte[] bArr6 = new byte[i25];
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            while (i28 < i26) {
                long j7 = 0;
                for (int i32 = 0; i32 < this.f154590w; i32++) {
                    j7 ^= (long) ((bArr4[i29] & w0.f144910d) << (i32 << 3));
                    i29++;
                }
                int i33 = 0;
                while (i33 < i11) {
                    int i34 = i26;
                    int i35 = (int) (j7 & ((long) i27));
                    i31 += i35;
                    System.arraycopy(this.privateKeyOTS[i30], 0, bArr6, 0, this.mdsize);
                    while (i35 > 0) {
                        this.messDigestOTS.update(bArr6, 0, bArr6.length);
                        bArr6 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr6, 0);
                        i35--;
                    }
                    int i36 = this.mdsize;
                    System.arraycopy(bArr6, 0, bArr2, i30 * i36, i36);
                    j7 >>>= this.f154590w;
                    i30++;
                    i33++;
                    i26 = i34;
                    i11 = 8;
                }
                i28++;
                i11 = 8;
            }
            int i37 = this.mdsize % this.f154590w;
            int i38 = 0;
            long j8 = 0;
            while (i38 < i37) {
                j8 ^= (long) ((bArr4[i29] & w0.f144910d) << (i38 << 3));
                i29++;
                i38++;
                i37 = i37;
            }
            int i39 = i37 << 3;
            int i40 = 0;
            while (i40 < i39) {
                int i41 = (int) (((long) i27) & j8);
                i31 += i41;
                System.arraycopy(this.privateKeyOTS[i30], 0, bArr6, 0, this.mdsize);
                while (i41 > 0) {
                    this.messDigestOTS.update(bArr6, 0, bArr6.length);
                    bArr6 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr6, 0);
                    i41--;
                }
                int i42 = this.mdsize;
                System.arraycopy(bArr6, 0, bArr2, i30 * i42, i42);
                int i43 = this.f154590w;
                j8 >>>= i43;
                i30++;
                i40 += i43;
            }
            int i44 = (this.messagesize << this.f154590w) - i31;
            int i45 = 0;
            while (i45 < this.checksumsize) {
                System.arraycopy(this.privateKeyOTS[i30], 0, bArr6, 0, this.mdsize);
                for (int i46 = i44 & i27; i46 > 0; i46--) {
                    this.messDigestOTS.update(bArr6, 0, bArr6.length);
                    bArr6 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr6, 0);
                }
                int i47 = this.mdsize;
                System.arraycopy(bArr6, 0, bArr2, i30 * i47, i47);
                int i48 = this.f154590w;
                i44 >>>= i48;
                i30++;
                i45 += i48;
            }
        } else if (i10 < 57) {
            int i49 = this.mdsize;
            int i50 = (i49 << 3) - i10;
            int i51 = (1 << i10) - 1;
            byte[] bArr7 = new byte[i49];
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            while (i53 <= i50) {
                int i55 = i53 % 8;
                i53 += this.f154590w;
                int i56 = (i53 + 7) >>> 3;
                int i57 = 0;
                long j9 = 0;
                for (int i58 = i53 >>> 3; i58 < i56; i58++) {
                    j9 ^= (long) ((bArr4[i58] & w0.f144910d) << (i57 << 3));
                    i57++;
                }
                long j10 = (j9 >>> i55) & ((long) i51);
                i52 = (int) (((long) i52) + j10);
                System.arraycopy(this.privateKeyOTS[i54], 0, bArr7, 0, this.mdsize);
                while (j10 > 0) {
                    this.messDigestOTS.update(bArr7, 0, bArr7.length);
                    bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr7, 0);
                    j10--;
                }
                int i59 = this.mdsize;
                System.arraycopy(bArr7, 0, bArr2, i54 * i59, i59);
                i54++;
            }
            int i60 = i53 >>> 3;
            if (i60 < this.mdsize) {
                int i61 = i53 % 8;
                int i62 = 0;
                long j11 = 0;
                while (true) {
                    i7 = this.mdsize;
                    if (i60 >= i7) {
                        break;
                    }
                    j11 ^= (long) ((bArr4[i60] & w0.f144910d) << (i62 << 3));
                    i62++;
                    i60++;
                }
                long j12 = (j11 >>> i61) & ((long) i51);
                i52 = (int) (((long) i52) + j12);
                System.arraycopy(this.privateKeyOTS[i54], 0, bArr7, 0, i7);
                while (j12 > 0) {
                    this.messDigestOTS.update(bArr7, 0, bArr7.length);
                    bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr7, 0);
                    j12--;
                }
                int i63 = this.mdsize;
                System.arraycopy(bArr7, 0, bArr2, i54 * i63, i63);
                i54++;
            }
            int i64 = (this.messagesize << this.f154590w) - i52;
            int i65 = i54;
            int i66 = 0;
            while (i66 < this.checksumsize) {
                System.arraycopy(this.privateKeyOTS[i65], 0, bArr7, 0, this.mdsize);
                for (long j13 = i64 & i51; j13 > 0; j13--) {
                    this.messDigestOTS.update(bArr7, 0, bArr7.length);
                    bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr7, 0);
                }
                int i67 = this.mdsize;
                System.arraycopy(bArr7, 0, bArr2, i65 * i67, i67);
                int i68 = this.f154590w;
                i64 >>>= i68;
                i65++;
                i66 += i68;
            }
        }
        return bArr2;
    }
}
