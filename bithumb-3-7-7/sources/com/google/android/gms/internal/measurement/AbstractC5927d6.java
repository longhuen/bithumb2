package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractC5927d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Unsafe f96037a;

    AbstractC5927d6(Unsafe unsafe) {
        this.f96037a = unsafe;
    }

    public abstract double a(Object obj, long j7);

    public abstract float b(Object obj, long j7);

    public abstract void c(Object obj, long j7, boolean z7);

    public abstract void d(Object obj, long j7, byte b7);

    public abstract void e(Object obj, long j7, double d7);

    public abstract void f(Object obj, long j7, float f7);

    public abstract boolean g(Object obj, long j7);
}
