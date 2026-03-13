package com.posicube.idcr.data;

/* JADX INFO: loaded from: classes4.dex */
public class Point {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f118341x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f118342y;

    public Point() {
        this.f118341x = 0.0f;
        this.f118342y = 0.0f;
    }

    public void set(float f7, float f8) {
        this.f118341x = f7;
        this.f118342y = f8;
    }

    public String toString() {
        return String.format("(%f, %f)", Float.valueOf(this.f118341x), Float.valueOf(this.f118342y));
    }

    public Point(float f7, float f8) {
        this.f118341x = f7;
        this.f118342y = f8;
    }
}
