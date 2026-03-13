package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.P;
import l.C7692a;

/* JADX INFO: loaded from: classes.dex */
class g extends Drawable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double f11808q = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f11809r = 1.5f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static a f11810s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11811a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f11813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f11814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f11815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f11816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Path f11817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f11818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f11819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f11820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f11821k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f11823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f11824n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11822l = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11825o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11826p = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f11812b = new Paint(5);

    interface a {
        void a(Canvas canvas, RectF rectF, float f7, Paint paint);
    }

    g(Resources resources, ColorStateList colorStateList, float f7, float f8, float f9) {
        this.f11823m = resources.getColor(C7692a.b.f146817d);
        this.f11824n = resources.getColor(C7692a.b.f146816c);
        this.f11811a = resources.getDimensionPixelSize(C7692a.c.f146818a);
        n(colorStateList);
        Paint paint = new Paint(5);
        this.f11813c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f11816f = (int) (f7 + 0.5f);
        this.f11815e = new RectF();
        Paint paint2 = new Paint(this.f11813c);
        this.f11814d = paint2;
        paint2.setAntiAlias(false);
        s(f8, f9);
    }

    private void a(Rect rect) {
        float f7 = this.f11818h;
        float f8 = f11809r * f7;
        this.f11815e.set(rect.left + f7, rect.top + f8, rect.right - f7, rect.bottom - f8);
        b();
    }

    private void b() {
        float f7 = this.f11816f;
        RectF rectF = new RectF(-f7, -f7, f7, f7);
        RectF rectF2 = new RectF(rectF);
        float f8 = this.f11819i;
        rectF2.inset(-f8, -f8);
        Path path = this.f11817g;
        if (path == null) {
            this.f11817g = new Path();
        } else {
            path.reset();
        }
        this.f11817g.setFillType(Path.FillType.EVEN_ODD);
        this.f11817g.moveTo(-this.f11816f, 0.0f);
        this.f11817g.rLineTo(-this.f11819i, 0.0f);
        this.f11817g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f11817g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f11817g.close();
        float f9 = this.f11816f;
        float f10 = f9 / (this.f11819i + f9);
        Paint paint = this.f11813c;
        float f11 = this.f11816f + this.f11819i;
        int i7 = this.f11823m;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f11, new int[]{i7, i7, this.f11824n}, new float[]{0.0f, f10, 1.0f}, tileMode));
        Paint paint2 = this.f11814d;
        float f12 = this.f11816f;
        float f13 = this.f11819i;
        float f14 = (-f12) + f13;
        float f15 = (-f12) - f13;
        int i8 = this.f11823m;
        paint2.setShader(new LinearGradient(0.0f, f14, 0.0f, f15, new int[]{i8, i8, this.f11824n}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.f11814d.setAntiAlias(false);
    }

    static float c(float f7, float f8, boolean z7) {
        return z7 ? (float) (((double) f7) + ((1.0d - f11808q) * ((double) f8))) : f7;
    }

    static float d(float f7, float f8, boolean z7) {
        return z7 ? (float) (((double) (f7 * f11809r)) + ((1.0d - f11808q) * ((double) f8))) : f7 * f11809r;
    }

    private void e(Canvas canvas) {
        float f7 = this.f11816f;
        float f8 = (-f7) - this.f11819i;
        float f9 = f7 + this.f11811a + (this.f11820j / 2.0f);
        float f10 = f9 * 2.0f;
        boolean z7 = this.f11815e.width() - f10 > 0.0f;
        boolean z8 = this.f11815e.height() - f10 > 0.0f;
        int iSave = canvas.save();
        RectF rectF = this.f11815e;
        canvas.translate(rectF.left + f9, rectF.top + f9);
        canvas.drawPath(this.f11817g, this.f11813c);
        if (z7) {
            canvas.drawRect(0.0f, f8, this.f11815e.width() - f10, -this.f11816f, this.f11814d);
        }
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        RectF rectF2 = this.f11815e;
        canvas.translate(rectF2.right - f9, rectF2.bottom - f9);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f11817g, this.f11813c);
        if (z7) {
            canvas.drawRect(0.0f, f8, this.f11815e.width() - f10, (-this.f11816f) + this.f11819i, this.f11814d);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF3 = this.f11815e;
        canvas.translate(rectF3.left + f9, rectF3.bottom - f9);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f11817g, this.f11813c);
        if (z8) {
            canvas.drawRect(0.0f, f8, this.f11815e.height() - f10, -this.f11816f, this.f11814d);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF4 = this.f11815e;
        canvas.translate(rectF4.right - f9, rectF4.top + f9);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f11817g, this.f11813c);
        if (z8) {
            canvas.drawRect(0.0f, f8, this.f11815e.height() - f10, -this.f11816f, this.f11814d);
        }
        canvas.restoreToCount(iSave4);
    }

    private void n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f11821k = colorStateList;
        this.f11812b.setColor(colorStateList.getColorForState(getState(), this.f11821k.getDefaultColor()));
    }

    private void s(float f7, float f8) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f7 + ". Must be >= 0");
        }
        if (f8 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f8 + ". Must be >= 0");
        }
        float fT = t(f7);
        float fT2 = t(f8);
        if (fT > fT2) {
            if (!this.f11826p) {
                this.f11826p = true;
            }
            fT = fT2;
        }
        if (this.f11820j == fT && this.f11818h == fT2) {
            return;
        }
        this.f11820j = fT;
        this.f11818h = fT2;
        this.f11819i = (int) ((fT * f11809r) + this.f11811a + 0.5f);
        this.f11822l = true;
        invalidateSelf();
    }

    private int t(float f7) {
        int i7 = (int) (f7 + 0.5f);
        return i7 % 2 == 1 ? i7 - 1 : i7;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f11822l) {
            a(getBounds());
            this.f11822l = false;
        }
        canvas.translate(0.0f, this.f11820j / 2.0f);
        e(canvas);
        canvas.translate(0.0f, (-this.f11820j) / 2.0f);
        f11810s.a(canvas, this.f11815e, this.f11816f, this.f11812b);
    }

    ColorStateList f() {
        return this.f11821k;
    }

    float g() {
        return this.f11816f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(d(this.f11818h, this.f11816f, this.f11825o));
        int iCeil2 = (int) Math.ceil(c(this.f11818h, this.f11816f, this.f11825o));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    void h(Rect rect) {
        getPadding(rect);
    }

    float i() {
        return this.f11818h;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f11821k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    float j() {
        float f7 = this.f11818h;
        return (Math.max(f7, this.f11816f + this.f11811a + ((f7 * f11809r) / 2.0f)) * 2.0f) + (((this.f11818h * f11809r) + this.f11811a) * 2.0f);
    }

    float k() {
        float f7 = this.f11818h;
        return (Math.max(f7, this.f11816f + this.f11811a + (f7 / 2.0f)) * 2.0f) + ((this.f11818h + this.f11811a) * 2.0f);
    }

    float l() {
        return this.f11820j;
    }

    void m(boolean z7) {
        this.f11825o = z7;
        invalidateSelf();
    }

    void o(@P ColorStateList colorStateList) {
        n(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11822l = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f11821k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f11812b.getColor() == colorForState) {
            return false;
        }
        this.f11812b.setColor(colorForState);
        this.f11822l = true;
        invalidateSelf();
        return true;
    }

    void p(float f7) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f7 + ". Must be >= 0");
        }
        float f8 = (int) (f7 + 0.5f);
        if (this.f11816f == f8) {
            return;
        }
        this.f11816f = f8;
        this.f11822l = true;
        invalidateSelf();
    }

    void q(float f7) {
        s(this.f11820j, f7);
    }

    void r(float f7) {
        s(f7, this.f11818h);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f11812b.setAlpha(i7);
        this.f11813c.setAlpha(i7);
        this.f11814d.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11812b.setColorFilter(colorFilter);
    }
}
