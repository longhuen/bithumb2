package com.btckorea.bithumb.native_;

import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class A extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private String f63080a = "";

    @NotNull
    public final String a() {
        return this.f63080a;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f63080a = str;
    }
}
