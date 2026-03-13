package com.google.android.gms.internal.base;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.P;
import androidx.recyclerview.widget.o;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f95427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f95428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f95429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f95430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f95431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f95432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f95433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f95434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f95435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f95436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f95437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f95438l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f95439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f95440n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f95441o;

    public i(@P Drawable drawable, @P Drawable drawable2) {
        this(null);
        drawable = drawable == null ? g.f95423a : drawable;
        this.f95436j = drawable;
        drawable.setCallback(this);
        h hVar = this.f95435i;
        hVar.f95426b = drawable.getChangingConfigurations() | hVar.f95426b;
        drawable2 = drawable2 == null ? g.f95423a : drawable2;
        this.f95437k = drawable2;
        drawable2.setCallback(this);
        h hVar2 = this.f95435i;
        hVar2.f95426b = drawable2.getChangingConfigurations() | hVar2.f95426b;
    }

    public final Drawable a() {
        return this.f95437k;
    }

    public final void b(int i7) {
        this.f95429c = this.f95430d;
        this.f95432f = 0;
        this.f95431e = o.f.f26872c;
        this.f95427a = 1;
        invalidateSelf();
    }

    public final boolean c() {
        if (!this.f95438l) {
            boolean z7 = false;
            if (this.f95436j.getConstantState() != null && this.f95437k.getConstantState() != null) {
                z7 = true;
            }
            this.f95439m = z7;
            this.f95438l = true;
        }
        return this.f95439m;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r8) {
        /*
            r7 = this;
            int r0 = r7.f95427a
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L39
            if (r0 == r1) goto La
            goto L42
        La:
            long r0 = r7.f95428b
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L42
            long r0 = android.os.SystemClock.uptimeMillis()
            long r4 = r7.f95428b
            long r0 = r0 - r4
            float r0 = (float) r0
            int r1 = r7.f95431e
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 < 0) goto L25
            goto L26
        L25:
            r3 = 0
        L26:
            if (r3 == 0) goto L2a
            r7.f95427a = r2
        L2a:
            float r0 = java.lang.Math.min(r0, r1)
            int r1 = r7.f95429c
            float r1 = (float) r1
            float r1 = r1 * r0
            r0 = 0
            float r1 = r1 + r0
            int r0 = (int) r1
            r7.f95432f = r0
            goto L42
        L39:
            long r3 = android.os.SystemClock.uptimeMillis()
            r7.f95428b = r3
            r7.f95427a = r1
            r3 = 0
        L42:
            int r0 = r7.f95432f
            boolean r1 = r7.f95433g
            android.graphics.drawable.Drawable r4 = r7.f95436j
            android.graphics.drawable.Drawable r5 = r7.f95437k
            if (r3 == 0) goto L61
            if (r1 == 0) goto L51
            if (r0 != 0) goto L56
            goto L52
        L51:
            r2 = r0
        L52:
            r4.draw(r8)
            r0 = r2
        L56:
            int r1 = r7.f95430d
            if (r0 != r1) goto L60
            r5.setAlpha(r1)
            r5.draw(r8)
        L60:
            return
        L61:
            if (r1 == 0) goto L69
            int r2 = r7.f95430d
            int r2 = r2 - r0
            r4.setAlpha(r2)
        L69:
            r4.draw(r8)
            if (r1 == 0) goto L73
            int r1 = r7.f95430d
            r4.setAlpha(r1)
        L73:
            if (r0 <= 0) goto L80
            r5.setAlpha(r0)
            r5.draw(r8)
            int r8 = r7.f95430d
            r5.setAlpha(r8)
        L80:
            r7.invalidateSelf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.base.i.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        h hVar = this.f95435i;
        return changingConfigurations | hVar.f95425a | hVar.f95426b;
    }

    @Override // android.graphics.drawable.Drawable
    @P
    public final Drawable.ConstantState getConstantState() {
        if (!c()) {
            return null;
        }
        this.f95435i.f95425a = getChangingConfigurations();
        return this.f95435i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f95436j.getIntrinsicHeight(), this.f95437k.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f95436j.getIntrinsicWidth(), this.f95437k.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (!this.f95440n) {
            this.f95441o = Drawable.resolveOpacity(this.f95436j.getOpacity(), this.f95437k.getOpacity());
            this.f95440n = true;
        }
        return this.f95441o;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f95434h && super.mutate() == this) {
            if (!c()) {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
            this.f95436j.mutate();
            this.f95437k.mutate();
            this.f95434h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect rect) {
        this.f95436j.setBounds(rect);
        this.f95437k.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j7) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (this.f95432f == this.f95430d) {
            this.f95432f = i7;
        }
        this.f95430d = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@P ColorFilter colorFilter) {
        this.f95436j.setColorFilter(colorFilter);
        this.f95437k.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    i(@P h hVar) {
        this.f95427a = 0;
        this.f95430d = 255;
        this.f95432f = 0;
        this.f95433g = true;
        this.f95435i = new h(hVar);
    }
}
