package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends m<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @P
    l<K, V> f11827m;

    /* JADX INFO: renamed from: androidx.collection.a$a, reason: collision with other inner class name */
    class C0086a extends l<K, V> {
        C0086a() {
        }

        @Override // androidx.collection.l
        protected void a() {
            a.this.clear();
        }

        @Override // androidx.collection.l
        protected Object b(int i7, int i8) {
            return a.this.f11887b[(i7 << 1) + i8];
        }

        @Override // androidx.collection.l
        protected Map<K, V> c() {
            return a.this;
        }

        @Override // androidx.collection.l
        protected int d() {
            return a.this.f11888c;
        }

        @Override // androidx.collection.l
        protected int e(Object obj) {
            return a.this.i(obj);
        }

        @Override // androidx.collection.l
        protected int f(Object obj) {
            return a.this.k(obj);
        }

        @Override // androidx.collection.l
        protected void g(K k7, V v7) {
            a.this.put(k7, v7);
        }

        @Override // androidx.collection.l
        protected void h(int i7) {
            a.this.o(i7);
        }

        @Override // androidx.collection.l
        protected V i(int i7, V v7) {
            return a.this.p(i7, v7);
        }
    }

    public a() {
    }

    private l<K, V> s() {
        if (this.f11827m == null) {
            this.f11827m = new C0086a();
        }
        return this.f11827m;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return s().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return s().m();
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        e(this.f11888c + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean r(@NonNull Collection<?> collection) {
        return l.j(this, collection);
    }

    public boolean t(@NonNull Collection<?> collection) {
        return l.o(this, collection);
    }

    public boolean u(@NonNull Collection<?> collection) {
        return l.p(this, collection);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return s().n();
    }

    public a(int i7) {
        super(i7);
    }

    public a(m mVar) {
        super(mVar);
    }
}
