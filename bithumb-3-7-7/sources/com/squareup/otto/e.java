package com.squareup.otto;

import com.xshield.dc;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f127371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f127372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f127373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f127374d = true;

    e(Object obj, Method method) {
        if (obj == null) {
            throw new NullPointerException("EventProducer target cannot be null.");
        }
        if (method == null) {
            throw new NullPointerException("EventProducer method cannot be null.");
        }
        this.f127371a = obj;
        this.f127372b = method;
        method.setAccessible(true);
        this.f127373c = ((method.hashCode() + 31) * 31) + obj.hashCode();
    }

    public void a() {
        this.f127374d = false;
    }

    public boolean b() {
        return this.f127374d;
    }

    public Object c() throws InvocationTargetException {
        if (!this.f127374d) {
            throw new IllegalStateException(toString() + dc.m997(-719618579));
        }
        try {
            return this.f127372b.invoke(this.f127371a, null);
        } catch (IllegalAccessException e7) {
            throw new AssertionError(e7);
        } catch (InvocationTargetException e8) {
            if (e8.getCause() instanceof Error) {
                throw ((Error) e8.getCause());
            }
            throw e8;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f127372b.equals(eVar.f127372b) && this.f127371a == eVar.f127371a;
    }

    public int hashCode() {
        return this.f127373c;
    }

    public String toString() {
        return dc.m998(2051956775) + this.f127372b + dc.m998(2052263175);
    }
}
