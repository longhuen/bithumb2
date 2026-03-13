package com.scichart.drawing.common;

/* JADX INFO: loaded from: classes5.dex */
public class G extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G f125786e = new G(-16777216, false, 1.0f, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f125787d;

    public G(int i7, boolean z7, float f7, float[] fArr) {
        super(z7, f7, fArr);
        this.f125787d = i7;
    }

    @Override // com.scichart.drawing.common.z, com.scichart.drawing.common.H
    public boolean a() {
        return super.a() && com.scichart.drawing.utility.d.a(this.f125787d) > 0;
    }

    @Override // com.scichart.drawing.common.z
    public int b() {
        return this.f125787d;
    }

    @Override // com.scichart.drawing.common.z
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && this.f125787d == ((G) obj).f125787d;
    }

    @Override // com.scichart.drawing.common.z
    public int hashCode() {
        return (super.hashCode() * 31) + this.f125787d;
    }
}
