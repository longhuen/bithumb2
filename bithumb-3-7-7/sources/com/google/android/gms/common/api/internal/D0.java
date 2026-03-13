package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class D0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.P
    Context f94448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0 f94449b;

    public D0(C0 c02) {
        this.f94449b = c02;
    }

    public final void a(Context context) {
        this.f94448a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f94448a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f94448a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f94449b.a();
            b();
        }
    }
}
