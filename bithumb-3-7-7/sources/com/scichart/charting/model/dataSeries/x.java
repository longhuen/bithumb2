package com.scichart.charting.model.dataSeries;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface x<TX extends Comparable<TX>, TY extends Comparable<TY>, TZ extends Comparable<TZ>> extends y<TX, TY, TZ>, r<TX, TY> {
    void F(int i7, Iterable<TY> iterable);

    void G(int i7, TY ty);

    void H(int i7, I4.d<TY> dVar);

    void K0(int i7, TX tx, TY ty, TZ tz);

    void Q6(int i7, TX tx, TY ty, TZ tz);

    void Q7(int i7, TX[] txArr, TY[] tyArr, TZ[] tzArr);

    void R(int i7, TX[] txArr, TY[] tyArr, TZ[] tzArr);

    void S0(I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TZ> dVar3);

    void U8(int i7, Iterable<TZ> iterable);

    void V5(int i7, I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TZ> dVar3);

    void W1(int i7, Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TZ> iterable3);

    void ed(int i7, TZ[] tzArr);

    void f0(TX[] txArr, TY[] tyArr, TZ[] tzArr);

    void l(int i7, TX[] txArr);

    void l1(int i7, Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TZ> iterable3);

    void n0(int i7, I4.d<TX> dVar, I4.d<TY> dVar2, I4.d<TZ> dVar3);

    void p(int i7, Iterable<TX> iterable);

    void q(int i7, TX tx);

    void qa(int i7, TZ tz);

    void r(int i7, TY[] tyArr);

    void t(int i7, I4.d<TX> dVar);

    void u0(Iterable<TX> iterable, Iterable<TY> iterable2, Iterable<TZ> iterable3);

    void u2(int i7, I4.d<TZ> dVar);

    void z0(TX tx, TY ty, TZ tz);
}
