package org.spongycastle.math.raw;

import androidx.core.view.T;

/* JADX INFO: loaded from: classes6.dex */
public class Interleave {
    private static final long M32 = 1431655765;
    private static final long M64 = 6148914691236517205L;

    public static int expand16to32(int i7) {
        int i8 = i7 & 65535;
        int i9 = (i8 | (i8 << 8)) & 16711935;
        int i10 = (i9 | (i9 << 4)) & 252645135;
        int i11 = (i10 | (i10 << 2)) & 858993459;
        return (i11 | (i11 << 1)) & 1431655765;
    }

    public static long expand32to64(int i7) {
        int i8 = ((i7 >>> 8) ^ i7) & T.f19215f;
        int i9 = i7 ^ (i8 ^ (i8 << 8));
        int i10 = ((i9 >>> 4) ^ i9) & 15728880;
        int i11 = i9 ^ (i10 ^ (i10 << 4));
        int i12 = ((i11 >>> 2) ^ i11) & 202116108;
        int i13 = i11 ^ (i12 ^ (i12 << 2));
        int i14 = ((i13 >>> 1) ^ i13) & 572662306;
        int i15 = i13 ^ (i14 ^ (i14 << 1));
        return ((((long) (i15 >>> 1)) & M32) << 32) | (M32 & ((long) i15));
    }

    public static void expand64To128(long j7, long[] jArr, int i7) {
        long j8 = ((j7 >>> 16) ^ j7) & 4294901760L;
        long j9 = j7 ^ (j8 ^ (j8 << 16));
        long j10 = ((j9 >>> 8) ^ j9) & 280375465148160L;
        long j11 = j9 ^ (j10 ^ (j10 << 8));
        long j12 = ((j11 >>> 4) ^ j11) & 67555025218437360L;
        long j13 = j11 ^ (j12 ^ (j12 << 4));
        long j14 = ((j13 >>> 2) ^ j13) & 868082074056920076L;
        long j15 = j13 ^ (j14 ^ (j14 << 2));
        long j16 = ((j15 >>> 1) ^ j15) & 2459565876494606882L;
        long j17 = j15 ^ (j16 ^ (j16 << 1));
        jArr[i7] = j17 & M64;
        jArr[i7 + 1] = (j17 >>> 1) & M64;
    }

    public static int expand8to16(int i7) {
        int i8 = i7 & 255;
        int i9 = (i8 | (i8 << 4)) & 3855;
        int i10 = (i9 | (i9 << 2)) & 13107;
        return (i10 | (i10 << 1)) & 21845;
    }

    public static long unshuffle(long j7) {
        long j8 = ((j7 >>> 1) ^ j7) & 2459565876494606882L;
        long j9 = j7 ^ (j8 ^ (j8 << 1));
        long j10 = ((j9 >>> 2) ^ j9) & 868082074056920076L;
        long j11 = j9 ^ (j10 ^ (j10 << 2));
        long j12 = ((j11 >>> 4) ^ j11) & 67555025218437360L;
        long j13 = j11 ^ (j12 ^ (j12 << 4));
        long j14 = ((j13 >>> 8) ^ j13) & 280375465148160L;
        long j15 = j13 ^ (j14 ^ (j14 << 8));
        long j16 = ((j15 >>> 16) ^ j15) & 4294901760L;
        return j15 ^ (j16 ^ (j16 << 16));
    }
}
