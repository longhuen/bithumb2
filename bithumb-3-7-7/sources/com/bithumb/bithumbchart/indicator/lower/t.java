package com.bithumb.bithumbchart.indicator.lower;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xshield.dc;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f43152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f43153b;

    public t() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 3, null);
    }

    public static /* synthetic */ t d(t tVar, double d7, double d8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = tVar.f43152a;
        }
        if ((i7 & 2) != 0) {
            d8 = tVar.f43153b;
        }
        return tVar.c(d7, d8);
    }

    public final double a() {
        return this.f43152a;
    }

    public final double b() {
        return this.f43153b;
    }

    @NotNull
    public final t c(double d7, double d8) {
        return new t(d7, d8);
    }

    public final double e() {
        return this.f43153b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Double.compare(this.f43152a, tVar.f43152a) == 0 && Double.compare(this.f43153b, tVar.f43153b) == 0;
    }

    public final double f() {
        return this.f43152a;
    }

    public final void g(double d7) {
        this.f43153b = d7;
    }

    public final void h(double d7) {
        this.f43152a = d7;
    }

    public int hashCode() {
        return (com.appsflyer.a.a(this.f43152a) * 31) + com.appsflyer.a.a(this.f43153b);
    }

    @NotNull
    public String toString() {
        return dc.m996(-62066726) + this.f43152a + dc.m991(-622222882) + this.f43153b + ")";
    }

    public t(double d7, double d8) {
        this.f43152a = d7;
        this.f43153b = d8;
    }

    public /* synthetic */ t(double d7, double d8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0.0d : d7, (i7 & 2) != 0 ? 0.0d : d8);
    }
}
