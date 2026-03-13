package com.akexorcist.roundcornerprogressbar.common;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.akexorcist.roundcornerprogressbar.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseRoundCornerProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final int f36531o = 100;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final int f36532p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final int f36533q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected static final int f36534r = 30;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected static final int f36535s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f36536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f36537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f36538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f36542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f36543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f36544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f36545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f36546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f36547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f36548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f36549n;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f36550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f36551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f36552c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36553d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f36554e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f36555f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f36556g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f36557h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f36558i;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeFloat(this.f36550a);
            parcel.writeFloat(this.f36551b);
            parcel.writeFloat(this.f36552c);
            parcel.writeInt(this.f36553d);
            parcel.writeInt(this.f36554e);
            parcel.writeInt(this.f36555f);
            parcel.writeInt(this.f36556g);
            parcel.writeInt(this.f36557h);
            parcel.writeByte(this.f36558i ? (byte) 1 : (byte) 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f36550a = parcel.readFloat();
            this.f36551b = parcel.readFloat();
            this.f36552c = parcel.readFloat();
            this.f36553d = parcel.readInt();
            this.f36554e = parcel.readInt();
            this.f36555f = parcel.readInt();
            this.f36556g = parcel.readInt();
            this.f36557h = parcel.readInt();
            this.f36558i = parcel.readByte() != 0;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseRoundCornerProgressBar.this.h();
            BaseRoundCornerProgressBar.this.k();
        }
    }

    public interface b {
        void a(int i7, float f7, boolean z7, boolean z8);
    }

    public BaseRoundCornerProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            q(context);
        } else {
            s(context, attributeSet);
        }
    }

    private void f() {
        GradientDrawable gradientDrawableC = c(this.f36545j);
        float f7 = this.f36539d - (this.f36540e / 2);
        gradientDrawableC.setCornerRadii(new float[]{f7, f7, f7, f7, f7, f7, f7, f7});
        this.f36536a.setBackground(gradientDrawableC);
    }

    private void g() {
        LinearLayout linearLayout = this.f36536a;
        int i7 = this.f36540e;
        linearLayout.setPadding(i7, i7, i7, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        i(this.f36537b, this.f36542g, this.f36543h, this.f36541f, this.f36539d, this.f36540e, this.f36546k, this.f36548m);
    }

    private void j() {
        setupReverse(this.f36537b);
        setupReverse(this.f36538c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        i(this.f36538c, this.f36542g, this.f36544i, this.f36541f, this.f36539d, this.f36540e, this.f36547l, this.f36548m);
    }

    private void q(Context context) {
        setGravity(17);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        textView.setGravity(17);
        textView.setText(getClass().getSimpleName());
        textView.setTextColor(-1);
        textView.setBackgroundColor(-7829368);
        addView(textView);
    }

    private void r(RelativeLayout.LayoutParams layoutParams) {
        layoutParams.removeRule(11);
        layoutParams.removeRule(21);
        layoutParams.removeRule(9);
        layoutParams.removeRule(20);
    }

    private void setupReverse(LinearLayout linearLayout) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        r(layoutParams);
        if (this.f36548m) {
            layoutParams.addRule(11);
            layoutParams.addRule(21);
        } else {
            layoutParams.addRule(9);
            layoutParams.addRule(20);
        }
        linearLayout.setLayoutParams(layoutParams);
    }

    protected GradientDrawable c(int i7) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i7);
        return gradientDrawable;
    }

    @SuppressLint({"NewApi"})
    protected float d(float f7) {
        return Math.round(f7 * (getContext().getResources().getDisplayMetrics().densityDpi / 160));
    }

    protected void e() {
        f();
        g();
        j();
        h();
        k();
        p();
    }

    public float getLayoutWidth() {
        return this.f36541f;
    }

    public float getMax() {
        return this.f36542g;
    }

    public int getPadding() {
        return this.f36540e;
    }

    public float getProgress() {
        return this.f36543h;
    }

    public int getProgressBackgroundColor() {
        return this.f36545j;
    }

    public int getProgressColor() {
        return this.f36546k;
    }

    public int getRadius() {
        return this.f36539d;
    }

    public float getSecondaryProgress() {
        return this.f36544i;
    }

    public int getSecondaryProgressColor() {
        return this.f36547l;
    }

    public float getSecondaryProgressWidth() {
        if (this.f36538c != null) {
            return r0.getWidth();
        }
        return 0.0f;
    }

    protected abstract void i(LinearLayout linearLayout, float f7, float f8, float f9, int i7, int i8, int i9, boolean z7);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        e();
    }

    protected abstract int l();

    protected abstract void m(Context context, AttributeSet attributeSet);

    protected abstract void n();

    public boolean o() {
        return this.f36548m;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f36539d = savedState.f36553d;
        this.f36540e = savedState.f36554e;
        this.f36545j = savedState.f36555f;
        this.f36546k = savedState.f36556g;
        this.f36547l = savedState.f36557h;
        this.f36542g = savedState.f36550a;
        this.f36543h = savedState.f36551b;
        this.f36544i = savedState.f36552c;
        this.f36548m = savedState.f36558i;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f36553d = this.f36539d;
        savedState.f36554e = this.f36540e;
        savedState.f36555f = this.f36545j;
        savedState.f36556g = this.f36546k;
        savedState.f36557h = this.f36547l;
        savedState.f36550a = this.f36542g;
        savedState.f36551b = this.f36543h;
        savedState.f36552c = this.f36544i;
        savedState.f36558i = this.f36548m;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (isInEditMode()) {
            return;
        }
        this.f36541f = i7;
        e();
        postDelayed(new a(), 5L);
    }

    protected abstract void p();

    public void s(Context context, AttributeSet attributeSet) {
        t(context, attributeSet);
        removeAllViews();
        LayoutInflater.from(context).inflate(l(), this);
        this.f36536a = (LinearLayout) findViewById(b.c.f36495b);
        this.f36537b = (LinearLayout) findViewById(b.c.f36496c);
        this.f36538c = (LinearLayout) findViewById(b.c.f36498e);
        n();
    }

    public void setMax(float f7) {
        if (f7 >= 0.0f) {
            this.f36542g = f7;
        }
        if (this.f36543h > f7) {
            this.f36543h = f7;
        }
        h();
        k();
    }

    public void setOnProgressChangedListener(b bVar) {
        this.f36549n = bVar;
    }

    public void setPadding(int i7) {
        if (i7 >= 0) {
            this.f36540e = i7;
        }
        g();
        h();
        k();
    }

    public void setProgress(float f7) {
        if (f7 < 0.0f) {
            this.f36543h = 0.0f;
        } else {
            float f8 = this.f36542g;
            if (f7 > f8) {
                this.f36543h = f8;
            } else {
                this.f36543h = f7;
            }
        }
        h();
        b bVar = this.f36549n;
        if (bVar != null) {
            bVar.a(getId(), this.f36543h, true, false);
        }
    }

    public void setProgressBackgroundColor(int i7) {
        this.f36545j = i7;
        f();
    }

    public void setProgressColor(int i7) {
        this.f36546k = i7;
        h();
    }

    public void setRadius(int i7) {
        if (i7 >= 0) {
            this.f36539d = i7;
        }
        f();
        h();
        k();
    }

    public void setReverse(boolean z7) {
        this.f36548m = z7;
        j();
        h();
        k();
    }

    public void setSecondaryProgress(float f7) {
        if (f7 < 0.0f) {
            this.f36544i = 0.0f;
        } else {
            float f8 = this.f36542g;
            if (f7 > f8) {
                this.f36544i = f8;
            } else {
                this.f36544i = f7;
            }
        }
        k();
        b bVar = this.f36549n;
        if (bVar != null) {
            bVar.a(getId(), this.f36544i, false, true);
        }
    }

    public void setSecondaryProgressColor(int i7) {
        this.f36547l = i7;
        k();
    }

    public void t(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f.f36515l);
        this.f36539d = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36521r, d(30.0f));
        this.f36540e = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36517n, d(0.0f));
        this.f36548m = typedArrayObtainStyledAttributes.getBoolean(b.f.f36522s, false);
        this.f36542g = typedArrayObtainStyledAttributes.getFloat(b.f.f36518o, 100.0f);
        this.f36543h = typedArrayObtainStyledAttributes.getFloat(b.f.f36519p, 0.0f);
        this.f36544i = typedArrayObtainStyledAttributes.getFloat(b.f.f36523t, 0.0f);
        this.f36545j = typedArrayObtainStyledAttributes.getColor(b.f.f36516m, context.getResources().getColor(b.C0286b.f36491a));
        this.f36546k = typedArrayObtainStyledAttributes.getColor(b.f.f36520q, context.getResources().getColor(b.C0286b.f36492b));
        this.f36547l = typedArrayObtainStyledAttributes.getColor(b.f.f36524u, context.getResources().getColor(b.C0286b.f36493c));
        typedArrayObtainStyledAttributes.recycle();
        m(context, attributeSet);
    }

    @TargetApi(11)
    public BaseRoundCornerProgressBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        if (isInEditMode()) {
            q(context);
        } else {
            s(context, attributeSet);
        }
    }
}
