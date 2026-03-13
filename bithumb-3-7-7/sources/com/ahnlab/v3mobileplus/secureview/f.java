package com.ahnlab.v3mobileplus.secureview;

import android.content.Context;
import com.google.firebase.database.DatabaseError;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f33755a = "SecureViewManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile f f33756b;

    private boolean a(Class cls) {
        if (cls.equals(d.class)) {
            return true;
        }
        if (cls.getSuperclass() != null) {
            return a(cls.getSuperclass());
        }
        return false;
    }

    public static f d() {
        if (f33756b == null) {
            synchronized (f.class) {
                try {
                    if (f33756b == null) {
                        f33756b = new f();
                    }
                } finally {
                }
            }
        }
        return f33756b;
    }

    private boolean e(Context context) {
        return a(context.getClass());
    }

    public void b(Context context, Class... clsArr) {
        Context applicationContext = context.getApplicationContext();
        if (e(applicationContext)) {
            ((d) applicationContext).r(clsArr);
            return;
        }
        d dVarN = d.n();
        if (dVarN != null) {
            dVarN.r(clsArr);
        }
    }

    public int c(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (e(applicationContext)) {
            return ((d) applicationContext).getDeviceId();
        }
        d dVarN = d.n();
        return dVarN != null ? dVarN.getDeviceId() : DatabaseError.UNKNOWN_ERROR;
    }

    public void f(Context context) {
        if (e(context.getApplicationContext())) {
            throw new IllegalStateException("Cannot remove when SecureViewApplication is registered in AndroidManifest.xml");
        }
        d dVarN = d.n();
        if (dVarN != null) {
            dVarN.m(context, true);
        }
    }

    public void g(Context context) {
        if (e(context.getApplicationContext())) {
            throw new IllegalStateException("Cannot set when SecureViewApplication is registered in AndroidManifest.xml");
        }
        d dVarN = d.n();
        if (dVarN != null) {
            dVarN.s(context, true, true, true);
        }
    }

    protected void h(Context context, int i7) {
        Context applicationContext = context.getApplicationContext();
        if (e(applicationContext)) {
            ((d) applicationContext).q(i7);
            return;
        }
        d dVarN = d.n();
        if (dVarN != null) {
            dVarN.q(i7);
        }
    }

    public void i(Context context, boolean z7, boolean z8, boolean z9) {
        if (e(context.getApplicationContext())) {
            throw new IllegalStateException("Cannot set when SecureViewApplication is registered in AndroidManifest.xml");
        }
        d dVarN = d.n();
        if (dVarN != null) {
            dVarN.s(context, z7, z8, z9);
        }
    }
}
