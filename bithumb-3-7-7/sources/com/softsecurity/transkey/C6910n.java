package com.softsecurity.transkey;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.xshield.dc;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.softsecurity.transkey.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6910n extends ImageView {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f126810u = 900;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f126811v = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f126812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f126813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f126814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f126815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimerTask f126816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f126817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f126818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f126819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Resources f126820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f126821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected String f126822k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f126823l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f126824m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f126825n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f126826o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f126827p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int f126828q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected int f126829r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f126830s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f126831t;

    /* JADX INFO: renamed from: com.softsecurity.transkey.n$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C6910n.this.isPressed()) {
                C6910n.this.performClick();
                C6910n.this.postDelayed(this, 100L);
            }
        }
    }

    public C6910n(Context context, int i7) {
        super(context);
        this.f126816e = new a();
        c(i7);
    }

    private /* synthetic */ void c(int i7) {
        this.f126823l = i7;
        this.f126815d = getContext();
    }

    public void a(int i7) {
        this.f126823l = i7;
    }

    public int b() {
        return this.f126823l;
    }

    public void d(int i7, int i8) {
        this.f126829r = i7 + (this.f126821j / 2);
        this.f126817f = i8;
    }

    public void e(int i7, int i8, int i9, int i10, int i11, int i12, int i13, String str) {
        this.f126814c = i7;
        this.f126821j = i10;
        this.f126813b = i11;
        this.f126828q = i8;
        this.f126826o = i9;
        this.f126818g = i8 + i10;
        this.f126824m = i11 + i9;
        this.f126829r = i8 + (i10 / 2);
        this.f126817f = i9;
        this.f126827p = i12;
        this.f126831t = i13;
        this.f126812a = str;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        dc.m989(motionEvent);
        if (this.f126823l == -8) {
            if (motionEvent.getAction() == 0) {
                postDelayed(this.f126816e, 900L);
            } else if (motionEvent.getAction() == 1) {
                removeCallbacks(this.f126816e);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public C6910n(Context context, int i7, Drawable[] drawableArr, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f126816e = new a();
        c(i7);
    }

    public C6910n(Context context, int i7, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f126816e = new a();
        c(i7);
    }
}
