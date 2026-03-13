package com.scichart.charting.model.datadistributioncalculator;

import com.scichart.data.model.ISciList;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface f<TX extends Comparable<TX>, TY extends Comparable<TY>> extends com.scichart.data.model.e {
    void J7(ISciList<TX> iSciList, int i7, TX tx, boolean z7);

    void L5(ISciList<TY> iSciList, int i7, I4.d<TY> dVar, boolean z7);

    void O1(ISciList<TX> iSciList, int i7, I4.d<TX> dVar, boolean z7);

    void U0(ISciList<TY> iSciList, int i7, TY ty, boolean z7);

    void clear();
}
