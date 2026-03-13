package com.google.android.gms.common.providers;

import com.google.android.gms.common.providers.a;
import com.google.android.gms.internal.common.t;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class b implements a.InterfaceC0860a {
    b() {
    }

    @Override // com.google.android.gms.common.providers.a.InterfaceC0860a
    public final ScheduledExecutorService a() {
        t.a();
        return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
    }
}
