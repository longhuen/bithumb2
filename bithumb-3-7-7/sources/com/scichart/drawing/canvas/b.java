package com.scichart.drawing.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.scichart.drawing.common.AbstractC6860b;
import com.scichart.drawing.common.InterfaceC6866h;
import com.scichart.drawing.common.K;

/* JADX INFO: loaded from: classes5.dex */
abstract class b<T extends AbstractC6860b> extends f implements InterfaceC6866h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AbstractC6860b f125726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final float f125727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final K f125728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f125729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f125730f = new RectF();

    protected b(AbstractC6860b abstractC6860b, float f7, K k7) {
        this.f125726b = abstractC6860b;
        this.f125727c = f7;
        this.f125728d = k7;
        this.f125729e = f7 == 0.0f && abstractC6860b.a();
    }

    public abstract void E(Canvas canvas, RectF rectF);

    public abstract void L(Canvas canvas, Path path);

    public abstract void O(Canvas canvas, RectF rectF);

    protected final void V(Canvas canvas, Path path) {
        if (this.f125728d != K.PerPrimitive) {
            this.f125726b.c(this.f125732a, this.f125727c, 0, 0, canvas.getWidth(), canvas.getHeight());
            return;
        }
        path.computeBounds(this.f125730f, true);
        AbstractC6860b abstractC6860b = this.f125726b;
        Paint paint = this.f125732a;
        float f7 = this.f125727c;
        RectF rectF = this.f125730f;
        abstractC6860b.c(paint, f7, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) this.f125730f.height());
    }

    protected final void X(Canvas canvas, RectF rectF) {
        if (this.f125728d == K.PerPrimitive) {
            this.f125726b.c(this.f125732a, this.f125727c, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
        } else {
            this.f125726b.c(this.f125732a, this.f125727c, 0, 0, canvas.getWidth(), canvas.getHeight());
        }
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public final boolean ac() {
        return this.f125729e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(bVar.f125727c, this.f125727c) == 0 && this.f125726b.equals(bVar.f125726b) && this.f125728d == bVar.f125728d;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
    }

    public int hashCode() {
        int iHashCode = this.f125726b.hashCode() * 31;
        float f7 = this.f125727c;
        return ((iHashCode + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31) + this.f125728d.hashCode();
    }
}
