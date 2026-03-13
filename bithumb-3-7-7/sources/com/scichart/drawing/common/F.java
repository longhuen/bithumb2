package com.scichart.drawing.common;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes5.dex */
public class F extends AbstractC6860b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f125785a;

    public F(int i7) {
        this.f125785a = i7;
    }

    @Override // com.scichart.drawing.common.H
    public boolean a() {
        return com.scichart.drawing.utility.d.a(this.f125785a) > 0;
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public int b() {
        return this.f125785a;
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public void c(Paint paint, float f7, int i7, int i8, int i9, int i10) {
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(com.scichart.drawing.utility.d.b(this.f125785a, f7));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f125785a == ((F) obj).f125785a;
    }

    public int hashCode() {
        return this.f125785a;
    }
}
