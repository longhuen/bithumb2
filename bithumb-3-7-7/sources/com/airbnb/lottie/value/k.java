package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f36405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f36406b;

    public k(float f7, float f8) {
        this.f36405a = f7;
        this.f36406b = f8;
    }

    public boolean a(float f7, float f8) {
        return this.f36405a == f7 && this.f36406b == f8;
    }

    public float b() {
        return this.f36405a;
    }

    public float c() {
        return this.f36406b;
    }

    public void d(float f7, float f8) {
        this.f36405a = f7;
        this.f36406b = f8;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public k() {
        this(1.0f, 1.0f);
    }
}
