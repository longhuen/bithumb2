package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f92127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f92128b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f92129a = 1;

        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((u) message.obj).a();
            return true;
        }
    }

    x() {
    }

    synchronized void a(u<?> uVar) {
        try {
            if (this.f92127a) {
                this.f92128b.obtainMessage(1, uVar).sendToTarget();
            } else {
                this.f92127a = true;
                uVar.a();
                this.f92127a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
