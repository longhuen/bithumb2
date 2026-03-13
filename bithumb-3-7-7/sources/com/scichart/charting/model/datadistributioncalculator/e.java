package com.scichart.charting.model.datadistributioncalculator;

import com.scichart.data.model.ISciList;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface e<TX extends Comparable<TX>> extends com.scichart.data.model.e {
    void A6(ISciList<TX> iSciList, int i7, TX tx, boolean z7);

    void B6(ISciList<TX> iSciList, int i7, int i8, TX[] txArr, boolean z7);

    void I7(ISciList<TX> iSciList, int i7, int i8, TX[] txArr, boolean z7);

    void O3(ISciList<TX> iSciList, int i7, I4.d<TX> dVar, boolean z7);

    void Q3(ISciList<TX> iSciList, int i7, int i8, I4.d<TX> dVar, boolean z7);

    void T1(ISciList<TX> iSciList, int i7, TX tx, boolean z7);

    void Y2(ISciList<TX> iSciList, int i7, int i8, Iterable<TX> iterable, boolean z7);

    void clear();

    void d5(ISciList<TX> iSciList, int i7, Iterable<TX> iterable, boolean z7);

    void m2(ISciList<TX> iSciList, int i7, TX[] txArr, boolean z7);

    void p3(ISciList<TX> iSciList, int i7, int i8, I4.d<TX> dVar, boolean z7);

    void p4(ISciList<TX> iSciList, int i7, int i8, Iterable<TX> iterable, boolean z7);

    void s4();

    void y(ISciList<TX> iSciList, TX tx, boolean z7);
}
