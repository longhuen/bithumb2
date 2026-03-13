package com.raonsecure.common.lifecycle;

import androidx.lifecycle.G;

/* JADX INFO: loaded from: classes4.dex */
public class OPLifeCycleManager implements G {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static OPLifeCycleManager f122138t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f122140x = "OPLifeCycleManager";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f122139f = true;

    private static /* synthetic */ OPLifeCycleManager m() {
        synchronized (OPLifeCycleManager.class) {
            try {
                if (f122138t == null) {
                    f122138t = new OPLifeCycleManager();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f122138t;
    }

    private /* synthetic */ void m(boolean z7) {
        this.f122139f = z7;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    private /* synthetic */ boolean m506m() {
        return this.f122139f;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    private /* synthetic */ void m505m() {
        f122138t = null;
    }
}
