package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class e implements Callable<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ SharedPreferences f95403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f95404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ Integer f95405c;

    e(SharedPreferences sharedPreferences, String str, Integer num) {
        this.f95403a = sharedPreferences;
        this.f95404b = str;
        this.f95405c = num;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Integer call() throws Exception {
        return Integer.valueOf(this.f95403a.getInt(this.f95404b, this.f95405c.intValue()));
    }
}
