package com.scichart.data.numerics.pointresamplers;

import com.scichart.data.model.k;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(L4.a aVar, k kVar, int i7) {
        return aVar != L4.a.None && (((Integer) kVar.getMax()).intValue() - ((Integer) kVar.getMin()).intValue()) + 1 > i7 * 4;
    }
}
