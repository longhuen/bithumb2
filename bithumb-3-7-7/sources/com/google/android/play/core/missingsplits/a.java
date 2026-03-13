package com.google.android.play.core.missingsplits;

import android.app.Application;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class a extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f101159a = false;

    @Deprecated
    public void a() {
    }

    @Override // android.app.Application
    public final void onCreate() {
        if (this.f101159a) {
            throw new IllegalStateException("The onCreate method must be invoked at most once.");
        }
        this.f101159a = true;
        if (c.a(this).a()) {
            return;
        }
        super.onCreate();
        a();
    }
}
