package me.zhanghai.android.materialprogressbar.internal;

import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes5.dex */
public class ThemeUtils {
    private ThemeUtils() {
    }

    public static int getColorFromAttrRes(int i7, int i8, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i7});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, i8);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static float getFloatFromAttrRes(int i7, float f7, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i7});
        try {
            return typedArrayObtainStyledAttributes.getFloat(0, f7);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
