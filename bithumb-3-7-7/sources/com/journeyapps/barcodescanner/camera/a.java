package com.journeyapps.barcodescanner.camera;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.xshield.dc;
import java.util.ArrayList;
import java.util.Collection;
import kotlinx.coroutines.X;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f106236i = "a";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f106237j = 2000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Collection<String> f106238k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f106239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f106240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f106241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Camera f106242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f106243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f106244f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler.Callback f106245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Camera.AutoFocusCallback f106246h;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.camera.a$a, reason: collision with other inner class name */
    class C0941a implements Handler.Callback {
        C0941a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != a.this.f106244f) {
                return false;
            }
            a.this.h();
            return true;
        }
    }

    class b implements Camera.AutoFocusCallback {

        /* JADX INFO: renamed from: com.journeyapps.barcodescanner.camera.a$b$a, reason: collision with other inner class name */
        class RunnableC0942a implements Runnable {
            RunnableC0942a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f106240b = false;
                a.this.f();
            }
        }

        b() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z7, Camera camera) {
            a.this.f106243e.post(new RunnableC0942a());
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        f106238k = arrayList;
        arrayList.add(X.f144999c);
        arrayList.add("macro");
    }

    public a(Camera camera, d dVar) {
        C0941a c0941a = new C0941a();
        this.f106245g = c0941a;
        this.f106246h = new b();
        this.f106243e = new Handler(c0941a);
        this.f106242d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z7 = dVar.c() && f106238k.contains(focusMode);
        this.f106241c = z7;
        Log.i(f106236i, dc.m997(-719804075) + focusMode + "'; use auto focus? " + z7);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        if (!this.f106239a && !this.f106243e.hasMessages(this.f106244f)) {
            Handler handler = this.f106243e;
            handler.sendMessageDelayed(handler.obtainMessage(this.f106244f), 2000L);
        }
    }

    private void g() {
        this.f106243e.removeMessages(this.f106244f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (!this.f106241c || this.f106239a || this.f106240b) {
            return;
        }
        try {
            this.f106242d.autoFocus(this.f106246h);
            this.f106240b = true;
        } catch (RuntimeException e7) {
            Log.w(f106236i, dc.m986(1246855272), e7);
            f();
        }
    }

    public void i() {
        this.f106239a = false;
        h();
    }

    public void j() {
        this.f106239a = true;
        this.f106240b = false;
        g();
        if (this.f106241c) {
            try {
                this.f106242d.cancelAutoFocus();
            } catch (RuntimeException e7) {
                Log.w(f106236i, dc.m991(-621484178), e7);
            }
        }
    }
}
