package com.scichart.charting.model.dataSeries;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface l<TX extends Comparable<TX>, TY extends Comparable<TY>> extends m<TX, TY>, r<TX, TY> {
    void B2(TX tx, TY ty, TY ty2, TY ty3);

    void B9(int i7, TY ty, TY ty2, TY ty3);

    void D9(Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TY> iterable3, Iterable<TY> iterable4);

    void Da(I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TY> dVar3, I4.d<TY> dVar4);

    void E8(int i7, TX tx, TY ty, TY ty2, TY ty3);

    void Fa(int i7, Iterable<TY> iterable, Iterable<TY> iterable2, Iterable<TY> iterable3);

    void R2(int i7, TY[] tyArr, TY[] tyArr2, TY[] tyArr3);

    void V3(int i7, I4.d<TY> dVar, I4.d<TY> dVar2, I4.d<TY> dVar3);

    void n5(int i7, I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TY> dVar3, I4.d<TY> dVar4);

    void n9(TX[] txArr, TY[] tyArr, TY[] tyArr2, TY[] tyArr3);

    void u7(int i7, TX[] txArr, TY[] tyArr, TY[] tyArr2, TY[] tyArr3);

    void vd(int i7, Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TY> iterable3, Iterable<TY> iterable4);
}
