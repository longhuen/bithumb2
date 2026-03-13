package org.spongycastle.crypto.modes.gcm;

import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class BasicGCMExponentiator implements GCMExponentiator {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int[] f154334x;

    @Override // org.spongycastle.crypto.modes.gcm.GCMExponentiator
    public void exponentiateX(long j7, byte[] bArr) {
        int[] iArrOneAsInts = GCMUtil.oneAsInts();
        if (j7 > 0) {
            int[] iArrClone = Arrays.clone(this.f154334x);
            do {
                if ((1 & j7) != 0) {
                    GCMUtil.multiply(iArrOneAsInts, iArrClone);
                }
                GCMUtil.multiply(iArrClone, iArrClone);
                j7 >>>= 1;
            } while (j7 > 0);
        }
        GCMUtil.asBytes(iArrOneAsInts, bArr);
    }

    @Override // org.spongycastle.crypto.modes.gcm.GCMExponentiator
    public void init(byte[] bArr) {
        this.f154334x = GCMUtil.asInts(bArr);
    }
}
