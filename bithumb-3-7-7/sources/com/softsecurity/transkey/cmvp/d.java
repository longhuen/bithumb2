package com.softsecurity.transkey.cmvp;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import com.softsecurity.transkey.pattern.zhanghai.g;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f126489b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Handler f126492e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Thread f126488a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ProgressDialog f126491d = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f126494g = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Runnable f126490c = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Runnable f126493f = new c();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.e();
            d dVar = d.this;
            dVar.f126492e.post(dVar.f126493f);
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            d.this.d(message);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f();
            d dVar = d.this;
            if (dVar.f126494g) {
                dVar.f126491d.dismiss();
            }
        }
    }

    public d(Context context) {
        this.f126489b = null;
        this.f126492e = null;
        this.f126489b = context;
        this.f126492e = new b();
    }

    public void a() {
        Thread thread = this.f126488a;
        if (thread != null) {
            thread.interrupt();
            this.f126488a = null;
        }
        ProgressDialog progressDialog = this.f126491d;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f126491d = null;
        }
        this.f126494g = false;
    }

    public void b(String str, String str2) {
        a();
        this.f126494g = true;
        this.f126491d = ProgressDialog.show(this.f126489b, str, str2, true, true, this);
        Thread thread = new Thread(this.f126490c);
        this.f126488a = thread;
        thread.start();
    }

    public void c(boolean z7) {
        a();
        this.f126494g = z7;
        if (z7) {
            this.f126491d = ProgressDialog.show(this.f126489b, "", g.a("t\u0004Y\u000fQ\u0005_E\u0016"));
        }
        Thread thread = new Thread(this.f126490c);
        this.f126488a = thread;
        thread.start();
    }

    public abstract void d(Message message);

    public abstract void e();

    public abstract void f();

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a();
    }
}
