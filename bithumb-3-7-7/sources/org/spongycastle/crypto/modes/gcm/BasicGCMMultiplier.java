package org.spongycastle.crypto.modes.gcm;

/* JADX INFO: loaded from: classes6.dex */
public class BasicGCMMultiplier implements GCMMultiplier {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f154335H;

    @Override // org.spongycastle.crypto.modes.gcm.GCMMultiplier
    public void init(byte[] bArr) {
        this.f154335H = GCMUtil.asInts(bArr);
    }

    @Override // org.spongycastle.crypto.modes.gcm.GCMMultiplier
    public void multiplyH(byte[] bArr) {
        int[] iArrAsInts = GCMUtil.asInts(bArr);
        GCMUtil.multiply(iArrAsInts, this.f154335H);
        GCMUtil.asBytes(iArrAsInts, bArr);
    }
}
