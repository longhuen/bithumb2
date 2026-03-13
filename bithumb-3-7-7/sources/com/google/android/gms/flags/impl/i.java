package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class i implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f95409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f95410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ String f95411c;

    i(SharedPreferences sharedPreferences, String str, String str2) {
        this.f95409a = sharedPreferences;
        this.f95410b = str;
        this.f95411c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.f95409a.getString(this.f95410b, this.f95411c);
    }
}
