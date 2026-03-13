package com.akexorcist.roundcornerprogressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.akexorcist.roundcornerprogressbar.b;
import com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class IconRoundCornerProgressBar extends BaseRoundCornerProgressBar implements View.OnClickListener {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    protected static final int f36424F = 20;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    protected static final int f36425G = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    protected static final int f36426H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected static final int f36427I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected static final int f36428J = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f36429A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f36430B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f36431C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f36432D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private b f36433E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f36434t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f36435u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f36436v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f36437w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f36438x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f36439y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f36440z;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f36445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f36446f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f36447g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f36448h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f36449i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f36450j;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f36441a);
            parcel.writeInt(this.f36442b);
            parcel.writeInt(this.f36443c);
            parcel.writeInt(this.f36444d);
            parcel.writeInt(this.f36445e);
            parcel.writeInt(this.f36446f);
            parcel.writeInt(this.f36447g);
            parcel.writeInt(this.f36448h);
            parcel.writeInt(this.f36449i);
            parcel.writeInt(this.f36450j);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f36441a = parcel.readInt();
            this.f36442b = parcel.readInt();
            this.f36443c = parcel.readInt();
            this.f36444d = parcel.readInt();
            this.f36445e = parcel.readInt();
            this.f36446f = parcel.readInt();
            this.f36447g = parcel.readInt();
            this.f36448h = parcel.readInt();
            this.f36449i = parcel.readInt();
            this.f36450j = parcel.readInt();
        }
    }

    public interface b {
        void a();
    }

    public IconRoundCornerProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void u() {
        GradientDrawable gradientDrawableC = c(this.f36432D);
        float radius = getRadius() - (getPadding() / 2);
        gradientDrawableC.setCornerRadii(new float[]{radius, radius, 0.0f, 0.0f, 0.0f, 0.0f, radius, radius});
        this.f36434t.setBackground(gradientDrawableC);
    }

    private void v() {
        this.f36434t.setImageResource(this.f36435u);
    }

    private void w() {
        int i7 = this.f36439y;
        if (i7 == -1 || i7 == 0) {
            this.f36434t.setPadding(this.f36440z, this.f36430B, this.f36429A, this.f36431C);
        } else {
            this.f36434t.setPadding(i7, i7, i7, i7);
        }
        this.f36434t.invalidate();
    }

    private void x() {
        if (this.f36436v == -1) {
            this.f36434t.setLayoutParams(new LinearLayout.LayoutParams(this.f36437w, this.f36438x));
            return;
        }
        ImageView imageView = this.f36434t;
        int i7 = this.f36436v;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i7, i7));
    }

    public int getColorIconBackground() {
        return this.f36432D;
    }

    public int getIconImageResource() {
        return this.f36435u;
    }

    public int getIconPadding() {
        return this.f36439y;
    }

    public int getIconPaddingBottom() {
        return this.f36431C;
    }

    public int getIconPaddingLeft() {
        return this.f36440z;
    }

    public int getIconPaddingRight() {
        return this.f36429A;
    }

    public int getIconPaddingTop() {
        return this.f36430B;
    }

    public int getIconSize() {
        return this.f36436v;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void i(LinearLayout linearLayout, float f7, float f8, float f9, int i7, int i8, int i9, boolean z7) {
        GradientDrawable gradientDrawableC = c(i9);
        int i10 = i7 - (i8 / 2);
        if (!z7 || f8 == f7) {
            float f10 = i10;
            gradientDrawableC.setCornerRadii(new float[]{0.0f, 0.0f, f10, f10, f10, f10, 0.0f, 0.0f});
        } else {
            float f11 = i10;
            gradientDrawableC.setCornerRadii(new float[]{f11, f11, f11, f11, f11, f11, f11, f11});
        }
        linearLayout.setBackground(gradientDrawableC);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = (int) ((f9 - ((i8 * 2) + this.f36434t.getWidth())) / (f7 / f8));
        linearLayout.setLayoutParams(layoutParams);
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    public int l() {
        return b.d.f36500a;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void m(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f.f36504a);
        this.f36435u = typedArrayObtainStyledAttributes.getResourceId(b.f.f36513j, b.e.f36503a);
        this.f36436v = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36512i, -1.0f);
        this.f36437w = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36514k, d(20.0f));
        this.f36438x = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36506c, d(20.0f));
        this.f36439y = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36507d, -1.0f);
        this.f36440z = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36509f, d(0.0f));
        this.f36429A = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36510g, d(0.0f));
        this.f36430B = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36511h, d(0.0f));
        this.f36431C = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36508e, d(0.0f));
        this.f36432D = typedArrayObtainStyledAttributes.getColor(b.f.f36505b, context.getResources().getColor(b.C0286b.f36491a));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void n() {
        ImageView imageView = (ImageView) findViewById(b.c.f36494a);
        this.f36434t = imageView;
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        if (view.getId() != b.c.f36494a || (bVar = this.f36433E) == null) {
            return;
        }
        bVar.a();
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f36435u = savedState.f36441a;
        this.f36436v = savedState.f36442b;
        this.f36437w = savedState.f36443c;
        this.f36438x = savedState.f36444d;
        this.f36439y = savedState.f36445e;
        this.f36440z = savedState.f36446f;
        this.f36429A = savedState.f36447g;
        this.f36430B = savedState.f36448h;
        this.f36431C = savedState.f36449i;
        this.f36432D = savedState.f36450j;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f36441a = this.f36435u;
        savedState.f36442b = this.f36436v;
        savedState.f36443c = this.f36437w;
        savedState.f36444d = this.f36438x;
        savedState.f36445e = this.f36439y;
        savedState.f36446f = this.f36440z;
        savedState.f36447g = this.f36429A;
        savedState.f36448h = this.f36430B;
        savedState.f36449i = this.f36431C;
        savedState.f36450j = this.f36432D;
        return savedState;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void p() {
        v();
        x();
        w();
        u();
    }

    public void setIconBackgroundColor(int i7) {
        this.f36432D = i7;
        u();
    }

    public void setIconImageResource(int i7) {
        this.f36435u = i7;
        v();
    }

    public void setIconPadding(int i7) {
        if (i7 >= 0) {
            this.f36439y = i7;
        }
        w();
    }

    public void setIconPaddingBottom(int i7) {
        if (i7 > 0) {
            this.f36431C = i7;
        }
        w();
    }

    public void setIconPaddingLeft(int i7) {
        if (i7 > 0) {
            this.f36440z = i7;
        }
        w();
    }

    public void setIconPaddingRight(int i7) {
        if (i7 > 0) {
            this.f36429A = i7;
        }
        w();
    }

    public void setIconPaddingTop(int i7) {
        if (i7 > 0) {
            this.f36430B = i7;
        }
        w();
    }

    public void setIconSize(int i7) {
        if (i7 >= 0) {
            this.f36436v = i7;
        }
        x();
    }

    public void setOnIconClickListener(b bVar) {
        this.f36433E = bVar;
    }

    public IconRoundCornerProgressBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
