package com.akexorcist.roundcornerprogressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.akexorcist.roundcornerprogressbar.b;
import com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class TextRoundCornerProgressBar extends BaseRoundCornerProgressBar implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected static final int f36451y = 16;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static final int f36452z = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f36453t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f36454u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f36455v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f36456w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f36457x;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f36459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f36461d;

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
            parcel.writeInt(this.f36458a);
            parcel.writeInt(this.f36459b);
            parcel.writeInt(this.f36460c);
            parcel.writeString(this.f36461d);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f36458a = parcel.readInt();
            this.f36459b = parcel.readInt();
            this.f36460c = parcel.readInt();
            this.f36461d = parcel.readString();
        }
    }

    public TextRoundCornerProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void A() {
        w();
        if (this.f36453t.getMeasuredWidth() + (getTextProgressMargin() * 2) + this.f36456w < ((int) ((getLayoutWidth() - (getPadding() * 2)) / (getMax() / getProgress())))) {
            u();
        } else {
            v();
        }
    }

    private void B() {
        this.f36453t.setTextSize(0, this.f36455v);
    }

    private void u() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36453t.getLayoutParams();
        if (o()) {
            int i7 = b.c.f36496c;
            layoutParams.addRule(5, i7);
            layoutParams.addRule(18, i7);
        } else {
            int i8 = b.c.f36496c;
            layoutParams.addRule(7, i8);
            layoutParams.addRule(19, i8);
        }
        this.f36453t.setLayoutParams(layoutParams);
    }

    private void v() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36453t.getLayoutParams();
        if (o()) {
            int i7 = b.c.f36496c;
            layoutParams.addRule(0, i7);
            layoutParams.addRule(16, i7);
        } else {
            int i8 = b.c.f36496c;
            layoutParams.addRule(1, i8);
            layoutParams.addRule(17, i8);
        }
        this.f36453t.setLayoutParams(layoutParams);
    }

    private void w() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f36453t.getLayoutParams();
        layoutParams.addRule(5, 0);
        layoutParams.addRule(7, 0);
        layoutParams.addRule(0, 0);
        layoutParams.addRule(1, 0);
        layoutParams.removeRule(16);
        layoutParams.removeRule(17);
        layoutParams.removeRule(18);
        layoutParams.removeRule(19);
        this.f36453t.setLayoutParams(layoutParams);
    }

    private void x() {
        this.f36453t.setText(this.f36457x);
    }

    private void y() {
        this.f36453t.setTextColor(this.f36454u);
    }

    private void z() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f36453t.getLayoutParams();
        int i7 = this.f36456w;
        marginLayoutParams.setMargins(i7, 0, i7, 0);
        this.f36453t.setLayoutParams(marginLayoutParams);
    }

    public String getProgressText() {
        return this.f36457x;
    }

    public int getTextProgressColor() {
        return this.f36454u;
    }

    public int getTextProgressMargin() {
        return this.f36456w;
    }

    public int getTextProgressSize() {
        return this.f36455v;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void i(LinearLayout linearLayout, float f7, float f8, float f9, int i7, int i8, int i9, boolean z7) {
        GradientDrawable gradientDrawableC = c(i9);
        float f10 = i7 - (i8 / 2);
        gradientDrawableC.setCornerRadii(new float[]{f10, f10, f10, f10, f10, f10, f10, f10});
        linearLayout.setBackground(gradientDrawableC);
        int i10 = (int) ((f9 - (i8 * 2)) / (f7 / f8));
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.width = i10;
        linearLayout.setLayoutParams(layoutParams);
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected int l() {
        return b.d.f36502c;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void m(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f.f36525v);
        this.f36454u = typedArrayObtainStyledAttributes.getColor(b.f.f36527x, -1);
        this.f36455v = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36529z, d(16.0f));
        this.f36456w = (int) typedArrayObtainStyledAttributes.getDimension(b.f.f36528y, d(10.0f));
        this.f36457x = typedArrayObtainStyledAttributes.getString(b.f.f36526w);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void n() {
        TextView textView = (TextView) findViewById(b.c.f36499f);
        this.f36453t = textView;
        textView.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f36453t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        A();
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f36454u = savedState.f36458a;
        this.f36455v = savedState.f36459b;
        this.f36456w = savedState.f36460c;
        this.f36457x = savedState.f36461d;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f36458a = this.f36454u;
        savedState.f36459b = this.f36455v;
        savedState.f36460c = this.f36456w;
        savedState.f36461d = this.f36457x;
        return savedState;
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    protected void p() {
        x();
        B();
        z();
        A();
        y();
    }

    @Override // com.akexorcist.roundcornerprogressbar.common.BaseRoundCornerProgressBar
    public void setProgress(float f7) {
        super.setProgress(f7);
        A();
    }

    public void setProgressText(String str) {
        this.f36457x = str;
        x();
        A();
    }

    public void setTextProgressColor(int i7) {
        this.f36454u = i7;
        y();
    }

    public void setTextProgressMargin(int i7) {
        this.f36456w = i7;
        z();
        A();
    }

    public void setTextProgressSize(int i7) {
        this.f36455v = i7;
        B();
        A();
    }

    public TextRoundCornerProgressBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
