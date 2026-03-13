package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5918c6 extends AbstractC5927d6 {
    C5918c6(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final double a(Object obj, long j7) {
        return Double.longBitsToDouble(this.f96037a.getLong(obj, j7));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final float b(Object obj, long j7) {
        return Float.intBitsToFloat(this.f96037a.getInt(obj, j7));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.e6.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.e6.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z7' boolean)' in method call: com.google.android.gms.internal.measurement.e6.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.e6.n(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final void c(Object obj, long j7, boolean z7) {
        if (C5936e6.f96052h) {
            C5936e6.n(obj, j7, z7);
        } else {
            C5936e6.o(obj, j7, z7);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final void d(Object obj, long j7, byte b7) {
        if (C5936e6.f96052h) {
            C5936e6.d(obj, j7, b7);
        } else {
            C5936e6.e(obj, j7, b7);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final void e(Object obj, long j7, double d7) {
        this.f96037a.putLong(obj, j7, Double.doubleToLongBits(d7));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final void f(Object obj, long j7, float f7) {
        this.f96037a.putInt(obj, j7, Float.floatToIntBits(f7));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5927d6
    public final boolean g(Object obj, long j7) {
        return C5936e6.f96052h ? C5936e6.y(obj, j7) : C5936e6.z(obj, j7);
    }
}
