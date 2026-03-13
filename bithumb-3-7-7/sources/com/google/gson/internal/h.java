package com.google.gson.internal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<Comparable> f102294h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ boolean f102295i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Comparator<? super K> f102296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e<K, V> f102297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f102298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f102299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final e<K, V> f102300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h<K, V>.b f102301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h<K, V>.c f102302g;

    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    class b extends AbstractSet<Map.Entry<K, V>> {

        class a extends h<K, V>.d<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.e((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarE;
            if (!(obj instanceof Map.Entry) || (eVarE = h.this.e((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.j(eVarE, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f102298c;
        }
    }

    final class c extends AbstractSet<K> {

        class a extends h<K, V>.d<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f102316f;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.k(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.f102298c;
        }
    }

    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<K, V> f102307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<K, V> f102308b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f102309c;

        d() {
            this.f102307a = h.this.f102300e.f102314d;
            this.f102309c = h.this.f102299d;
        }

        final e<K, V> a() {
            e<K, V> eVar = this.f102307a;
            h hVar = h.this;
            if (eVar == hVar.f102300e) {
                throw new NoSuchElementException();
            }
            if (hVar.f102299d != this.f102309c) {
                throw new ConcurrentModificationException();
            }
            this.f102307a = eVar.f102314d;
            this.f102308b = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f102307a != h.this.f102300e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f102308b;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.j(eVar, true);
            this.f102308b = null;
            this.f102309c = h.this.f102299d;
        }
    }

    public h() {
        this(f102294h);
    }

    private boolean c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void g(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private void i(e<K, V> eVar, boolean z7) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f102312b;
            e<K, V> eVar3 = eVar.f102313c;
            int i7 = eVar2 != null ? eVar2.f102318h : 0;
            int i8 = eVar3 != null ? eVar3.f102318h : 0;
            int i9 = i7 - i8;
            if (i9 == -2) {
                e<K, V> eVar4 = eVar3.f102312b;
                e<K, V> eVar5 = eVar3.f102313c;
                int i10 = (eVar4 != null ? eVar4.f102318h : 0) - (eVar5 != null ? eVar5.f102318h : 0);
                if (i10 == -1 || (i10 == 0 && !z7)) {
                    n(eVar);
                } else {
                    o(eVar3);
                    n(eVar);
                }
                if (z7) {
                    return;
                }
            } else if (i9 == 2) {
                e<K, V> eVar6 = eVar2.f102312b;
                e<K, V> eVar7 = eVar2.f102313c;
                int i11 = (eVar6 != null ? eVar6.f102318h : 0) - (eVar7 != null ? eVar7.f102318h : 0);
                if (i11 == 1 || (i11 == 0 && !z7)) {
                    o(eVar);
                } else {
                    n(eVar2);
                    o(eVar);
                }
                if (z7) {
                    return;
                }
            } else if (i9 == 0) {
                eVar.f102318h = i7 + 1;
                if (z7) {
                    return;
                }
            } else {
                eVar.f102318h = Math.max(i7, i8) + 1;
                if (!z7) {
                    return;
                }
            }
            eVar = eVar.f102311a;
        }
    }

    private void m(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f102311a;
        eVar.f102311a = null;
        if (eVar2 != null) {
            eVar2.f102311a = eVar3;
        }
        if (eVar3 == null) {
            this.f102297b = eVar2;
        } else if (eVar3.f102312b == eVar) {
            eVar3.f102312b = eVar2;
        } else {
            eVar3.f102313c = eVar2;
        }
    }

    private void n(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f102312b;
        e<K, V> eVar3 = eVar.f102313c;
        e<K, V> eVar4 = eVar3.f102312b;
        e<K, V> eVar5 = eVar3.f102313c;
        eVar.f102313c = eVar4;
        if (eVar4 != null) {
            eVar4.f102311a = eVar;
        }
        m(eVar, eVar3);
        eVar3.f102312b = eVar;
        eVar.f102311a = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.f102318h : 0, eVar4 != null ? eVar4.f102318h : 0) + 1;
        eVar.f102318h = iMax;
        eVar3.f102318h = Math.max(iMax, eVar5 != null ? eVar5.f102318h : 0) + 1;
    }

    private void o(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f102312b;
        e<K, V> eVar3 = eVar.f102313c;
        e<K, V> eVar4 = eVar2.f102312b;
        e<K, V> eVar5 = eVar2.f102313c;
        eVar.f102312b = eVar5;
        if (eVar5 != null) {
            eVar5.f102311a = eVar;
        }
        m(eVar, eVar2);
        eVar2.f102313c = eVar;
        eVar.f102311a = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.f102318h : 0, eVar5 != null ? eVar5.f102318h : 0) + 1;
        eVar.f102318h = iMax;
        eVar2.f102318h = Math.max(iMax, eVar4 != null ? eVar4.f102318h : 0) + 1;
    }

    private Object p() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f102297b = null;
        this.f102298c = 0;
        this.f102299d++;
        e<K, V> eVar = this.f102300e;
        eVar.f102315e = eVar;
        eVar.f102314d = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return f(obj) != null;
    }

    e<K, V> d(K k7, boolean z7) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f102296a;
        e<K, V> eVar2 = this.f102297b;
        if (eVar2 != null) {
            Comparable comparable = comparator == f102294h ? (Comparable) k7 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.f102316f) : comparator.compare(k7, eVar2.f102316f);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f102312b : eVar2.f102313c;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z7) {
            return null;
        }
        e<K, V> eVar4 = this.f102300e;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k7, eVar4, eVar4.f102315e);
            if (iCompareTo < 0) {
                eVar2.f102312b = eVar;
            } else {
                eVar2.f102313c = eVar;
            }
            i(eVar2, true);
        } else {
            if (comparator == f102294h && !(k7 instanceof Comparable)) {
                throw new ClassCastException(k7.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k7, eVar4, eVar4.f102315e);
            this.f102297b = eVar;
        }
        this.f102298c++;
        this.f102299d++;
        return eVar;
    }

    e<K, V> e(Map.Entry<?, ?> entry) {
        e<K, V> eVarF = f(entry.getKey());
        if (eVarF == null || !c(eVarF.f102317g, entry.getValue())) {
            return null;
        }
        return eVarF;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.b bVar = this.f102301f;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.f102301f = bVar2;
        return bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> f(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return d(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarF = f(obj);
        if (eVarF != null) {
            return eVarF.f102317g;
        }
        return null;
    }

    void j(e<K, V> eVar, boolean z7) {
        int i7;
        if (z7) {
            e<K, V> eVar2 = eVar.f102315e;
            eVar2.f102314d = eVar.f102314d;
            eVar.f102314d.f102315e = eVar2;
        }
        e<K, V> eVar3 = eVar.f102312b;
        e<K, V> eVar4 = eVar.f102313c;
        e<K, V> eVar5 = eVar.f102311a;
        int i8 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                m(eVar, eVar3);
                eVar.f102312b = null;
            } else if (eVar4 != null) {
                m(eVar, eVar4);
                eVar.f102313c = null;
            } else {
                m(eVar, null);
            }
            i(eVar5, false);
            this.f102298c--;
            this.f102299d++;
            return;
        }
        e<K, V> eVarB = eVar3.f102318h > eVar4.f102318h ? eVar3.b() : eVar4.a();
        j(eVarB, false);
        e<K, V> eVar6 = eVar.f102312b;
        if (eVar6 != null) {
            i7 = eVar6.f102318h;
            eVarB.f102312b = eVar6;
            eVar6.f102311a = eVarB;
            eVar.f102312b = null;
        } else {
            i7 = 0;
        }
        e<K, V> eVar7 = eVar.f102313c;
        if (eVar7 != null) {
            i8 = eVar7.f102318h;
            eVarB.f102313c = eVar7;
            eVar7.f102311a = eVarB;
            eVar.f102313c = null;
        }
        eVarB.f102318h = Math.max(i7, i8) + 1;
        m(eVar, eVarB);
    }

    e<K, V> k(Object obj) {
        e<K, V> eVarF = f(obj);
        if (eVarF != null) {
            j(eVarF, true);
        }
        return eVarF;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        h<K, V>.c cVar = this.f102302g;
        if (cVar != null) {
            return cVar;
        }
        h<K, V>.c cVar2 = new c();
        this.f102302g = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k7, V v7) {
        if (k7 == null) {
            throw new NullPointerException("key == null");
        }
        e<K, V> eVarD = d(k7, true);
        V v8 = eVarD.f102317g;
        eVarD.f102317g = v7;
        return v8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarK = k(obj);
        if (eVarK != null) {
            return eVarK.f102317g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f102298c;
    }

    public h(Comparator<? super K> comparator) {
        this.f102298c = 0;
        this.f102299d = 0;
        this.f102300e = new e<>();
        this.f102296a = comparator == null ? f102294h : comparator;
    }

    static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e<K, V> f102311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e<K, V> f102312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e<K, V> f102313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        e<K, V> f102314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        e<K, V> f102315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f102316f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        V f102317g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f102318h;

        e() {
            this.f102316f = null;
            this.f102315e = this;
            this.f102314d = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f102312b; eVar2 != null; eVar2 = eVar2.f102312b) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.f102313c; eVar2 != null; eVar2 = eVar2.f102313c) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k7 = this.f102316f;
            if (k7 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k7.equals(entry.getKey())) {
                return false;
            }
            V v7 = this.f102317g;
            if (v7 == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v7.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f102316f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f102317g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k7 = this.f102316f;
            int iHashCode = k7 == null ? 0 : k7.hashCode();
            V v7 = this.f102317g;
            return iHashCode ^ (v7 != null ? v7.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            V v8 = this.f102317g;
            this.f102317g = v7;
            return v8;
        }

        public String toString() {
            return this.f102316f + "=" + this.f102317g;
        }

        e(e<K, V> eVar, K k7, e<K, V> eVar2, e<K, V> eVar3) {
            this.f102311a = eVar;
            this.f102316f = k7;
            this.f102318h = 1;
            this.f102314d = eVar2;
            this.f102315e = eVar3;
            eVar3.f102314d = this;
            eVar2.f102315e = this;
        }
    }
}
