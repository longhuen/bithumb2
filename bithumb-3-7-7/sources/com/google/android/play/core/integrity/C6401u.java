package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.C6290j;
import com.google.android.play.integrity.internal.C6479f;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6401u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.n f101070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.n f101071b;

    C6401u(com.google.android.play.integrity.internal.n nVar, com.google.android.play.integrity.internal.n nVar2) {
        this.f101070a = nVar;
        this.f101071b = nVar2;
    }

    final BinderC6400t a(Activity activity, C6290j c6290j, C6479f c6479f) {
        Object objA = this.f101070a.a();
        objA.getClass();
        g0 g0Var = (g0) this.f101071b.a();
        g0Var.getClass();
        activity.getClass();
        c6479f.getClass();
        return new BinderC6400t((Context) objA, g0Var, activity, c6290j, c6479f);
    }
}
