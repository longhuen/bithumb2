package com.squareup.otto;

import com.xshield.dc;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f127367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f127368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f127369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f127370d = true;

    d(Object obj, Method method) {
        if (obj == null) {
            throw new NullPointerException("EventHandler target cannot be null.");
        }
        if (method == null) {
            throw new NullPointerException("EventHandler method cannot be null.");
        }
        this.f127367a = obj;
        this.f127368b = method;
        method.setAccessible(true);
        this.f127369c = ((method.hashCode() + 31) * 31) + obj.hashCode();
    }

    public void a(Object obj) throws InvocationTargetException {
        if (!this.f127370d) {
            throw new IllegalStateException(toString() + dc.m992(-876570117));
        }
        try {
            this.f127368b.invoke(this.f127367a, obj);
        } catch (IllegalAccessException e7) {
            throw new AssertionError(e7);
        } catch (InvocationTargetException e8) {
            if (!(e8.getCause() instanceof Error)) {
                throw e8;
            }
            throw ((Error) e8.getCause());
        }
    }

    public void b() {
        this.f127370d = false;
    }

    public boolean c() {
        return this.f127370d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f127368b.equals(dVar.f127368b) && this.f127367a == dVar.f127367a;
    }

    public int hashCode() {
        return this.f127369c;
    }

    public String toString() {
        return dc.m997(-719619475) + this.f127368b + dc.m998(2052263175);
    }
}
