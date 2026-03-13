package com.scichart.core.utility;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.scichart.core.framework.InterfaceC6833f;

/* JADX INFO: loaded from: classes5.dex */
public final class t {
    public static boolean a(View view, View view2, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationInWindow(iArr2);
        int i7 = iArr[0] - iArr2[0];
        int i8 = iArr[1] - iArr2[1];
        rect.set(i7, i8, view.getWidth() + i7, view.getHeight() + i8);
        return true;
    }

    public static boolean b(View view, View view2, RectF rectF) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationInWindow(iArr2);
        rectF.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], r2 + view.getWidth(), r1 + view.getHeight());
        return true;
    }

    public static boolean c(View view, InterfaceC6833f interfaceC6833f, Rect rect) {
        return a(view, interfaceC6833f.getView(), rect);
    }

    public static boolean d(View view, InterfaceC6833f interfaceC6833f, RectF rectF) {
        return b(view, interfaceC6833f.getView(), rectF);
    }

    public static boolean e(View view, float f7, float f8) {
        return f7 >= 0.0f && f7 < ((float) view.getWidth()) && f8 >= 0.0f && f8 < ((float) view.getHeight());
    }

    public static boolean f(View view, float f7, float f8, View view2) {
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        float f9 = f7 + iArr[0];
        float f10 = f8 + iArr[1];
        view.getLocationInWindow(iArr);
        int i7 = iArr[0];
        int i8 = iArr[1];
        return f9 >= ((float) i7) && f9 < ((float) (view.getWidth() + i7)) && f10 >= ((float) i8) && f10 < ((float) (view.getHeight() + i8));
    }

    public static boolean g(View view, float f7, float f8, InterfaceC6833f interfaceC6833f) {
        return f(view, f7, f8, interfaceC6833f.getView());
    }

    public static boolean h(View view, PointF pointF, View view2) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        pointF.x += iArr[0];
        pointF.y += iArr[1];
        view2.getLocationInWindow(iArr);
        pointF.x -= iArr[0];
        pointF.y -= iArr[1];
        return true;
    }

    public static boolean i(View view, PointF pointF, InterfaceC6833f interfaceC6833f) {
        return h(view, pointF, interfaceC6833f.getView());
    }
}
