package com.scichart.charting.numerics.tickProviders;

import com.scichart.core.model.DoubleValues;

/* JADX INFO: loaded from: classes5.dex */
class k {
    public static void a(DoubleValues doubleValues, double d7, double d8, double d9, double d10) {
        int i7 = 0;
        boolean z7 = d9 == d10;
        if (!com.scichart.core.utility.f.a(d7, d9)) {
            d7 = com.scichart.core.utility.f.k(d7, d9);
        }
        double d11 = d7;
        while (d11 <= d8) {
            if (com.scichart.core.utility.f.a(d11, d10) == z7) {
                doubleValues.add(d11);
            }
            i7++;
            d11 = (((double) i7) * d9) + d7;
        }
    }
}
