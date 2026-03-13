package com.yayandroid.theactivitymanager;

import android.app.Activity;
import android.util.Log;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f127537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f127538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f127539c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f127540d;

    public b(Activity activity, boolean z7) {
        this.f127538b = false;
        this.f127537a = activity;
        this.f127540d = activity.getClass().getSimpleName();
        this.f127538b = z7;
        e(" created.");
    }

    private void e(String str) {
        if (g.i()) {
            Log.i(dc.m996(-61714030), this.f127540d + str);
        }
    }

    public void a() {
        Activity activity = this.f127537a;
        if (activity instanceof f) {
            ((f) activity).m1();
        }
        this.f127537a.finish();
        e(dc.m990(1111787265));
    }

    public Activity b() {
        return this.f127537a;
    }

    public boolean c() {
        return this.f127538b;
    }

    public boolean d() {
        return this.f127539c;
    }

    public void f() {
        this.f127539c = false;
        e(dc.m985(-85765764));
    }

    public void g() {
        e(dc.m990(1111787265));
    }

    public void h() {
        this.f127539c = true;
        e(dc.m990(1111787449));
    }

    public void i(boolean z7) {
        this.f127538b = z7;
        e(z7 ? " is landing now!" : " is not landing anymore!");
    }
}
