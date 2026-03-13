package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f125479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125480b = true;

    public C(double d7) {
        this.f125479a = d7;
    }

    private void a(double d7) {
        double d8 = this.f125479a;
        if (d8 == d7) {
            return;
        }
        this.f125479a = d7;
        c(d8, d7);
    }

    public final double b() {
        return this.f125479a;
    }

    protected void c(double d7, double d8) {
    }

    public final void d(double d7) {
        try {
            a(d7);
        } finally {
            this.f125480b = false;
        }
    }

    public final void e(double d7) {
        if (this.f125480b) {
            a(d7);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && Double.compare(((C) obj).f125479a, this.f125479a) == 0;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f125479a);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public String toString() {
        return Double.toString(this.f125479a);
    }

    public C() {
    }
}
