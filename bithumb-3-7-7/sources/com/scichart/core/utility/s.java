package com.scichart.core.utility;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public static void a(ViewGroup viewGroup, Object obj) {
        if (obj instanceof View) {
            View view = (View) obj;
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(view);
            }
            viewGroup.addView(view);
        }
    }

    public static void b(ViewGroup viewGroup, Object obj, int i7) {
        if (obj instanceof View) {
            View view = (View) obj;
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(view);
            }
            viewGroup.addView(view, i7);
        }
    }

    public static void c(Object obj, Object obj2) {
        if (obj instanceof ViewGroup) {
            a((ViewGroup) obj, obj2);
        }
    }

    public static void d(ViewGroup viewGroup, Object obj) {
        if (obj instanceof View) {
            View view = (View) obj;
            if (viewGroup == view.getParent()) {
                viewGroup.removeView(view);
            }
        }
    }

    public static void e(Object obj, Object obj2) {
        if (obj instanceof ViewGroup) {
            d((ViewGroup) obj, obj2);
        }
    }
}
