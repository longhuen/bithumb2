package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class c implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f95400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f95401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ Boolean f95402c;

    c(SharedPreferences sharedPreferences, String str, Boolean bool) {
        this.f95400a = sharedPreferences;
        this.f95401b = str;
        this.f95402c = bool;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Boolean call() throws Exception {
        return Boolean.valueOf(this.f95400a.getBoolean(this.f95401b, this.f95402c.booleanValue()));
    }
}
