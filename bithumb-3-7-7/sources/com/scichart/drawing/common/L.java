package com.scichart.drawing.common;

/* JADX INFO: loaded from: classes5.dex */
public class L extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f125797d;

    public L(I i7, boolean z7, float f7, float[] fArr) {
        super(z7, f7, fArr);
        this.f125797d = i7;
    }

    @Override // com.scichart.drawing.common.z, com.scichart.drawing.common.H
    public boolean a() {
        return super.a() && this.f125797d.a();
    }

    @Override // com.scichart.drawing.common.z
    public int b() {
        return this.f125797d.b();
    }

    @Override // com.scichart.drawing.common.z
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return this.f125797d.equals(((L) obj).f125797d);
        }
        return false;
    }

    @Override // com.scichart.drawing.common.z
    public int hashCode() {
        return (super.hashCode() * 31) + this.f125797d.hashCode();
    }
}
