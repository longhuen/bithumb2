package org.spongycastle.crypto.modes.gcm;

import java.lang.reflect.Array;
import kotlin.w0;
import org.spongycastle.util.Arrays;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class Tables64kGCMMultiplier implements GCMMultiplier {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private byte[] f154337H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int[][][] f154338M;

    @Override // org.spongycastle.crypto.modes.gcm.GCMMultiplier
    public void init(byte[] bArr) {
        int i7 = 0;
        if (this.f154338M == null) {
            this.f154338M = (int[][][]) Array.newInstance((Class<?>) Integer.TYPE, 16, 256, 4);
        } else if (Arrays.areEqual(this.f154337H, bArr)) {
            return;
        }
        this.f154337H = Arrays.clone(bArr);
        GCMUtil.asInts(bArr, this.f154338M[0][128]);
        for (int i8 = 64; i8 >= 1; i8 >>= 1) {
            int[][] iArr = this.f154338M[0];
            GCMUtil.multiplyP(iArr[i8 + i8], iArr[i8]);
        }
        while (true) {
            for (int i9 = 2; i9 < 256; i9 += i9) {
                for (int i10 = 1; i10 < i9; i10++) {
                    int[][] iArr2 = this.f154338M[i7];
                    GCMUtil.xor(iArr2[i9], iArr2[i10], iArr2[i9 + i10]);
                }
            }
            int i11 = i7 + 1;
            if (i11 == 16) {
                return;
            }
            for (int i12 = 128; i12 > 0; i12 >>= 1) {
                int[][][] iArr3 = this.f154338M;
                GCMUtil.multiplyP8(iArr3[i7][i12], iArr3[i11][i12]);
            }
            i7 = i11;
        }
    }

    @Override // org.spongycastle.crypto.modes.gcm.GCMMultiplier
    public void multiplyH(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i7 = 15; i7 >= 0; i7--) {
            int[] iArr2 = this.f154338M[i7][bArr[i7] & w0.f144910d];
            iArr[0] = iArr[0] ^ iArr2[0];
            iArr[1] = iArr[1] ^ iArr2[1];
            iArr[2] = iArr[2] ^ iArr2[2];
            iArr[3] = iArr2[3] ^ iArr[3];
        }
        Pack.intToBigEndian(iArr, bArr, 0);
    }
}
