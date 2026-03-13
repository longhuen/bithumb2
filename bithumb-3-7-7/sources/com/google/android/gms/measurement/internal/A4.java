package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C5853v;
import com.google.android.gms.common.util.InterfaceC5875g;

/* JADX INFO: loaded from: classes4.dex */
final class A4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC5875g f96397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f96398b;

    public A4(InterfaceC5875g interfaceC5875g) {
        C5853v.r(interfaceC5875g);
        this.f96397a = interfaceC5875g;
    }

    public final void a() {
        this.f96398b = 0L;
    }

    public final void b() {
        this.f96398b = this.f96397a.c();
    }

    public final boolean c(long j7) {
        return this.f96398b == 0 || this.f96397a.c() - this.f96398b >= org.apache.commons.lang3.time.b.f151196c;
    }
}
