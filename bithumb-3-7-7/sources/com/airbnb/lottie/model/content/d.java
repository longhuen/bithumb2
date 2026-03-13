package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f35902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f35903b;

    public d(float[] fArr, int[] iArr) {
        this.f35902a = fArr;
        this.f35903b = iArr;
    }

    public int[] a() {
        return this.f35903b;
    }

    public float[] b() {
        return this.f35902a;
    }

    public int c() {
        return this.f35903b.length;
    }

    public void d(d dVar, d dVar2, float f7) {
        if (dVar.f35903b.length == dVar2.f35903b.length) {
            for (int i7 = 0; i7 < dVar.f35903b.length; i7++) {
                this.f35902a[i7] = com.airbnb.lottie.utils.i.k(dVar.f35902a[i7], dVar2.f35902a[i7], f7);
                this.f35903b[i7] = com.airbnb.lottie.utils.d.c(f7, dVar.f35903b[i7], dVar2.f35903b[i7]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + dVar.f35903b.length + " vs " + dVar2.f35903b.length + ")");
    }
}
