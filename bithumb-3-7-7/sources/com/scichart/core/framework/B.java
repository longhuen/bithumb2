package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f125477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125478b = true;

    public B(boolean z7) {
        this.f125477a = z7;
    }

    private void a(boolean z7) {
        boolean z8 = this.f125477a;
        if (z8 == z7) {
            return;
        }
        this.f125477a = z7;
        c(z8, z7);
    }

    public final boolean b() {
        return this.f125477a;
    }

    protected void c(boolean z7, boolean z8) {
    }

    public final void d(boolean z7) {
        try {
            a(z7);
        } finally {
            this.f125478b = false;
        }
    }

    public final void e(boolean z7) {
        if (this.f125478b) {
            a(z7);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f125477a == ((B) obj).f125477a;
    }

    public int hashCode() {
        return this.f125477a ? 1 : 0;
    }

    public String toString() {
        return Boolean.toString(this.f125477a);
    }

    public B() {
    }
}
