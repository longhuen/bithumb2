package com.scichart.drawing.common;

/* JADX INFO: loaded from: classes5.dex */
public class w extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f125820d;

    public w(v vVar, boolean z7, float f7, float[] fArr) {
        super(z7, f7, fArr);
        this.f125820d = vVar;
    }

    @Override // com.scichart.drawing.common.z, com.scichart.drawing.common.H
    public boolean a() {
        return super.a() && this.f125820d.a();
    }

    @Override // com.scichart.drawing.common.z
    public int b() {
        return this.f125820d.b();
    }

    @Override // com.scichart.drawing.common.z
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return this.f125820d.equals(((w) obj).f125820d);
        }
        return false;
    }

    @Override // com.scichart.drawing.common.z
    public int hashCode() {
        return (super.hashCode() * 31) + this.f125820d.hashCode();
    }
}
