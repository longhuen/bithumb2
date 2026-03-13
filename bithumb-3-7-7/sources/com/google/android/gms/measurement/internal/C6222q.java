package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C5853v;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6222q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f97186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f97187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f97188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f97189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f97190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f97191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f97192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Long f97193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f97194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Long f97195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Boolean f97196k;

    C6222q(String str, String str2, long j7, long j8, long j9, long j10, long j11, Long l7, Long l8, Long l9, Boolean bool) {
        C5853v.l(str);
        C5853v.l(str2);
        C5853v.a(j7 >= 0);
        C5853v.a(j8 >= 0);
        C5853v.a(j9 >= 0);
        C5853v.a(j11 >= 0);
        this.f97186a = str;
        this.f97187b = str2;
        this.f97188c = j7;
        this.f97189d = j8;
        this.f97190e = j9;
        this.f97191f = j10;
        this.f97192g = j11;
        this.f97193h = l7;
        this.f97194i = l8;
        this.f97195j = l9;
        this.f97196k = bool;
    }

    final C6222q a(Long l7, Long l8, Boolean bool) {
        return new C6222q(this.f97186a, this.f97187b, this.f97188c, this.f97189d, this.f97190e, this.f97191f, this.f97192g, this.f97193h, l7, l8, bool);
    }

    final C6222q b(long j7, long j8) {
        return new C6222q(this.f97186a, this.f97187b, this.f97188c, this.f97189d, this.f97190e, this.f97191f, j7, Long.valueOf(j8), this.f97194i, this.f97195j, this.f97196k);
    }

    final C6222q c(long j7) {
        return new C6222q(this.f97186a, this.f97187b, this.f97188c, this.f97189d, this.f97190e, j7, this.f97192g, this.f97193h, this.f97194i, this.f97195j, this.f97196k);
    }
}
