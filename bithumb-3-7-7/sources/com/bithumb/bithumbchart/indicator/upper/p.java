package com.bithumb.bithumbchart.indicator.upper;

import com.xshield.dc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f43958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f43959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f43960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f43961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f43962e;

    public p(double d7, double d8, double d9, double d10, double d11) {
        this.f43958a = d7;
        this.f43959b = d8;
        this.f43960c = d9;
        this.f43961d = d10;
        this.f43962e = d11;
    }

    public final double a() {
        return this.f43958a;
    }

    public final double b() {
        return this.f43959b;
    }

    public final double c() {
        return this.f43960c;
    }

    public final double d() {
        return this.f43961d;
    }

    public final double e() {
        return this.f43962e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Double.compare(this.f43958a, pVar.f43958a) == 0 && Double.compare(this.f43959b, pVar.f43959b) == 0 && Double.compare(this.f43960c, pVar.f43960c) == 0 && Double.compare(this.f43961d, pVar.f43961d) == 0 && Double.compare(this.f43962e, pVar.f43962e) == 0;
    }

    @NotNull
    public final p f(double d7, double d8, double d9, double d10, double d11) {
        return new p(d7, d8, d9, d10, d11);
    }

    public final double h() {
        return this.f43962e;
    }

    public int hashCode() {
        return (((((((com.appsflyer.a.a(this.f43958a) * 31) + com.appsflyer.a.a(this.f43959b)) * 31) + com.appsflyer.a.a(this.f43960c)) * 31) + com.appsflyer.a.a(this.f43961d)) * 31) + com.appsflyer.a.a(this.f43962e);
    }

    public final double i() {
        return this.f43960c;
    }

    public final double j() {
        return this.f43961d;
    }

    public final double k() {
        return this.f43958a;
    }

    public final double l() {
        return this.f43959b;
    }

    @NotNull
    public String toString() {
        return dc.m996(-62113038) + this.f43958a + dc.m990(1113255409) + this.f43959b + dc.m990(1113255585) + this.f43960c + dc.m991(-622234074) + this.f43961d + dc.m991(-622233874) + this.f43962e + ")";
    }
}
