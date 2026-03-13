package com.tictactec.ta.lib.meta;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f127475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f127476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f127477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double[] f127478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double[] f127479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double[] f127480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f127481g;

    public d(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, double[] dArr5, double[] dArr6) throws IllegalArgumentException, NullPointerException {
        dArr.getClass();
        dArr2.getClass();
        dArr3.getClass();
        dArr4.getClass();
        dArr5.getClass();
        dArr6.getClass();
        int length = dArr.length;
        this.f127481g = length;
        if (dArr2.length != length) {
            throw new IllegalArgumentException();
        }
        if (dArr3.length != length) {
            throw new IllegalArgumentException();
        }
        if (dArr4.length != length) {
            throw new IllegalArgumentException();
        }
        if (dArr5.length != length) {
            throw new IllegalArgumentException();
        }
        if (dArr6.length != length) {
            throw new IllegalArgumentException();
        }
        this.f127475a = dArr;
        this.f127476b = dArr2;
        this.f127477c = dArr3;
        this.f127478d = dArr4;
        this.f127479e = dArr5;
        this.f127480f = dArr6;
    }

    public double[] a() {
        return this.f127478d;
    }

    public double[] b() {
        return this.f127476b;
    }

    public double[] c() {
        return this.f127480f;
    }

    public double[] d() {
        return this.f127477c;
    }

    public double[] e() {
        return this.f127475a;
    }

    public int f() {
        return this.f127481g;
    }

    public double[] g() {
        return this.f127479e;
    }

    public Object[] h() {
        return new Object[]{this.f127475a, this.f127476b, this.f127477c, this.f127478d, this.f127479e, this.f127480f};
    }
}
