package com.scichart.core.common;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class Size {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Size f125455c = new Size(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Size f125456d = new Size(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f125457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f125458b;

    public Size(int i7, int i8) {
        this.f125457a = i7;
        this.f125458b = i8;
    }

    public boolean a() {
        int i7 = this.f125457a;
        Size size = f125455c;
        return i7 == size.f125457a && this.f125458b == size.f125458b;
    }

    public boolean b() {
        int i7 = this.f125457a;
        Size size = f125456d;
        return i7 == size.f125457a && this.f125458b == size.f125458b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Size.class != obj.getClass()) {
            return false;
        }
        Size size = (Size) obj;
        return this.f125458b == size.f125458b && this.f125457a == size.f125457a;
    }

    public int hashCode() {
        return (this.f125457a * 31) + this.f125458b;
    }

    public String toString() {
        return dc.m992(-876495269) + this.f125457a + dc.m992(-874694581) + this.f125458b + '}';
    }
}
