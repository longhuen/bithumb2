package com.google.android.datatransport.runtime;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
@j3.e
abstract class k {
    k() {
    }

    @B5.f
    @j3.f
    @SuppressLint({"ThreadPoolCreation"})
    static Executor a() {
        return new p(Executors.newSingleThreadExecutor());
    }
}
