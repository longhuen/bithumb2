package io.reactivex.internal.util;

import java.util.List;
import v5.InterfaceC8265c;

/* JADX INFO: loaded from: classes5.dex */
public enum o implements InterfaceC8265c<List, Object, List> {
    INSTANCE;

    public static <T> InterfaceC8265c<List<T>, T, List<T>> c() {
        return INSTANCE;
    }

    @Override // v5.InterfaceC8265c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List a(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
