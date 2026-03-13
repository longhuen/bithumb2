package com.scichart.charting.model.dataSeries;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface n<TX extends Comparable<TX>, TY extends Comparable<TY>> extends o<TX, TY>, r<TX, TY> {
    void Aa(int i7, TX tx, TY ty, TY ty2, TY ty3, TY ty4);

    void D4(int i7, TY[] tyArr, TY[] tyArr2, TY[] tyArr3, TY[] tyArr4);

    void Jc(TX[] txArr, TY[] tyArr, TY[] tyArr2, TY[] tyArr3, TY[] tyArr4);

    void L7(int i7, TY ty, TY ty2, TY ty3, TY ty4);

    void Ua(TX tx, TY ty, TY ty2, TY ty3, TY ty4);

    void f4(int i7, TX[] txArr, TY[] tyArr, TY[] tyArr2, TY[] tyArr3, TY[] tyArr4);

    void h4(int i7, Iterable<TY> iterable, Iterable<TY> iterable2, Iterable<TY> iterable3, Iterable<TY> iterable4);

    void i9(I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TY> dVar3, I4.d<TY> dVar4, I4.d<TY> dVar5);

    void m5(int i7, I4.d<TY> dVar, I4.d<TY> dVar2, I4.d<TY> dVar3, I4.d<TY> dVar4);

    void m9(int i7, Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TY> iterable3, Iterable<TY> iterable4, Iterable<TY> iterable5);

    void uc(Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TY> iterable3, Iterable<TY> iterable4, Iterable<TY> iterable5);

    void z5(int i7, I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TY> dVar3, I4.d<TY> dVar4, I4.d<TY> dVar5);
}
