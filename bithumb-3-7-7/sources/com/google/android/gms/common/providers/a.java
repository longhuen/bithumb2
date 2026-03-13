package com.google.android.gms.common.providers;

import androidx.annotation.NonNull;
import java.util.concurrent.ScheduledExecutorService;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static InterfaceC0860a f95137a;

    /* JADX INFO: renamed from: com.google.android.gms.common.providers.a$a, reason: collision with other inner class name */
    public interface InterfaceC0860a {
        @NonNull
        @InterfaceC7851a
        @Deprecated
        ScheduledExecutorService a();
    }

    private a() {
    }

    @NonNull
    @InterfaceC7851a
    @Deprecated
    public static synchronized InterfaceC0860a a() {
        try {
            if (f95137a == null) {
                f95137a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f95137a;
    }
}
