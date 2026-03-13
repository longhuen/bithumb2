package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class g implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f97531a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f97532b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f97533c = new Matrix();

    @Override // android.animation.TypeEvaluator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix evaluate(float f7, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        matrix.getValues(this.f97531a);
        matrix2.getValues(this.f97532b);
        for (int i7 = 0; i7 < 9; i7++) {
            float[] fArr = this.f97532b;
            float f8 = fArr[i7];
            float f9 = this.f97531a[i7];
            fArr[i7] = f9 + ((f8 - f9) * f7);
        }
        this.f97533c.setValues(this.f97532b);
        return this.f97533c;
    }
}
