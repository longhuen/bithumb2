package com.scichart.charting.model.dataSeries;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface t<TX extends Comparable<TX>, TY extends Comparable<TY>> extends u<TX, TY>, r<TX, TY> {
    void Cb(int i7, Iterable<TX> iterable, Iterable<TY> iterable2);

    void Eb(int i7, TX[] txArr, TY[] tyArr);

    void F(int i7, Iterable<TY> iterable);

    void G(int i7, TY ty);

    void G1(TX[] txArr, TY[] tyArr);

    void H(int i7, I4.d<TY> dVar);

    void H2(int i7, I4.d<TX> dVar, I4.d<TY> dVar2);

    void J3(int i7, Iterable<TX> iterable, Iterable<TY> iterable2);

    void P1(int i7, TX[] txArr, TY[] tyArr);

    void T9(TX tx, TY ty);

    void X5(int i7, TX tx, TY ty);

    void Y4(int i7, TX tx, TY ty);

    void e3(Iterable<TX> iterable, Iterable<TY> iterable2);

    void l(int i7, TX[] txArr);

    void p(int i7, Iterable<TX> iterable);

    void pb(int i7, I4.d<TX> dVar, I4.d<TY> dVar2);

    void q(int i7, TX tx);

    void r(int i7, TY[] tyArr);

    void t(int i7, I4.d<TX> dVar);

    void v6(I4.d<TX> dVar, I4.d<TY> dVar2);
}
