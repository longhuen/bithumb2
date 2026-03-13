package com.scichart.drawing.canvas;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.scichart.drawing.common.C6864f;
import com.scichart.drawing.common.InterfaceC6870l;

/* JADX INFO: loaded from: classes5.dex */
class c implements InterfaceC6870l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Paint f125731a;

    public c(C6864f c6864f) {
        Paint paint = new Paint();
        this.f125731a = paint;
        c6864f.b(paint);
    }

    @Override // com.scichart.drawing.common.InterfaceC6870l
    public final Typeface M1() {
        return this.f125731a.getTypeface();
    }

    @Override // com.scichart.drawing.common.InterfaceC6870l
    public void a2(String str, Rect rect) {
        rect.set(0, 0, (int) this.f125731a.measureText(str), (int) this.f125731a.getTextSize());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(cVar.f125731a.getTextSize(), this.f125731a.getTextSize()) == 0 && this.f125731a.getTypeface().equals(cVar.f125731a.getTypeface());
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
    }

    public int hashCode() {
        return (this.f125731a.getTypeface().hashCode() * 31) + (this.f125731a.getTextSize() != 0.0f ? Float.floatToIntBits(this.f125731a.getTextSize()) : 0);
    }

    @Override // com.scichart.drawing.common.InterfaceC6870l
    public final float kc() {
        return this.f125731a.getTextSize();
    }
}
