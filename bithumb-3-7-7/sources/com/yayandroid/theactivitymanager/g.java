package com.yayandroid.theactivitymanager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f128814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static g f128815f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f128816a = 11;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f128817b = 14;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<b> f128818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f128819d;

    class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            g.e().k(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            g.e().m(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            g.e().n(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            g.e().o(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public static synchronized g e() {
        try {
            if (f128815f == null) {
                g gVar = new g();
                f128815f = gVar;
                gVar.f128818c = new ArrayList<>();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f128815f;
    }

    public static boolean i() {
        return f128814e;
    }

    @TargetApi(14)
    public void a(Application application) {
        application.registerActivityLifecycleCallbacks(new a());
    }

    public void b() {
        synchronized (this.f128818c) {
            try {
                for (int size = this.f128818c.size() - 1; size >= 0; size--) {
                    this.f128818c.get(size).a();
                    this.f128818c.remove(size);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(Class<?> cls) {
        synchronized (this.f128818c) {
            try {
                for (int size = this.f128818c.size() - 1; size >= 0; size--) {
                    if (cls.isInstance(this.f128818c.get(size).b())) {
                        this.f128818c.get(size).a();
                        this.f128818c.remove(size);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Activity d() {
        if (this.f128818c.size() <= 0) {
            return null;
        }
        synchronized (this.f128818c) {
            for (int i7 = 0; i7 < this.f128818c.size(); i7++) {
                try {
                    if (this.f128818c.get(i7).d()) {
                        return this.f128818c.get(i7).b();
                    }
                } finally {
                }
            }
            return null;
        }
    }

    public b f() {
        synchronized (this.f128818c) {
            for (int i7 = 0; i7 < this.f128818c.size(); i7++) {
                try {
                    if (this.f128818c.get(i7).c()) {
                        return this.f128818c.get(i7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    public boolean g() {
        synchronized (this.f128818c) {
            for (int i7 = 0; i7 < this.f128818c.size(); i7++) {
                try {
                    if (this.f128818c.get(i7).c()) {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public boolean h() {
        synchronized (this.f128818c) {
            for (int i7 = 0; i7 < this.f128818c.size(); i7++) {
                try {
                    if (this.f128818c.get(i7).d()) {
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public void j(boolean z7) {
        Activity activityD;
        if (this.f128819d == null || (activityD = d()) == null) {
            return;
        }
        Intent intent = new Intent(activityD, this.f128819d.c());
        if (this.f128819d.b() != null) {
            for (int i7 = 0; i7 < this.f128819d.b().size(); i7++) {
                com.yayandroid.theactivitymanager.a aVar = this.f128819d.b().get(i7);
                intent.putExtra(aVar.a(), aVar.b());
            }
        }
        d().startActivity(intent);
        if (z7) {
            activityD.finish();
        }
    }

    public void k(Activity activity) {
        l(activity, false);
    }

    public void l(Activity activity, boolean z7) {
        synchronized (this.f128818c) {
            this.f128818c.add(new b(activity, z7));
        }
    }

    public void m(Activity activity) {
        synchronized (this.f128818c) {
            try {
                int size = this.f128818c.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (this.f128818c.get(size).b().equals(activity)) {
                        this.f128818c.remove(size).g();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(Activity activity) {
        synchronized (this.f128818c) {
            try {
                int size = this.f128818c.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (this.f128818c.get(size).b().equals(activity)) {
                        this.f128818c.get(size).f();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(Activity activity) {
        synchronized (this.f128818c) {
            try {
                int size = this.f128818c.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (this.f128818c.get(size).b().equals(activity)) {
                        this.f128818c.get(size).h();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void p(Activity activity) {
        synchronized (this.f128818c) {
            int i7 = 0;
            int i8 = 0;
            while (true) {
                try {
                    if (i8 >= this.f128818c.size()) {
                        break;
                    }
                    if (this.f128818c.get(i8).c()) {
                        this.f128818c.get(i8).i(false);
                        break;
                    }
                    i8++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (true) {
                if (i7 >= this.f128818c.size()) {
                    break;
                }
                if (this.f128818c.get(i7).b().equals(activity)) {
                    this.f128818c.get(i7).i(true);
                    break;
                }
                i7++;
            }
        }
    }

    public void q(boolean z7) {
        f128814e = z7;
    }

    public void r(c cVar) {
        this.f128819d = cVar;
    }

    @TargetApi(11)
    public void s(Intent[] intentArr) {
        u();
        d().startActivities(intentArr);
        b bVarF = f();
        bVarF.b().finish();
        synchronized (this.f128818c) {
            this.f128818c.remove(bVarF);
        }
    }

    public void t(Class<?> cls) {
        synchronized (this.f128818c) {
            try {
                for (int size = this.f128818c.size() - 1; size >= 0; size--) {
                    if (cls.isInstance(this.f128818c.get(size).b())) {
                        return;
                    }
                    this.f128818c.get(size).a();
                    this.f128818c.remove(size);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u() {
        synchronized (this.f128818c) {
            try {
                for (int size = this.f128818c.size() - 1; size >= 0; size--) {
                    if (this.f128818c.get(size).c()) {
                        return;
                    }
                    this.f128818c.get(size).a();
                    this.f128818c.remove(size);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
