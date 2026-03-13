package com.posicube.reader;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class f extends ViewGroup {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f121429h = "f";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ boolean f121430i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f121431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f121432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f121433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f121434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f121435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f121436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    SurfaceView f121437g;

    public f(Context context, AttributeSet attributeSet, int i7, int i8, int i9) {
        super(context, attributeSet);
        this.f121434d = false;
        this.f121435e = -1.0f;
        this.f121431a = i8;
        this.f121432b = i7;
        this.f121433c = i9;
        this.f121436f = context;
        SurfaceView surfaceView = new SurfaceView(context);
        this.f121437g = surfaceView;
        addView(surfaceView);
    }

    public void a(boolean z7) {
        this.f121434d = z7;
    }

    public float getGuideScale() {
        if (this.f121434d) {
            Display defaultDisplay = ((WindowManager) this.f121436f.getSystemService(dc.m992(-874751253))).getDefaultDisplay();
            int rotation = (this.f121433c + defaultDisplay.getRotation()) & 1;
            int width = defaultDisplay.getWidth();
            int height = defaultDisplay.getHeight();
            int i7 = this.f121432b;
            int i8 = this.f121431a;
            if (rotation != 1) {
                i8 = i7;
                i7 = i8;
            }
            float f7 = height;
            float f8 = i7;
            float f9 = f7 / f8;
            float f10 = width;
            float f11 = i8;
            float f12 = f10 / f11;
            if (f12 > f9) {
                f9 = f12;
            }
            int iRound = Math.round(f11 * f9);
            int iRound2 = Math.round(f8 * f9);
            int i9 = (width - iRound) / 2;
            int i10 = (height - iRound2) / 2;
            this.f121437g.layout(i9, i10, (width + iRound) / 2, (height + iRound2) / 2);
            if (i9 < 0 && iRound > width) {
                this.f121435e = f10 / iRound;
            } else if (i10 < 0 && iRound2 > height) {
                float f13 = f7 / iRound2;
                this.f121435e = f13;
                if (f13 < 0.8f) {
                    this.f121435e = 0.8f;
                }
            }
        }
        return this.f121435e;
    }

    public SurfaceHolder getSurfaceHolder() {
        return getSurfaceView().getHolder();
    }

    public SurfaceView getSurfaceView() {
        return this.f121437g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawARGB(255, 255, 0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        if (!z7 || getChildCount() <= 0) {
            return;
        }
        int i11 = i9 - i7;
        int i12 = i10 - i8;
        Display defaultDisplay = ((WindowManager) this.f121436f.getSystemService(dc.m992(-874751253))).getDefaultDisplay();
        String str = f121429h;
        Log.i(str, dc.m996(-61819630) + i11 + dc.m985(-85488420) + i12 + dc.m997(-720120075) + i7 + ", " + i8 + ", " + i9 + ", " + i10 + " : orientation = " + this.f121433c + " : display orientatoin = " + defaultDisplay.getRotation());
        StringBuilder sb = new StringBuilder();
        sb.append("onLayout preview w/h = ");
        sb.append(this.f121431a);
        sb.append(" x ");
        sb.append(this.f121432b);
        Log.i(str, sb.toString());
        int rotation = (this.f121433c + defaultDisplay.getRotation()) & 1;
        if (!this.f121434d) {
            if (rotation == 1) {
                int i13 = (this.f121432b * i11) / this.f121431a;
                this.f121437g.layout(0, (i12 - i13) / 2, i11, (i12 + i13) / 2);
            } else {
                int i14 = (this.f121431a * i11) / this.f121432b;
                this.f121437g.layout(0, (i12 - i14) / 2, i11, (i12 + i14) / 2);
            }
            this.f121435e = 1.0f;
            return;
        }
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int i15 = this.f121432b;
        int i16 = this.f121431a;
        if (rotation != 1) {
            i16 = i15;
            i15 = i16;
        }
        float f7 = i15;
        float f8 = height / f7;
        float f9 = width;
        float f10 = i16;
        float f11 = f9 / f10;
        if (f11 > f8) {
            f8 = f11;
        }
        int iRound = Math.round(f10 * f8);
        int iRound2 = Math.round(f7 * f8);
        int i17 = (width - iRound) / 2;
        this.f121437g.layout(i17, (height - iRound2) / 2, (width + iRound) / 2, (height + iRound2) / 2);
        if (i17 >= 0 || iRound <= width) {
            return;
        }
        this.f121435e = f9 / iRound;
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i7), View.resolveSize(getSuggestedMinimumHeight(), i8));
    }

    public void setOrientationInfo(int i7) {
        this.f121433c = i7;
    }
}
