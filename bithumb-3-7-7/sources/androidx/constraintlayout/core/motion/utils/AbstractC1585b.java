package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1585b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f12520a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12521b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12522c = 2;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.b$a */
    static class a extends AbstractC1585b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f12523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double[] f12524e;

        a(double d7, double[] dArr) {
            this.f12523d = d7;
            this.f12524e = dArr;
        }

        @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
        public double c(double d7, int i7) {
            return this.f12524e[i7];
        }

        @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
        public void d(double d7, double[] dArr) {
            double[] dArr2 = this.f12524e;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
        public void e(double d7, float[] fArr) {
            int i7 = 0;
            while (true) {
                double[] dArr = this.f12524e;
                if (i7 >= dArr.length) {
                    return;
                }
                fArr[i7] = (float) dArr[i7];
                i7++;
            }
        }

        @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
        public double f(double d7, int i7) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
        public void g(double d7, double[] dArr) {
            for (int i7 = 0; i7 < this.f12524e.length; i7++) {
                dArr[i7] = 0.0d;
            }
        }

        @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
        public double[] h() {
            return new double[]{this.f12523d};
        }
    }

    public static AbstractC1585b a(int i7, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i7 = 2;
        }
        return i7 != 0 ? i7 != 2 ? new j(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new k(dArr, dArr2);
    }

    public static AbstractC1585b b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C1584a(iArr, dArr, dArr2);
    }

    public abstract double c(double d7, int i7);

    public abstract void d(double d7, double[] dArr);

    public abstract void e(double d7, float[] fArr);

    public abstract double f(double d7, int i7);

    public abstract void g(double d7, double[] dArr);

    public abstract double[] h();
}
