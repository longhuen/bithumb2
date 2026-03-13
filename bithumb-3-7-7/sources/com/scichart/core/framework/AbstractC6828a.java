package com.scichart.core.framework;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.scichart.core.framework.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC6828a implements InterfaceC6832e {
    public static <T extends InterfaceC6832e> void D(Map<?, T> map) {
        Iterator<T> it = map.values().iterator();
        while (it.hasNext()) {
            u(it.next());
        }
        map.clear();
    }

    public static <T extends InterfaceC6832e> void n(SparseArray<T> sparseArray) {
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            u(sparseArray.valueAt(i7));
        }
        sparseArray.clear();
    }

    public static void u(InterfaceC6832e interfaceC6832e) {
        if (interfaceC6832e != null) {
            interfaceC6832e.h();
        }
    }

    public static <T extends InterfaceC6832e> void x(List<T> list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            u(list.get(i7));
        }
        list.clear();
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        h();
    }
}
