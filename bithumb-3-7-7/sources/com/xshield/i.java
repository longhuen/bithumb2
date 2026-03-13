package com.xshield;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: da.java */
/* JADX INFO: loaded from: classes6.dex */
class i implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    i() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        synchronized (this) {
            int i7 = da.IIIiIIiIIi + 1;
            da.IIIiIIiIIi = i7;
            if (i7 == 1) {
                try {
                    if (da.iiIiiIiIII == null) {
                        Context context = (Context) da.IIiiiIIiii.get();
                        if (context == null) {
                            return;
                        } else {
                            da.iiIiiIiIII = context.getApplicationContext();
                        }
                    }
                    if (!da.iIiIIIIiii.isEmpty() && !da.IIIIiIIiII.get()) {
                        da.iIiIIIiIII.post(da.IiIIiiiIIi);
                    }
                    if (da.iIiIiIiIII > 28) {
                        da.q(da.iiIiiIiIII, 55, "");
                    }
                    if ((da.iiIIiiIIIi & 16777216) == 16777216) {
                        da.IiIIIIiIIi();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        synchronized (this) {
            int i7 = da.IIIiIIiIIi - 1;
            da.IIIiIIiIIi = i7;
            if (i7 == 0 && (da.iiIIiiIIIi & 16777216) == 16777216) {
                da.IiiIIIIIII();
            }
        }
    }
}
