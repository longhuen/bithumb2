package com.scichart.core.framework;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f125475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125476b = true;

    public A(T t7) {
        this.f125475a = t7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(Object obj) {
        if (Objects.equals(this.f125475a, obj)) {
            return;
        }
        Object obj2 = this.f125475a;
        this.f125475a = obj;
        c(obj2, obj);
    }

    public final T b() {
        return (T) this.f125475a;
    }

    protected void c(T t7, T t8) {
    }

    public final void d(T t7) {
        try {
            a(t7);
        } finally {
            this.f125476b = false;
        }
    }

    public final void e(T t7) {
        if (this.f125476b) {
            a(t7);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f125475a, ((A) obj).f125475a);
    }

    public int hashCode() {
        Object obj = this.f125475a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        return this.f125475a.toString();
    }

    public A() {
    }
}
