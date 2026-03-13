package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.C6290j;

/* JADX INFO: loaded from: classes4.dex */
abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f94152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C6290j f94153b = new C6290j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f94154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f94155d;

    A(int i7, int i8, Bundle bundle) {
        this.f94152a = i7;
        this.f94154c = i8;
        this.f94155d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + zztVar.toString());
        }
        this.f94153b.b(zztVar);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f94153b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f94154c + " id=" + this.f94152a + " oneWay=" + b() + "}";
    }
}
