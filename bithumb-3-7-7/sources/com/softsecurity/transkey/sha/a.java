package com.softsecurity.transkey.sha;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f127086c = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f127088b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Intent f127087a = null;

    private /* synthetic */ a() {
    }

    public static a c() {
        return f127086c;
    }

    public int a() {
        return this.f127088b;
    }

    public Intent b() {
        return this.f127087a;
    }

    public void d() {
        this.f127088b = 0;
        this.f127087a = null;
    }

    public void e(int i7) {
        this.f127088b = i7;
    }

    public void f(Intent intent) {
        this.f127087a = intent;
    }
}
