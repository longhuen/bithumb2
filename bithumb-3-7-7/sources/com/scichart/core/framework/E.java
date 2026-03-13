package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f125483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125484b = true;

    public E(int i7) {
        this.f125483a = i7;
    }

    private void a(int i7) {
        int i8 = this.f125483a;
        if (i8 == i7) {
            return;
        }
        this.f125483a = i7;
        c(i8, i7);
    }

    public final int b() {
        return this.f125483a;
    }

    protected void c(int i7, int i8) {
    }

    public final void d(int i7) {
        try {
            a(i7);
        } finally {
            this.f125484b = false;
        }
    }

    public final void e(int i7) {
        if (this.f125484b) {
            a(i7);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f125483a == ((E) obj).f125483a;
    }

    public int hashCode() {
        return this.f125483a;
    }

    public String toString() {
        return Integer.toString(this.f125483a);
    }

    public E() {
    }
}
