package org.spongycastle.crypto.modes.gcm;

import java.lang.reflect.Array;
import org.spongycastle.util.Arrays;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class Tables8kGCMMultiplier implements GCMMultiplier {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private byte[] f154339H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int[][][] f154340M;

    @Override // org.spongycastle.crypto.modes.gcm.GCMMultiplier
    public void init(byte[] bArr) {
        int i7 = 0;
        if (this.f154340M == null) {
            this.f154340M = (int[][][]) Array.newInstance((Class<?>) Integer.TYPE, 32, 16, 4);
        } else if (Arrays.areEqual(this.f154339H, bArr)) {
            return;
        }
        this.f154339H = Arrays.clone(bArr);
        GCMUtil.asInts(bArr, this.f154340M[1][8]);
        for (int i8 = 4; i8 >= 1; i8 >>= 1) {
            int[][] iArr = this.f154340M[1];
            GCMUtil.multiplyP(iArr[i8 + i8], iArr[i8]);
        }
        int[][][] iArr2 = this.f154340M;
        GCMUtil.multiplyP(iArr2[1][1], iArr2[0][8]);
        for (int i9 = 4; i9 >= 1; i9 >>= 1) {
            int[][] iArr3 = this.f154340M[0];
            GCMUtil.multiplyP(iArr3[i9 + i9], iArr3[i9]);
        }
        while (true) {
            for (int i10 = 2; i10 < 16; i10 += i10) {
                for (int i11 = 1; i11 < i10; i11++) {
                    int[][] iArr4 = this.f154340M[i7];
                    GCMUtil.xor(iArr4[i10], iArr4[i11], iArr4[i10 + i11]);
                }
            }
            int i12 = i7 + 1;
            if (i12 == 32) {
                return;
            }
            if (i12 > 1) {
                for (int i13 = 8; i13 > 0; i13 >>= 1) {
                    int[][][] iArr5 = this.f154340M;
                    GCMUtil.multiplyP8(iArr5[i7 - 1][i13], iArr5[i12][i13]);
                }
            }
            i7 = i12;
        }
    }

    @Override // org.spongycastle.crypto.modes.gcm.GCMMultiplier
    public void multiplyH(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i7 = 15; i7 >= 0; i7--) {
            int[][][] iArr2 = this.f154340M;
            int i8 = i7 + i7;
            int[][] iArr3 = iArr2[i8];
            byte b7 = bArr[i7];
            int[] iArr4 = iArr3[b7 & 15];
            int i9 = iArr[0] ^ iArr4[0];
            iArr[0] = i9;
            int i10 = iArr[1] ^ iArr4[1];
            iArr[1] = i10;
            int i11 = iArr[2] ^ iArr4[2];
            iArr[2] = i11;
            int i12 = iArr[3] ^ iArr4[3];
            iArr[3] = i12;
            int[] iArr5 = iArr2[i8 + 1][(b7 & 240) >>> 4];
            iArr[0] = iArr5[0] ^ i9;
            iArr[1] = iArr5[1] ^ i10;
            iArr[2] = iArr5[2] ^ i11;
            iArr[3] = iArr5[3] ^ i12;
        }
        Pack.intToBigEndian(iArr, bArr, 0);
    }
}
