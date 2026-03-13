package io.reactivex.internal.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class w<T> implements v5.o<List<T>, List<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator<? super T> f137661a;

    public w(Comparator<? super T> comparator) {
        this.f137661a = comparator;
    }

    @Override // v5.o
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<T> a(List<T> list) throws Exception {
        Collections.sort(list, this.f137661a);
        return list;
    }
}
