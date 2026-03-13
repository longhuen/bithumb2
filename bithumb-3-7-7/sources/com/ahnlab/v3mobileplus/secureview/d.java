package com.ahnlab.v3mobileplus.secureview;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.database.DatabaseError;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends Application {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f33738i = "d";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile d f33739j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f33740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Class> f33741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33742c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33743d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33744e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<Activity, g> f33745f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f33746g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f33747h = new a();

    class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: com.ahnlab.v3mobileplus.secureview.d$a$a, reason: collision with other inner class name */
        class C0281a extends g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Activity f33749f;

            C0281a(Activity activity) {
                this.f33749f = activity;
            }

            @Override // com.ahnlab.v3mobileplus.secureview.g
            void f(boolean z7) {
                d.this.f33740a.p(this.f33749f, z7, d.this.f33744e);
            }
        }

        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            g gVar = (g) d.this.f33745f.get(activity);
            if (gVar == null) {
                return;
            }
            gVar.d(activity);
            d.this.f33745f.remove(activity);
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

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (d.this.f33740a == null) {
                d.this.f33740a = new c();
            }
            if (d.this.j(activity)) {
                if (d.this.k()) {
                    d.this.m(activity, true);
                    return;
                }
                d.this.f33740a.d(activity, d.this.f33742c, d.this.f33743d, d.this.f33744e);
                if (d.this.f33743d && !d.this.f33745f.containsKey(activity)) {
                    if (activity.getWindow().getCurrentFocus() != null) {
                        d.this.f33740a.p(activity, true, d.this.f33744e);
                    }
                    C0281a c0281a = new C0281a(activity);
                    c0281a.e(activity);
                    d.this.f33745f.put(activity, c0281a);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (d.this.f33740a != null && d.this.f33740a.n(activity.getClass())) {
                d.this.f33740a.f(activity);
            }
        }
    }

    private boolean i(Class cls) {
        Iterator<Class> it = this.f33741b.iterator();
        while (it.hasNext()) {
            if (cls.equals(it.next())) {
                return false;
            }
            if (cls.getSuperclass() != null && !i(cls.getSuperclass())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(Activity activity) {
        if (activity.getWindow() == null) {
            return false;
        }
        List<Class> list = this.f33741b;
        if (list == null || list.size() <= 0) {
            return true;
        }
        return i(activity.getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        return !e.e();
    }

    private void l() {
        Map<Activity, g> map = this.f33745f;
        if (map == null) {
            return;
        }
        for (Map.Entry<Activity, g> entry : map.entrySet()) {
            Activity key = entry.getKey();
            if (key != null && key.getWindow() != null && key.getWindow().getDecorView().isShown()) {
                entry.getValue().d(key);
            }
        }
        this.f33745f.clear();
    }

    public static d n() {
        if (f33739j == null) {
            synchronized (d.class) {
                try {
                    if (f33739j == null) {
                        f33739j = new d();
                    }
                } finally {
                }
            }
        }
        return f33739j;
    }

    private boolean p(Context context) {
        return false;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public int getDeviceId() {
        c cVar = this.f33740a;
        return cVar == null ? DatabaseError.UNKNOWN_ERROR : cVar.i();
    }

    void m(Context context, boolean z7) {
        Application application = (Application) context.getApplicationContext();
        c cVar = this.f33740a;
        if (cVar == null) {
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this.f33747h);
            }
        } else {
            cVar.e(context);
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this.f33747h);
            }
            l();
        }
    }

    public void o() {
        c cVar = this.f33740a;
        if (cVar != null) {
            cVar.j();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        s(getApplicationContext(), this.f33742c, this.f33743d, this.f33744e);
    }

    @Override // android.app.Application
    public void onTerminate() {
        m(getApplicationContext(), true);
        super.onTerminate();
    }

    void q(int i7) {
        if (this.f33740a == null) {
            this.f33740a = new c();
        }
        this.f33740a.q(i7);
    }

    void r(Class... clsArr) {
        this.f33741b = Arrays.asList(clsArr);
    }

    synchronized void s(Context context, boolean z7, boolean z8, boolean z9) {
        this.f33742c = z7;
        this.f33743d = z8;
        this.f33744e = z9;
        if (p(context)) {
            return;
        }
        Application application = (Application) context.getApplicationContext();
        if (this.f33740a == null) {
            this.f33740a = new c();
        }
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.f33747h);
                application.registerActivityLifecycleCallbacks(this.f33747h);
            } catch (RuntimeException unused) {
            }
        }
    }
}
