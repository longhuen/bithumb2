package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import com.raonsecure.oms.auth.o.oms_db;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC5912c0 extends AbstractBinderC5966i0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicReference f96023l = new AtomicReference();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f96024m;

    public static final Object I3(Bundle bundle, Class cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get(oms_db.f122482u)) == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e7) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", cls.getCanonicalName(), obj.getClass().getCanonicalName()), e7);
            throw e7;
        }
    }

    public final Long Q(long j7) {
        return (Long) I3(y(j7), Long.class);
    }

    public final String T2(long j7) {
        return (String) I3(y(j7), String.class);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC5975j0
    public final void u(Bundle bundle) {
        synchronized (this.f96023l) {
            try {
                try {
                    this.f96023l.set(bundle);
                    this.f96024m = true;
                } finally {
                    this.f96023l.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Bundle y(long j7) {
        Bundle bundle;
        synchronized (this.f96023l) {
            if (!this.f96024m) {
                try {
                    this.f96023l.wait(j7);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f96023l.get();
        }
        return bundle;
    }
}
