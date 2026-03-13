package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6095w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f96289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f96290b;

    C6095w4(Object obj, int i7) {
        this.f96289a = obj;
        this.f96290b = i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6095w4)) {
            return false;
        }
        C6095w4 c6095w4 = (C6095w4) obj;
        return this.f96289a == c6095w4.f96289a && this.f96290b == c6095w4.f96290b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f96289a) * 65535) + this.f96290b;
    }
}
