package com.tictactec.ta.lib.test;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f127507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double[] f127508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float[] f127509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f127510d;

    public d(String str, int i7) {
        this.f127507a = str;
        this.f127508b = new double[i7];
        this.f127509c = new float[i7];
        this.f127510d = new int[i7];
    }

    public double[] a() {
        return this.f127508b;
    }

    public float[] b() {
        return this.f127509c;
    }

    public int[] c() {
        return this.f127510d;
    }

    public String d() {
        return this.f127507a;
    }

    public void e(int i7, double d7, float f7, int i8) {
        this.f127508b[i7] = d7;
        this.f127509c[i7] = f7;
        this.f127510d[i7] = i8;
    }

    public int f() {
        return this.f127508b.length;
    }

    public d(d dVar) {
        this(dVar.f127507a, dVar.f());
        double[] dArr = dVar.f127508b;
        double[] dArr2 = this.f127508b;
        System.arraycopy(dArr, 0, dArr2, 0, dArr2.length);
        float[] fArr = dVar.f127509c;
        float[] fArr2 = this.f127509c;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        int[] iArr = dVar.f127510d;
        int[] iArr2 = this.f127510d;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }
}
