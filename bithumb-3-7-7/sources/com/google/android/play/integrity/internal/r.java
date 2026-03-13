package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes4.dex */
final class r extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f101469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f101470b;

    r(int i7, long j7) {
        this.f101469a = i7;
        this.f101470b = j7;
    }

    @Override // com.google.android.play.integrity.internal.s
    public final int a() {
        return this.f101469a;
    }

    @Override // com.google.android.play.integrity.internal.s
    public final long b() {
        return this.f101470b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f101469a == sVar.a() && this.f101470b == sVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.f101470b;
        return ((this.f101469a ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f101469a + ", eventTimestamp=" + this.f101470b + "}";
    }
}
