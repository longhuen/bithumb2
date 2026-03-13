package com.google.android.play.core.assetpacks;

import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes4.dex */
abstract class H1 {
    H1() {
    }

    abstract int a();

    abstract long b();

    @androidx.annotation.P
    abstract String c();

    abstract boolean d();

    abstract boolean e();

    @androidx.annotation.P
    abstract byte[] f();

    final boolean g() {
        if (c() == null) {
            return false;
        }
        return c().endsWith(RemoteSettings.FORWARD_SLASH_STRING);
    }

    final boolean h() {
        return a() == 0;
    }
}
