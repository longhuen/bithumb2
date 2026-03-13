package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public enum b implements Callable<List<Object>>, v5.o<Object, List<Object>> {
    INSTANCE;

    public static <T> Callable<List<T>> c() {
        return INSTANCE;
    }

    public static <T, O> v5.o<O, List<T>> d() {
        return INSTANCE;
    }

    @Override // v5.o
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<Object> a(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public List<Object> call() throws Exception {
        return new ArrayList();
    }
}
