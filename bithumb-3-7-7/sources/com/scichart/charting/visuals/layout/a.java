package com.scichart.charting.visuals.layout;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.scichart.core.model.IntegerValues;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IntegerValues f124735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f124736b;

    /* JADX INFO: renamed from: com.scichart.charting.visuals.layout.a$a, reason: collision with other inner class name */
    public static class C0990a extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f124737f = 3;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f124738g = 12;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f124739h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f124740i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f124741j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f124742k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f124743l = 4;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f124744m = 8;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f124745n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f124746o = 2;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f124747p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f124748q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f124749r = 2;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f124750s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f124751t = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f124752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f124753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f124754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f124755d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f124756e;

        /* JADX INFO: renamed from: com.scichart.charting.visuals.layout.a$a$a, reason: collision with other inner class name */
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0991a {
        }

        /* JADX INFO: renamed from: com.scichart.charting.visuals.layout.a$a$b */
        @Retention(RetentionPolicy.SOURCE)
        public @interface b {
        }

        public C0990a(int i7, int i8) {
            this(i7, i8, 0, 0);
        }

        public static int a(int i7) {
            return i7 & 3;
        }

        public static int b(int i7) {
            return i7 & 12;
        }

        public static boolean c(int i7) {
            return (i7 & 1) != 0;
        }

        public static boolean d(int i7) {
            return (i7 & 2) != 0;
        }

        public void e(int i7) {
            this.f124753b = i7;
            this.f124754c &= 1;
            this.f124755d = (this.f124755d & 3) | 8;
        }

        public void f(int i7, int i8) {
            this.f124753b = i7;
            this.f124754c &= 1;
            this.f124755d = (this.f124755d & 3) | i8;
        }

        public void g(int i7) {
            ((ViewGroup.LayoutParams) this).height = i7;
        }

        public void h(int i7) {
            this.f124752a = i7;
            this.f124754c = (this.f124754c & 2) | 1;
            this.f124755d &= 12;
        }

        public void i(int i7, int i8) {
            this.f124752a = i7;
            this.f124754c = (this.f124754c & 2) | 1;
            this.f124755d = (this.f124755d & 12) | i8;
        }

        public void j(int i7) {
            this.f124752a = i7;
            this.f124754c &= 2;
            this.f124755d = (this.f124755d & 12) | 2;
        }

        public void k(int i7, int i8) {
            this.f124752a = i7;
            this.f124754c &= 2;
            this.f124755d = (this.f124755d & 12) | i8;
        }

        public void l(int i7) {
            this.f124753b = i7;
            this.f124754c = (this.f124754c & 1) | 2;
            this.f124755d &= 3;
        }

        public void m(int i7, int i8) {
            this.f124753b = i7;
            this.f124754c = (this.f124754c & 1) | 2;
            this.f124755d = (this.f124755d & 3) | i8;
        }

        public void n(int i7) {
            ((ViewGroup.LayoutParams) this).width = i7;
        }

        public C0990a(int i7, int i8, int i9, int i10) {
            super(i7, i8);
            this.f124756e = 0;
            h(i9);
            l(i10);
        }

        public C0990a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f124756e = 0;
        }

        public C0990a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f124756e = 0;
        }
    }

    public a(Context context) {
        super(context);
        this.f124735a = new IntegerValues();
        this.f124736b = new SparseArray();
        setChildrenDrawingOrderEnabled(true);
    }

    private IntegerValues a(int i7) {
        IntegerValues integerValues = (IntegerValues) this.f124736b.get(i7);
        if (integerValues != null) {
            return integerValues;
        }
        IntegerValues integerValues2 = new IntegerValues();
        this.f124736b.append(i7, integerValues2);
        return integerValues2;
    }

    private void c() {
        this.f124735a.clear();
        int size = this.f124736b.size();
        for (int i7 = 0; i7 < size; i7++) {
            IntegerValues integerValues = (IntegerValues) this.f124736b.valueAt(i7);
            this.f124735a.add(integerValues.getItemsArray(), 0, integerValues.size());
            integerValues.clear();
        }
    }

    protected void b(View view, int i7, int i8, int i9, int i10) {
        view.layout(i7, i8, i9, i10);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0990a;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0990a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0990a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i7, int i8) {
        return this.f124735a.size() == i7 ? this.f124735a.get(i8) : i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        /*
            r16 = this;
            r6 = r16
            int r7 = r16.getChildCount()
            int r8 = r20 - r18
            int r9 = r21 - r19
            r11 = 0
        Lb:
            if (r11 >= r7) goto La8
            android.view.View r1 = r6.getChildAt(r11)
            int r0 = r1.getVisibility()
            r2 = 8
            if (r0 == r2) goto La4
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            com.scichart.charting.visuals.layout.a$a r0 = (com.scichart.charting.visuals.layout.a.C0990a) r0
            int r3 = r0.f124754c
            int r4 = r0.f124755d
            int r5 = r0.width
            r12 = -1
            if (r5 == r12) goto L2d
            int r5 = r1.getMeasuredWidth()
            goto L2e
        L2d:
            r5 = r8
        L2e:
            boolean r13 = com.scichart.charting.visuals.layout.a.C0990a.c(r3)
            int r14 = com.scichart.charting.visuals.layout.a.C0990a.a(r4)
            r15 = 1
            r10 = 2
            if (r13 == 0) goto L4c
            if (r14 == r15) goto L45
            if (r14 == r10) goto L41
            int r10 = r0.f124752a
            goto L5b
        L41:
            int r10 = r0.f124752a
            int r10 = r10 - r5
            goto L5b
        L45:
            int r10 = r5 / 2
            int r13 = r0.f124752a
        L49:
            int r13 = r13 - r10
            r10 = r13
            goto L5b
        L4c:
            if (r14 == r15) goto L54
            if (r14 == r10) goto L52
            r10 = 0
            goto L56
        L52:
            r10 = r5
            goto L56
        L54:
            int r10 = r5 / 2
        L56:
            int r13 = r0.f124752a
            int r13 = r8 - r13
            goto L49
        L5b:
            int r13 = r0.height
            if (r13 == r12) goto L64
            int r12 = r1.getMeasuredHeight()
            goto L65
        L64:
            r12 = r9
        L65:
            boolean r3 = com.scichart.charting.visuals.layout.a.C0990a.d(r3)
            int r4 = com.scichart.charting.visuals.layout.a.C0990a.b(r4)
            r13 = 4
            if (r3 == 0) goto L82
            if (r4 == r13) goto L7c
            if (r4 == r2) goto L78
            int r2 = r0.f124753b
        L76:
            r3 = r2
            goto L91
        L78:
            int r2 = r0.f124753b
            int r2 = r2 - r12
            goto L76
        L7c:
            int r2 = r12 / 2
            int r3 = r0.f124753b
        L80:
            int r3 = r3 - r2
            goto L91
        L82:
            if (r4 == r13) goto L8a
            if (r4 == r2) goto L88
            r2 = 0
            goto L8c
        L88:
            r2 = r12
            goto L8c
        L8a:
            int r2 = r12 / 2
        L8c:
            int r3 = r0.f124753b
            int r3 = r9 - r3
            goto L80
        L91:
            int r0 = r0.f124756e
            com.scichart.core.model.IntegerValues r0 = r6.a(r0)
            r0.add(r11)
            int r4 = r10 + r5
            int r5 = r3 + r12
            r0 = r16
            r2 = r10
            r0.b(r1, r2, r3, r4, r5)
        La4:
            int r11 = r11 + 1
            goto Lb
        La8:
            r16.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scichart.charting.visuals.layout.a.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        measureChildren(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i7), 0), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i8), 0));
        setMeasuredDimension(View.resolveSizeAndState(getSuggestedMinimumHeight(), i7, 0), View.resolveSizeAndState(getSuggestedMinimumWidth(), i8, 0));
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0990a(layoutParams);
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f124735a = new IntegerValues();
        this.f124736b = new SparseArray();
        setChildrenDrawingOrderEnabled(true);
    }

    public a(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f124735a = new IntegerValues();
        this.f124736b = new SparseArray();
        setChildrenDrawingOrderEnabled(true);
    }

    @TargetApi(21)
    public a(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f124735a = new IntegerValues();
        this.f124736b = new SparseArray();
        setChildrenDrawingOrderEnabled(true);
    }
}
