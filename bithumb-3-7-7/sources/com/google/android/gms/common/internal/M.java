package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class M extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f94920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f94921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f94922c;

    M(Intent intent, Activity activity, int i7) {
        this.f94920a = intent;
        this.f94921b = activity;
        this.f94922c = i7;
    }

    @Override // com.google.android.gms.common.internal.P
    public final void a() {
        Intent intent = this.f94920a;
        if (intent != null) {
            this.f94921b.startActivityForResult(intent, this.f94922c);
        }
    }
}
