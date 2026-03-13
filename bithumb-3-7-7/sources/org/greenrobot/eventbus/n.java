package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Method f151490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f151491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Class<?> f151492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f151493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f151494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f151495f;

    public n(Method method, Class<?> cls, ThreadMode threadMode, int i7, boolean z7) {
        this.f151490a = method;
        this.f151491b = threadMode;
        this.f151492c = cls;
        this.f151493d = i7;
        this.f151494e = z7;
    }

    private synchronized void a() {
        if (this.f151495f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f151490a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f151490a.getName());
            sb.append('(');
            sb.append(this.f151492c.getName());
            this.f151495f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        a();
        n nVar = (n) obj;
        nVar.a();
        return this.f151495f.equals(nVar.f151495f);
    }

    public int hashCode() {
        return this.f151490a.hashCode();
    }
}
