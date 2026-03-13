package com.scichart.drawing.common;

/* JADX INFO: loaded from: classes5.dex */
public class B extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f125781d;

    public B(A a7, boolean z7, float f7, float[] fArr) {
        super(z7, f7, fArr);
        this.f125781d = a7;
    }

    @Override // com.scichart.drawing.common.z, com.scichart.drawing.common.H
    public boolean a() {
        return super.a() && this.f125781d.a();
    }

    @Override // com.scichart.drawing.common.z
    public int b() {
        return this.f125781d.b();
    }

    @Override // com.scichart.drawing.common.z
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return this.f125781d.equals(((B) obj).f125781d);
        }
        return false;
    }

    @Override // com.scichart.drawing.common.z
    public int hashCode() {
        return (super.hashCode() * 31) + this.f125781d.hashCode();
    }
}
