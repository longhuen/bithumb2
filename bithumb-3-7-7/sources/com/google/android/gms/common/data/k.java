package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    @NonNull
    public static <T, E extends j<T>> ArrayList<T> a(@NonNull ArrayList<E> arrayList) {
        com.scichart.charting.model.i iVar = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            iVar.add(arrayList.get(i7).b());
        }
        return iVar;
    }

    @NonNull
    public static <T, E extends j<T>> ArrayList<T> b(@NonNull E[] eArr) {
        com.scichart.charting.model.i iVar = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e7 : eArr) {
            iVar.add(e7.b());
        }
        return iVar;
    }

    @NonNull
    public static <T, E extends j<T>> ArrayList<T> c(@NonNull Iterable<E> iterable) {
        com.scichart.charting.model.i iVar = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            iVar.add(it.next().b());
        }
        return iVar;
    }
}
