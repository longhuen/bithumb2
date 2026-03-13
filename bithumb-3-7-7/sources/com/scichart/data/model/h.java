package com.scichart.data.model;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public interface h<T extends Comparable<T>> extends Cloneable {
    boolean A6();

    boolean A8(T t7);

    boolean B6();

    void Ed(h<T> hVar);

    void Ge(double d7, double d8);

    void Hc(double d7, double d8, h<T> hVar);

    boolean J8();

    void Kc(T t7);

    void N8(T t7, T t8);

    double O1();

    com.scichart.data.numerics.math.f<T> Pa();

    void Rb(T t7);

    void S8(h<T> hVar);

    double T1();

    void Y2(double d7, double d8);

    h<T> clone() throws CloneNotSupportedException;

    void d5(i<T> iVar);

    void d9(h<T> hVar);

    void fb(T t7, T t8);

    T getMax();

    T getMin();

    void ia(T t7, T t8);

    void j9(h<T> hVar, p pVar);

    Class<T> o0();

    void ra(double d7, double d8);

    void xa(i<T> iVar);

    T yc();
}
