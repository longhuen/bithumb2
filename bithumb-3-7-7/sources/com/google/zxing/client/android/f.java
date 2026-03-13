package com.google.zxing.client.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f103539g = "f";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f103540h = 300000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f103541a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f103545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f103546f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f103543c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f103542b = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f103544d = new Handler();

    private final class b extends BroadcastReceiver {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f103548a;

            a(boolean z7) {
                this.f103548a = z7;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f(this.f103548a);
            }
        }

        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                f.this.f103544d.post(new a(intent.getIntExtra("plugged", -1) <= 0));
            }
        }
    }

    public f(Context context, Runnable runnable) {
        this.f103541a = context;
        this.f103545e = runnable;
    }

    private void e() {
        this.f103544d.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z7) {
        this.f103546f = z7;
        if (this.f103543c) {
            c();
        }
    }

    private void g() {
        if (this.f103543c) {
            return;
        }
        this.f103541a.registerReceiver(this.f103542b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f103543c = true;
    }

    private void i() {
        if (this.f103543c) {
            this.f103541a.unregisterReceiver(this.f103542b);
            this.f103543c = false;
        }
    }

    public void c() {
        e();
        if (this.f103546f) {
            this.f103544d.postDelayed(this.f103545e, 300000L);
        }
    }

    public void d() {
        e();
        i();
    }

    public void h() {
        g();
        c();
    }
}
