package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5911c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C5902b f96020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C5902b f96021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f96022c;

    public C5911c() {
        this.f96020a = new C5902b("", 0L, null);
        this.f96021b = new C5902b("", 0L, null);
        this.f96022c = new ArrayList();
    }

    public final C5902b a() {
        return this.f96020a;
    }

    public final C5902b b() {
        return this.f96021b;
    }

    public final List c() {
        return this.f96022c;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        C5911c c5911c = new C5911c(this.f96020a.clone());
        Iterator it = this.f96022c.iterator();
        while (it.hasNext()) {
            c5911c.f96022c.add(((C5902b) it.next()).clone());
        }
        return c5911c;
    }

    public final void d(C5902b c5902b) {
        this.f96020a = c5902b;
        this.f96021b = c5902b.clone();
        this.f96022c.clear();
    }

    public final void e(String str, long j7, Map map) {
        this.f96022c.add(new C5902b(str, j7, map));
    }

    public final void f(C5902b c5902b) {
        this.f96021b = c5902b;
    }

    public C5911c(C5902b c5902b) {
        this.f96020a = c5902b;
        this.f96021b = c5902b.clone();
        this.f96022c = new ArrayList();
    }
}
