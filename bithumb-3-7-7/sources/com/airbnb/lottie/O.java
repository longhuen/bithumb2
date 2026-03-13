package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f33876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.P
    private Bitmap f33877f;

    @androidx.annotation.b0({b0.a.LIBRARY})
    public O(int i7, int i8, String str, String str2, String str3) {
        this.f33872a = i7;
        this.f33873b = i8;
        this.f33874c = str;
        this.f33875d = str2;
        this.f33876e = str3;
    }

    @androidx.annotation.P
    public Bitmap a() {
        return this.f33877f;
    }

    public String b() {
        return this.f33876e;
    }

    public String c() {
        return this.f33875d;
    }

    public int d() {
        return this.f33873b;
    }

    public String e() {
        return this.f33874c;
    }

    public int f() {
        return this.f33872a;
    }

    public boolean g() {
        return this.f33877f != null || (this.f33875d.startsWith("data:") && this.f33875d.indexOf("base64,") > 0);
    }

    public void h(@androidx.annotation.P Bitmap bitmap) {
        this.f33877f = bitmap;
    }
}
