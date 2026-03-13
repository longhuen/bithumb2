package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f36361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36362b;

    public void a(float f7) {
        float f8 = this.f36361a + f7;
        this.f36361a = f8;
        int i7 = this.f36362b + 1;
        this.f36362b = i7;
        if (i7 == Integer.MAX_VALUE) {
            this.f36361a = f8 / 2.0f;
            this.f36362b = i7 / 2;
        }
    }

    public float b() {
        int i7 = this.f36362b;
        if (i7 == 0) {
            return 0.0f;
        }
        return this.f36361a / i7;
    }
}
