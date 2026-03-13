package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
class J<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<a<T>> f26087b = new SparseArray<>(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a<T> f26088c;

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T[] f26089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f26091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a<T> f26092d;

        public a(Class<T> cls, int i7) {
            this.f26089a = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i7));
        }

        boolean a(int i7) {
            int i8 = this.f26090b;
            return i8 <= i7 && i7 < i8 + this.f26091c;
        }

        T b(int i7) {
            return this.f26089a[i7 - this.f26090b];
        }
    }

    public J(int i7) {
        this.f26086a = i7;
    }

    public a<T> a(a<T> aVar) {
        int iIndexOfKey = this.f26087b.indexOfKey(aVar.f26090b);
        if (iIndexOfKey < 0) {
            this.f26087b.put(aVar.f26090b, aVar);
            return null;
        }
        a<T> aVarValueAt = this.f26087b.valueAt(iIndexOfKey);
        this.f26087b.setValueAt(iIndexOfKey, aVar);
        if (this.f26088c == aVarValueAt) {
            this.f26088c = aVar;
        }
        return aVarValueAt;
    }

    public void b() {
        this.f26087b.clear();
    }

    public a<T> c(int i7) {
        if (i7 < 0 || i7 >= this.f26087b.size()) {
            return null;
        }
        return this.f26087b.valueAt(i7);
    }

    public T d(int i7) {
        a<T> aVar = this.f26088c;
        if (aVar == null || !aVar.a(i7)) {
            int iIndexOfKey = this.f26087b.indexOfKey(i7 - (i7 % this.f26086a));
            if (iIndexOfKey < 0) {
                return null;
            }
            this.f26088c = this.f26087b.valueAt(iIndexOfKey);
        }
        return this.f26088c.b(i7);
    }

    public a<T> e(int i7) {
        a<T> aVar = this.f26087b.get(i7);
        if (this.f26088c == aVar) {
            this.f26088c = null;
        }
        this.f26087b.delete(i7);
        return aVar;
    }

    public int f() {
        return this.f26087b.size();
    }
}
