package androidx.transition;

import android.animation.TypeEvaluator;

/* JADX INFO: renamed from: androidx.transition.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C2071o implements TypeEvaluator<float[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f29397a;

    C2071o(float[] fArr) {
        this.f29397a = fArr;
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public float[] evaluate(float f7, float[] fArr, float[] fArr2) {
        float[] fArr3 = this.f29397a;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i7 = 0; i7 < fArr3.length; i7++) {
            float f8 = fArr[i7];
            fArr3[i7] = f8 + ((fArr2[i7] - f8) * f7);
        }
        return fArr3;
    }
}
