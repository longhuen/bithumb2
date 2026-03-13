package org.spongycastle.pqc.crypto.gmss.util;

import kotlin.w0;
import org.spongycastle.crypto.Digest;

/* JADX INFO: loaded from: classes6.dex */
public class WinternitzOTSVerify {
    private Digest messDigestOTS;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f154589w;

    public WinternitzOTSVerify(Digest digest, int i7) {
        this.f154589w = i7;
        this.messDigestOTS = digest;
    }

    public byte[] Verify(byte[] bArr, byte[] bArr2) {
        int i7;
        byte[] bArr3 = bArr2;
        int digestSize = this.messDigestOTS.getDigestSize();
        byte[] bArr4 = new byte[digestSize];
        int i8 = 0;
        this.messDigestOTS.update(bArr, 0, bArr.length);
        int digestSize2 = this.messDigestOTS.getDigestSize();
        byte[] bArr5 = new byte[digestSize2];
        this.messDigestOTS.doFinal(bArr5, 0);
        int i9 = digestSize << 3;
        int i10 = this.f154589w;
        int i11 = ((i10 - 1) + i9) / i10;
        int log = getLog((i11 << i10) + 1);
        int i12 = this.f154589w;
        int i13 = ((((log + i12) - 1) / i12) + i11) * digestSize;
        if (i13 != bArr3.length) {
            return null;
        }
        byte[] bArr6 = new byte[i13];
        int i14 = 8;
        if (8 % i12 == 0) {
            int i15 = 8 / i12;
            int i16 = (1 << i12) - 1;
            byte[] bArr7 = new byte[digestSize];
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i17 < digestSize2) {
                while (i8 < i15) {
                    int i20 = bArr5[i17] & i16;
                    i18 += i20;
                    int i21 = digestSize2;
                    int i22 = i19 * digestSize;
                    int i23 = i15;
                    System.arraycopy(bArr3, i22, bArr7, 0, digestSize);
                    int i24 = i20;
                    while (i24 < i16) {
                        this.messDigestOTS.update(bArr7, 0, bArr7.length);
                        bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr7, 0);
                        i24++;
                        i18 = i18;
                        i13 = i13;
                    }
                    System.arraycopy(bArr7, 0, bArr6, i22, digestSize);
                    bArr5[i17] = (byte) (bArr5[i17] >>> this.f154589w);
                    i19++;
                    i8++;
                    digestSize2 = i21;
                    bArr3 = bArr2;
                    i15 = i23;
                }
                i17++;
                bArr3 = bArr2;
                i8 = 0;
            }
            i7 = i13;
            int i25 = (i11 << this.f154589w) - i18;
            int i26 = 0;
            while (i26 < log) {
                int i27 = i19 * digestSize;
                System.arraycopy(bArr2, i27, bArr7, 0, digestSize);
                for (int i28 = i25 & i16; i28 < i16; i28++) {
                    this.messDigestOTS.update(bArr7, 0, bArr7.length);
                    bArr7 = new byte[this.messDigestOTS.getDigestSize()];
                    this.messDigestOTS.doFinal(bArr7, 0);
                }
                System.arraycopy(bArr7, 0, bArr6, i27, digestSize);
                int i29 = this.f154589w;
                i25 >>>= i29;
                i19++;
                i26 += i29;
            }
        } else {
            i7 = i13;
            if (i12 < 8) {
                int i30 = digestSize / i12;
                int i31 = (1 << i12) - 1;
                byte[] bArr8 = new byte[digestSize];
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                while (i32 < i30) {
                    int i36 = 0;
                    long j7 = 0;
                    while (i36 < this.f154589w) {
                        j7 ^= (long) ((bArr5[i33] & w0.f144910d) << (i36 << 3));
                        i33++;
                        i36++;
                        bArr8 = bArr8;
                    }
                    int i37 = 0;
                    while (i37 < i14) {
                        int i38 = i32;
                        int i39 = (int) (j7 & ((long) i31));
                        i34 += i39;
                        int i40 = i35 * digestSize;
                        System.arraycopy(bArr3, i40, bArr8, 0, digestSize);
                        while (i39 < i31) {
                            this.messDigestOTS.update(bArr8, 0, bArr8.length);
                            bArr8 = new byte[this.messDigestOTS.getDigestSize()];
                            this.messDigestOTS.doFinal(bArr8, 0);
                            i39++;
                            i30 = i30;
                            i33 = i33;
                        }
                        System.arraycopy(bArr8, 0, bArr6, i40, digestSize);
                        j7 >>>= this.f154589w;
                        i35++;
                        i37++;
                        i32 = i38;
                        i14 = 8;
                    }
                    i32++;
                    i14 = 8;
                }
                byte[] bArr9 = bArr8;
                int i41 = digestSize % this.f154589w;
                long j8 = 0;
                for (int i42 = 0; i42 < i41; i42++) {
                    j8 ^= (long) ((bArr5[i33] & 255) << (i42 << 3));
                    i33++;
                }
                int i43 = i41 << 3;
                byte[] bArr10 = bArr9;
                int i44 = 0;
                while (i44 < i43) {
                    int i45 = (int) (j8 & ((long) i31));
                    i34 += i45;
                    int i46 = i35 * digestSize;
                    System.arraycopy(bArr3, i46, bArr10, 0, digestSize);
                    while (i45 < i31) {
                        this.messDigestOTS.update(bArr10, 0, bArr10.length);
                        bArr10 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr10, 0);
                        i45++;
                    }
                    System.arraycopy(bArr10, 0, bArr6, i46, digestSize);
                    int i47 = this.f154589w;
                    j8 >>>= i47;
                    i35++;
                    i44 += i47;
                }
                int i48 = (i11 << this.f154589w) - i34;
                int i49 = 0;
                while (i49 < log) {
                    int i50 = i35 * digestSize;
                    System.arraycopy(bArr3, i50, bArr10, 0, digestSize);
                    for (int i51 = i48 & i31; i51 < i31; i51++) {
                        this.messDigestOTS.update(bArr10, 0, bArr10.length);
                        bArr10 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr10, 0);
                    }
                    System.arraycopy(bArr10, 0, bArr6, i50, digestSize);
                    int i52 = this.f154589w;
                    i48 >>>= i52;
                    i35++;
                    i49 += i52;
                }
            } else if (i12 < 57) {
                int i53 = i9 - i12;
                int i54 = (1 << i12) - 1;
                byte[] bArr11 = new byte[digestSize];
                int i55 = 0;
                int i56 = 0;
                int i57 = 0;
                while (i56 <= i53) {
                    int i58 = i56 >>> 3;
                    int i59 = i56 % 8;
                    int i60 = i56 + this.f154589w;
                    int i61 = (i60 + 7) >>> 3;
                    int i62 = 0;
                    long j9 = 0;
                    while (i58 < i61) {
                        j9 ^= (long) ((bArr5[i58] & w0.f144910d) << (i62 << 3));
                        i62++;
                        i58++;
                        i53 = i53;
                        log = log;
                        i11 = i11;
                    }
                    int i63 = i53;
                    int i64 = log;
                    int i65 = i11;
                    long j10 = i54;
                    long j11 = (j9 >>> i59) & j10;
                    int i66 = i60;
                    i57 = (int) (((long) i57) + j11);
                    int i67 = i55 * digestSize;
                    System.arraycopy(bArr3, i67, bArr11, 0, digestSize);
                    while (j11 < j10) {
                        this.messDigestOTS.update(bArr11, 0, bArr11.length);
                        bArr11 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr11, 0);
                        j11++;
                        i66 = i66;
                        i57 = i57;
                    }
                    System.arraycopy(bArr11, 0, bArr6, i67, digestSize);
                    i55++;
                    i56 = i66;
                    i53 = i63;
                    log = i64;
                    i11 = i65;
                }
                int i68 = log;
                int i69 = i11;
                int i70 = i56 >>> 3;
                if (i70 < digestSize) {
                    int i71 = i56 % 8;
                    int i72 = 0;
                    long j12 = 0;
                    while (i70 < digestSize) {
                        j12 ^= (long) ((bArr5[i70] & w0.f144910d) << (i72 << 3));
                        i72++;
                        i70++;
                    }
                    long j13 = i54;
                    long j14 = (j12 >>> i71) & j13;
                    i57 = (int) (((long) i57) + j14);
                    int i73 = i55 * digestSize;
                    System.arraycopy(bArr3, i73, bArr11, 0, digestSize);
                    while (j14 < j13) {
                        this.messDigestOTS.update(bArr11, 0, bArr11.length);
                        bArr11 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr11, 0);
                        j14++;
                    }
                    System.arraycopy(bArr11, 0, bArr6, i73, digestSize);
                    i55++;
                }
                int i74 = (i69 << this.f154589w) - i57;
                int i75 = 0;
                while (i75 < i68) {
                    int i76 = i55 * digestSize;
                    System.arraycopy(bArr3, i76, bArr11, 0, digestSize);
                    for (long j15 = i74 & i54; j15 < i54; j15++) {
                        this.messDigestOTS.update(bArr11, 0, bArr11.length);
                        bArr11 = new byte[this.messDigestOTS.getDigestSize()];
                        this.messDigestOTS.doFinal(bArr11, 0);
                    }
                    System.arraycopy(bArr11, 0, bArr6, i76, digestSize);
                    int i77 = this.f154589w;
                    i74 >>>= i77;
                    i55++;
                    i75 += i77;
                }
            }
        }
        byte[] bArr12 = new byte[digestSize];
        this.messDigestOTS.update(bArr6, 0, i7);
        byte[] bArr13 = new byte[this.messDigestOTS.getDigestSize()];
        this.messDigestOTS.doFinal(bArr13, 0);
        return bArr13;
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

    public int getSignatureLength() {
        int digestSize = this.messDigestOTS.getDigestSize();
        int i7 = this.f154589w;
        int i8 = ((digestSize << 3) + (i7 - 1)) / i7;
        int log = getLog((i8 << i7) + 1);
        return digestSize * (i8 + (((log + r3) - 1) / this.f154589w));
    }
}
