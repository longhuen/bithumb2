package com.google.android.play.core.common;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f100943a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f100944b = new AtomicBoolean(false);

    private final synchronized void b() {
        this.f100943a.put("assetOnlyUpdates", Boolean.FALSE);
    }

    public final synchronized boolean a(String str) {
        try {
            if (!this.f100944b.get()) {
                b();
            }
            Object obj = this.f100943a.get("assetOnlyUpdates");
            if (!(obj instanceof Boolean)) {
                return false;
            }
            return ((Boolean) obj).booleanValue();
        } catch (Throwable th) {
            throw th;
        }
    }
}
