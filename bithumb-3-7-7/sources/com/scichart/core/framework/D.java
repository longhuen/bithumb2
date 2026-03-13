package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f125481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125482b = true;

    public D(float f7) {
        this.f125481a = f7;
    }

    private void a(float f7) {
        float f8 = this.f125481a;
        if (f8 == f7) {
            return;
        }
        this.f125481a = f7;
        c(f8, f7);
    }

    public final float b() {
        return this.f125481a;
    }

    protected void c(float f7, float f8) {
    }

    public final void d(float f7) {
        try {
            a(f7);
        } finally {
            this.f125482b = false;
        }
    }

    public final void e(float f7) {
        if (this.f125482b) {
            a(f7);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Float.compare(((D) obj).f125481a, this.f125481a) == 0;
    }

    public int hashCode() {
        float f7 = this.f125481a;
        if (f7 != 0.0f) {
            return Float.floatToIntBits(f7);
        }
        return 0;
    }

    public String toString() {
        return Float.toString(this.f125481a);
    }

    public D() {
    }
}
