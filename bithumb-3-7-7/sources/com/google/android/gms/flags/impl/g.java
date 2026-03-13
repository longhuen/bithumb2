package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class g implements Callable<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f95406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f95407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ Long f95408c;

    g(SharedPreferences sharedPreferences, String str, Long l7) {
        this.f95406a = sharedPreferences;
        this.f95407b = str;
        this.f95408c = l7;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Long call() throws Exception {
        return Long.valueOf(this.f95406a.getLong(this.f95407b, this.f95408c.longValue()));
    }
}
