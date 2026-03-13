package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.InterfaceC6382a;

/* JADX INFO: loaded from: classes4.dex */
final class U extends InterfaceC6382a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f100997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f100998b;

    U(String str, u0 u0Var) {
        this.f100997a = str;
        this.f100998b = u0Var;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC6382a.b
    public final Task<Integer> a(Activity activity, int i7) {
        return this.f100998b.a(activity, i7);
    }

    @Override // com.google.android.play.core.integrity.InterfaceC6382a.b
    public final String b() {
        return this.f100997a;
    }
}
