package com.scichart.drawing.canvas;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.scichart.drawing.common.AbstractC6860b;
import com.scichart.drawing.common.z;

/* JADX INFO: loaded from: classes5.dex */
abstract class g<T extends z> extends f implements com.scichart.drawing.common.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final z f125733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final float f125734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f125735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f125736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f125737f;

    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f125738b;

        a(Paint paint) {
            super(paint);
            this.f125738b = new Path();
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void a(Canvas canvas, float f7, float f8, float f9, float f10) {
            this.f125738b.moveTo(f7, f8);
            this.f125738b.lineTo(f9, f10);
            canvas.drawPath(this.f125738b, this.f125739a);
            this.f125738b.rewind();
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void b(Canvas canvas, float[] fArr, int i7, int i8) {
            int i9 = i8 / 4;
            for (int i10 = 0; i10 < i9; i10++) {
                this.f125738b.moveTo(fArr[i7], fArr[i7 + 1]);
                Path path = this.f125738b;
                int i11 = i7 + 3;
                float f7 = fArr[i7 + 2];
                i7 += 4;
                path.lineTo(f7, fArr[i11]);
            }
            canvas.drawPath(this.f125738b, this.f125739a);
            this.f125738b.rewind();
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void c(Canvas canvas, float[] fArr, int i7, int i8) {
            Path path = this.f125738b;
            int i9 = i7 + 1;
            float f7 = fArr[i7];
            int i10 = i7 + 2;
            path.moveTo(f7, fArr[i9]);
            int i11 = i8 / 2;
            for (int i12 = 1; i12 < i11; i12++) {
                Path path2 = this.f125738b;
                int i13 = i10 + 1;
                float f8 = fArr[i10];
                i10 += 2;
                path2.lineTo(f8, fArr[i13]);
            }
            canvas.drawPath(this.f125738b, this.f125739a);
            this.f125738b.rewind();
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void d(Canvas canvas, RectF rectF) {
            this.f125738b.addOval(rectF, Path.Direction.CW);
            canvas.drawPath(this.f125738b, this.f125739a);
            this.f125738b.rewind();
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void e(Canvas canvas, float f7, float f8, float f9, float f10) {
            this.f125738b.addRect(f7, f8, f9, f10, Path.Direction.CW);
            canvas.drawPath(this.f125738b, this.f125739a);
            this.f125738b.rewind();
        }
    }

    private static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Paint f125739a;

        b(Paint paint) {
            this.f125739a = paint;
        }

        abstract void a(Canvas canvas, float f7, float f8, float f9, float f10);

        abstract void b(Canvas canvas, float[] fArr, int i7, int i8);

        abstract void c(Canvas canvas, float[] fArr, int i7, int i8);

        abstract void d(Canvas canvas, RectF rectF);

        abstract void e(Canvas canvas, float f7, float f8, float f9, float f10);
    }

    private static final class c extends b {
        c(Paint paint) {
            super(paint);
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void a(Canvas canvas, float f7, float f8, float f9, float f10) {
            canvas.drawLine(f7, f8, f9, f10, this.f125739a);
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void b(Canvas canvas, float[] fArr, int i7, int i8) {
            canvas.drawLines(fArr, i7, i8, this.f125739a);
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void c(Canvas canvas, float[] fArr, int i7, int i8) {
            if (i8 % 4 == 0) {
                canvas.drawLines(fArr, i7, i8, this.f125739a);
                canvas.drawLines(fArr, i7 + 2, i8 - 4, this.f125739a);
            } else {
                canvas.drawLines(fArr, i7, i8 - 2, this.f125739a);
                canvas.drawLines(fArr, i7 + 2, i8, this.f125739a);
            }
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void d(Canvas canvas, RectF rectF) {
            canvas.drawOval(rectF, this.f125739a);
        }

        @Override // com.scichart.drawing.canvas.g.b
        final void e(Canvas canvas, float f7, float f8, float f9, float f10) {
            canvas.drawRect(f7, f8, f9, f10, this.f125739a);
        }
    }

    g(z zVar, float f7) {
        this.f125733b = zVar;
        this.f125734c = f7;
        float[] fArr = zVar.f125823c;
        boolean z7 = fArr != null && fArr.length >= 2;
        this.f125735d = z7;
        this.f125736e = true ^ zVar.a();
        zVar.d(this.f125732a, f7);
        this.f125737f = z7 ? new a(this.f125732a) : new c(this.f125732a);
    }

    protected static void b0(Paint paint, Canvas canvas, AbstractC6860b abstractC6860b) {
        abstractC6860b.d(paint, 0, 0, canvas.getWidth(), canvas.getHeight());
    }

    public final void E(Canvas canvas, float f7, float f8, float f9, float f10) {
        e0(canvas);
        this.f125737f.a(canvas, f7, f8, f9, f10);
    }

    public final void L(Canvas canvas, float[] fArr, int i7, int i8) {
        e0(canvas);
        this.f125737f.b(canvas, fArr, i7, i8);
    }

    public final void O(Canvas canvas, float[] fArr, int i7, int i8) {
        e0(canvas);
        this.f125737f.c(canvas, fArr, i7, i8);
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public final int Ob() {
        return this.f125733b.b();
    }

    public final void V(Canvas canvas, RectF rectF) {
        e0(canvas);
        this.f125737f.d(canvas, rectF);
    }

    public final void X(Canvas canvas, float f7, float f8, float f9, float f10) {
        e0(canvas);
        this.f125737f.e(canvas, f7, f8, f9, f10);
    }

    @Override // com.scichart.drawing.common.o
    public final float X8() {
        return this.f125733b.f125822b;
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public final boolean ac() {
        return this.f125736e;
    }

    protected abstract void e0(Canvas canvas);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(gVar.f125734c, this.f125734c) == 0 && this.f125733b.equals(gVar.f125733b);
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
    }

    public int hashCode() {
        int iHashCode = this.f125733b.hashCode() * 31;
        float f7 = this.f125734c;
        return iHashCode + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0);
    }

    @Override // com.scichart.drawing.common.o
    public final boolean y3() {
        return this.f125733b.f125821a;
    }

    @Override // com.scichart.drawing.common.o
    public final boolean z2() {
        return this.f125735d;
    }
}
