package com.scichart.data.model;

import android.os.Parcelable;
import java.lang.Comparable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ISciList<T extends Comparable<T>> extends List<T>, f, Parcelable {
    double B1(int i7, int i8, double d7);

    boolean D2(T[] tArr);

    boolean I3(int i7, Iterable<T> iterable);

    void L1(int i7, T[] tArr);

    boolean N7(I4.d<T> dVar);

    boolean Sa(int i7, T[] tArr);

    Class<T> Sc();

    boolean X2(Iterable<T> iterable);

    void Zc(int i7, Iterable<T> iterable);

    boolean ba(int i7, I4.d<T> dVar);

    boolean fd(int i7, int i8);

    void l5(int i7, int i8, h<T> hVar);

    void la(int i7, int i8, h<T> hVar);

    T m7();

    int n8(T t7, L4.b bVar, boolean z7);

    void p9(int i7);

    void q3(h<T> hVar);

    void qd(int i7, I4.d<T> dVar);

    void removeRange(int i7, int i8);

    boolean tc(int i7, int i8);

    T u6();
}
