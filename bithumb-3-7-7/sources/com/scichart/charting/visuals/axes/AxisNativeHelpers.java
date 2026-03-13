package com.scichart.charting.visuals.axes;

import com.scichart.core.model.IntegerValues;

/* JADX INFO: loaded from: classes5.dex */
class AxisNativeHelpers {
    static {
        try {
            com.scichart.core.utility.n.b();
            init();
        } catch (UnsatisfiedLinkError unused) {
            com.scichart.core.utility.p.b().f("AxisNativeHelpers", "Native library failed to load", new Object[0]);
        }
    }

    private static native void init();

    public static native void performCulling(IntegerValues integerValues, float[] fArr, int[] iArr, int i7);
}
