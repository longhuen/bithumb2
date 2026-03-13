package com.scichart.core.utility;

import com.xshield.dc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    public static <T> boolean a(List<T> list, H4.f<T> fVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!fVar.a(list.get(i7))) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean b(List<T> list, H4.f<T> fVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (fVar.a(list.get(i7))) {
                return true;
            }
        }
        return false;
    }

    public static <T> boolean c(List<T> list, T t7) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (list.get(i7) == t7) {
                return true;
            }
        }
        return false;
    }

    public static <T> int d(List<T> list, H4.f<T> fVar) {
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            if (fVar.a(list.get(i8))) {
                i7++;
            }
        }
        return i7;
    }

    public static <T> T e(List<T> list) {
        T t7 = (T) g(list);
        if (t7 != null) {
            return t7;
        }
        throw new UnsupportedOperationException(dc.m996(-61688326));
    }

    public static <T> T f(List<T> list, H4.f<T> fVar) {
        T t7 = (T) h(list, fVar);
        if (t7 != null) {
            return t7;
        }
        throw new UnsupportedOperationException("There is no match");
    }

    public static <T> T g(List<T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T> T h(List<T> list, H4.f<T> fVar) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            T t7 = list.get(i7);
            if (fVar.a(t7)) {
                return t7;
            }
        }
        return null;
    }

    public static <T> boolean i(List<T> list) {
        return list == null || list.isEmpty();
    }

    public static <T> T j(List<T> list) {
        T t7 = (T) l(list);
        if (t7 != null) {
            return t7;
        }
        throw new UnsupportedOperationException(dc.m996(-61688326));
    }

    public static <T> T k(List<T> list, H4.f<T> fVar) {
        T t7 = (T) m(list, fVar);
        if (t7 != null) {
            return t7;
        }
        throw new UnsupportedOperationException("There is no match");
    }

    public static <T> T l(List<T> list) {
        int size = list.size();
        if (size == 0) {
            return null;
        }
        return list.get(size - 1);
    }

    public static <T> T m(List<T> list, H4.f<T> fVar) {
        for (int size = list.size() - 1; size >= 0; size--) {
            T t7 = list.get(size);
            if (fVar.a(t7)) {
                return t7;
            }
        }
        return null;
    }

    public static <T> void n(List<T> list, T t7) {
        if (c(list, t7)) {
            return;
        }
        list.add(t7);
    }

    public static <T, TResult> List<TResult> o(List<T> list, H4.d<T, TResult> dVar) {
        ArrayList arrayList = new ArrayList(list.size());
        p(arrayList, list, dVar);
        return arrayList;
    }

    public static <T, TResult> void p(List<TResult> list, List<T> list2, H4.d<T, TResult> dVar) {
        int size = list2.size();
        for (int i7 = 0; i7 < size; i7++) {
            list.add(dVar.c(list2.get(i7)));
        }
    }

    public static <T> T q(List<T> list, H4.f<T> fVar) {
        T t7 = (T) r(list, fVar);
        if (t7 != null) {
            return t7;
        }
        throw new UnsupportedOperationException("There is no match");
    }

    public static <T> T r(List<T> list, H4.f<T> fVar) {
        int size = list.size();
        T t7 = null;
        for (int i7 = 0; i7 < size; i7++) {
            T t8 = list.get(i7);
            if (fVar.a(t8)) {
                if (t7 != null) {
                    throw new UnsupportedOperationException("There is more than on element");
                }
                t7 = t8;
            }
        }
        return t7;
    }

    public static <T> List<T> s(List<T> list, H4.f<T> fVar) {
        ArrayList arrayList = new ArrayList();
        t(arrayList, list, fVar);
        return arrayList;
    }

    public static <T> void t(List<T> list, List<T> list2, H4.f<T> fVar) {
        int size = list2.size();
        for (int i7 = 0; i7 < size; i7++) {
            T t7 = list2.get(i7);
            if (fVar.a(t7)) {
                list.add(t7);
            }
        }
    }
}
