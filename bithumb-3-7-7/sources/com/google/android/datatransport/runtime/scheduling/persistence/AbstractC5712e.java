package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.C5708a;
import com.google.auto.value.AutoValue;

/* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class AbstractC5712e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f93594b = 200;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f93595c = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f93593a = 10485760;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f93596d = 604800000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f93597e = 81920;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final AbstractC5712e f93598f = a().f(f93593a).d(200).b(10000).c(f93596d).e(f93597e).a();

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.e$a */
    @AutoValue.Builder
    static abstract class a {
        a() {
        }

        abstract AbstractC5712e a();

        abstract a b(int i7);

        abstract a c(long j7);

        abstract a d(int i7);

        abstract a e(int i7);

        abstract a f(long j7);
    }

    AbstractC5712e() {
    }

    static a a() {
        return new C5708a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();

    a g() {
        return a().f(f()).d(d()).b(b()).c(c()).e(e());
    }
}
