package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.b0;
import androidx.core.content.res.i;
import f.C6955a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.b0({b0.a.LIBRARY_GROUP_PREFIX})
public class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f9852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f9853c;

    private u1(Context context, TypedArray typedArray) {
        this.f9851a = context;
        this.f9852b = typedArray;
    }

    public static u1 E(Context context, int i7, int[] iArr) {
        return new u1(context, context.obtainStyledAttributes(i7, iArr));
    }

    public static u1 F(Context context, AttributeSet attributeSet, int[] iArr) {
        return new u1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static u1 G(Context context, AttributeSet attributeSet, int[] iArr, int i7, int i8) {
        return new u1(context, context.obtainStyledAttributes(attributeSet, iArr, i7, i8));
    }

    public boolean A(int i7, TypedValue typedValue) {
        return this.f9852b.getValue(i7, typedValue);
    }

    public TypedArray B() {
        return this.f9852b;
    }

    public boolean C(int i7) {
        return this.f9852b.hasValue(i7);
    }

    public int D() {
        return this.f9852b.length();
    }

    public TypedValue H(int i7) {
        return this.f9852b.peekValue(i7);
    }

    public void I() {
        this.f9852b.recycle();
    }

    public boolean a(int i7, boolean z7) {
        return this.f9852b.getBoolean(i7, z7);
    }

    @androidx.annotation.W(21)
    public int b() {
        return this.f9852b.getChangingConfigurations();
    }

    public int c(int i7, int i8) {
        return this.f9852b.getColor(i7, i8);
    }

    public ColorStateList d(int i7) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f9852b.hasValue(i7) || (resourceId = this.f9852b.getResourceId(i7, 0)) == 0 || (colorStateListA = C6955a.a(this.f9851a, resourceId)) == null) ? this.f9852b.getColorStateList(i7) : colorStateListA;
    }

    public float e(int i7, float f7) {
        return this.f9852b.getDimension(i7, f7);
    }

    public int f(int i7, int i8) {
        return this.f9852b.getDimensionPixelOffset(i7, i8);
    }

    public int g(int i7, int i8) {
        return this.f9852b.getDimensionPixelSize(i7, i8);
    }

    public Drawable h(int i7) {
        int resourceId;
        return (!this.f9852b.hasValue(i7) || (resourceId = this.f9852b.getResourceId(i7, 0)) == 0) ? this.f9852b.getDrawable(i7) : C6955a.b(this.f9851a, resourceId);
    }

    public Drawable i(int i7) {
        int resourceId;
        if (!this.f9852b.hasValue(i7) || (resourceId = this.f9852b.getResourceId(i7, 0)) == 0) {
            return null;
        }
        return C1574v.b().d(this.f9851a, resourceId, true);
    }

    public float j(int i7, float f7) {
        return this.f9852b.getFloat(i7, f7);
    }

    @androidx.annotation.P
    public Typeface k(@androidx.annotation.h0 int i7, int i8, @androidx.annotation.P i.g gVar) {
        int resourceId = this.f9852b.getResourceId(i7, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f9853c == null) {
            this.f9853c = new TypedValue();
        }
        return androidx.core.content.res.i.k(this.f9851a, resourceId, this.f9853c, i8, gVar);
    }

    public float l(int i7, int i8, int i9, float f7) {
        return this.f9852b.getFraction(i7, i8, i9, f7);
    }

    public int m(int i7) {
        return this.f9852b.getIndex(i7);
    }

    public int n() {
        return this.f9852b.getIndexCount();
    }

    public int o(int i7, int i8) {
        return this.f9852b.getInt(i7, i8);
    }

    public int p(int i7, int i8) {
        return this.f9852b.getInteger(i7, i8);
    }

    public int q(int i7, int i8) {
        return this.f9852b.getLayoutDimension(i7, i8);
    }

    public int r(int i7, String str) {
        return this.f9852b.getLayoutDimension(i7, str);
    }

    public String s(int i7) {
        return this.f9852b.getNonResourceString(i7);
    }

    public String t() {
        return this.f9852b.getPositionDescription();
    }

    public int u(int i7, int i8) {
        return this.f9852b.getResourceId(i7, i8);
    }

    public Resources v() {
        return this.f9852b.getResources();
    }

    public String w(int i7) {
        return this.f9852b.getString(i7);
    }

    public CharSequence x(int i7) {
        return this.f9852b.getText(i7);
    }

    public CharSequence[] y(int i7) {
        return this.f9852b.getTextArray(i7);
    }

    public int z(int i7) {
        return this.f9852b.getType(i7);
    }
}
