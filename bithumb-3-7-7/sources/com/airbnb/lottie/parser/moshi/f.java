package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class f<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator<Comparable> f36281i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ boolean f36282j = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Comparator<? super K> f36283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    g<K, V>[] f36284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final g<K, V> f36285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f36286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f36287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f36288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f<K, V>.d f36289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f<K, V>.e f36290h;

    class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    static final class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f36291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f36293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f36294d;

        b() {
        }

        void a(g<K, V> gVar) {
            gVar.f36306c = null;
            gVar.f36304a = null;
            gVar.f36305b = null;
            gVar.f36312i = 1;
            int i7 = this.f36292b;
            if (i7 > 0) {
                int i8 = this.f36294d;
                if ((i8 & 1) == 0) {
                    this.f36294d = i8 + 1;
                    this.f36292b = i7 - 1;
                    this.f36293c++;
                }
            }
            gVar.f36304a = this.f36291a;
            this.f36291a = gVar;
            int i9 = this.f36294d;
            int i10 = i9 + 1;
            this.f36294d = i10;
            int i11 = this.f36292b;
            if (i11 > 0 && (i10 & 1) == 0) {
                this.f36294d = i9 + 2;
                this.f36292b = i11 - 1;
                this.f36293c++;
            }
            int i12 = 4;
            while (true) {
                int i13 = i12 - 1;
                if ((this.f36294d & i13) != i13) {
                    return;
                }
                int i14 = this.f36293c;
                if (i14 == 0) {
                    g<K, V> gVar2 = this.f36291a;
                    g<K, V> gVar3 = gVar2.f36304a;
                    g<K, V> gVar4 = gVar3.f36304a;
                    gVar3.f36304a = gVar4.f36304a;
                    this.f36291a = gVar3;
                    gVar3.f36305b = gVar4;
                    gVar3.f36306c = gVar2;
                    gVar3.f36312i = gVar2.f36312i + 1;
                    gVar4.f36304a = gVar3;
                    gVar2.f36304a = gVar3;
                } else if (i14 == 1) {
                    g<K, V> gVar5 = this.f36291a;
                    g<K, V> gVar6 = gVar5.f36304a;
                    this.f36291a = gVar6;
                    gVar6.f36306c = gVar5;
                    gVar6.f36312i = gVar5.f36312i + 1;
                    gVar5.f36304a = gVar6;
                    this.f36293c = 0;
                } else if (i14 == 2) {
                    this.f36293c = 0;
                }
                i12 *= 2;
            }
        }

        void b(int i7) {
            this.f36292b = ((Integer.highestOneBit(i7) * 2) - 1) - i7;
            this.f36294d = 0;
            this.f36293c = 0;
            this.f36291a = null;
        }

        g<K, V> c() {
            g<K, V> gVar = this.f36291a;
            if (gVar.f36304a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    static class c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<K, V> f36295a;

        c() {
        }

        public g<K, V> a() {
            g<K, V> gVar = this.f36295a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.f36304a;
            gVar.f36304a = null;
            g<K, V> gVar3 = gVar.f36306c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.f36295a = gVar4;
                    return gVar;
                }
                gVar2.f36304a = gVar4;
                gVar3 = gVar2.f36305b;
            }
        }

        void b(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.f36304a = gVar2;
                gVar2 = gVar;
                gVar = gVar.f36305b;
            }
            this.f36295a = gVar2;
        }
    }

    final class d extends AbstractSet<Map.Entry<K, V>> {

        class a extends f<K, V>.AbstractC0284f<Map.Entry<K, V>> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && f.this.g((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> gVarG;
            if (!(obj instanceof Map.Entry) || (gVarG = f.this.g((Map.Entry) obj)) == null) {
                return false;
            }
            f.this.k(gVarG, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f.this.f36286d;
        }
    }

    final class e extends AbstractSet<K> {

        class a extends f<K, V>.AbstractC0284f<K> {
            a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f36309f;
            }
        }

        e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return f.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return f.this.m(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f.this.f36286d;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.moshi.f$f, reason: collision with other inner class name */
    abstract class AbstractC0284f<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f36300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f36301b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36302c;

        AbstractC0284f() {
            this.f36300a = f.this.f36285c.f36307d;
            this.f36302c = f.this.f36287e;
        }

        final g<K, V> a() {
            g<K, V> gVar = this.f36300a;
            f fVar = f.this;
            if (gVar == fVar.f36285c) {
                throw new NoSuchElementException();
            }
            if (fVar.f36287e != this.f36302c) {
                throw new ConcurrentModificationException();
            }
            this.f36300a = gVar.f36307d;
            this.f36301b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f36300a != f.this.f36285c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.f36301b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            f.this.k(gVar, true);
            this.f36301b = null;
            this.f36302c = f.this.f36287e;
        }
    }

    f() {
        this(null);
    }

    private void c() {
        g<K, V>[] gVarArrD = d(this.f36284b);
        this.f36284b = gVarArrD;
        this.f36288f = (gVarArrD.length / 2) + (gVarArrD.length / 4);
    }

    static <K, V> g<K, V>[] d(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i7 = 0; i7 < length; i7++) {
            g<K, V> gVar = gVarArr[i7];
            if (gVar != null) {
                cVar.b(gVar);
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    g<K, V> gVarA = cVar.a();
                    if (gVarA == null) {
                        break;
                    }
                    if ((gVarA.f36310g & length) == 0) {
                        i8++;
                    } else {
                        i9++;
                    }
                }
                bVar.b(i8);
                bVar2.b(i9);
                cVar.b(gVar);
                while (true) {
                    g<K, V> gVarA2 = cVar.a();
                    if (gVarA2 == null) {
                        break;
                    }
                    if ((gVarA2.f36310g & length) == 0) {
                        bVar.a(gVarA2);
                    } else {
                        bVar2.a(gVarA2);
                    }
                }
                gVarArr2[i7] = i8 > 0 ? bVar.c() : null;
                gVarArr2[i7 + length] = i9 > 0 ? bVar2.c() : null;
            }
        }
        return gVarArr2;
    }

    private boolean e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void j(g<K, V> gVar, boolean z7) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.f36305b;
            g<K, V> gVar3 = gVar.f36306c;
            int i7 = gVar2 != null ? gVar2.f36312i : 0;
            int i8 = gVar3 != null ? gVar3.f36312i : 0;
            int i9 = i7 - i8;
            if (i9 == -2) {
                g<K, V> gVar4 = gVar3.f36305b;
                g<K, V> gVar5 = gVar3.f36306c;
                int i10 = (gVar4 != null ? gVar4.f36312i : 0) - (gVar5 != null ? gVar5.f36312i : 0);
                if (i10 == -1 || (i10 == 0 && !z7)) {
                    o(gVar);
                } else {
                    p(gVar3);
                    o(gVar);
                }
                if (z7) {
                    return;
                }
            } else if (i9 == 2) {
                g<K, V> gVar6 = gVar2.f36305b;
                g<K, V> gVar7 = gVar2.f36306c;
                int i11 = (gVar6 != null ? gVar6.f36312i : 0) - (gVar7 != null ? gVar7.f36312i : 0);
                if (i11 == 1 || (i11 == 0 && !z7)) {
                    p(gVar);
                } else {
                    o(gVar2);
                    p(gVar);
                }
                if (z7) {
                    return;
                }
            } else if (i9 == 0) {
                gVar.f36312i = i7 + 1;
                if (z7) {
                    return;
                }
            } else {
                gVar.f36312i = Math.max(i7, i8) + 1;
                if (!z7) {
                    return;
                }
            }
            gVar = gVar.f36304a;
        }
    }

    private void n(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.f36304a;
        gVar.f36304a = null;
        if (gVar2 != null) {
            gVar2.f36304a = gVar3;
        }
        if (gVar3 == null) {
            int i7 = gVar.f36310g;
            this.f36284b[i7 & (r0.length - 1)] = gVar2;
        } else if (gVar3.f36305b == gVar) {
            gVar3.f36305b = gVar2;
        } else {
            gVar3.f36306c = gVar2;
        }
    }

    private void o(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f36305b;
        g<K, V> gVar3 = gVar.f36306c;
        g<K, V> gVar4 = gVar3.f36305b;
        g<K, V> gVar5 = gVar3.f36306c;
        gVar.f36306c = gVar4;
        if (gVar4 != null) {
            gVar4.f36304a = gVar;
        }
        n(gVar, gVar3);
        gVar3.f36305b = gVar;
        gVar.f36304a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.f36312i : 0, gVar4 != null ? gVar4.f36312i : 0) + 1;
        gVar.f36312i = iMax;
        gVar3.f36312i = Math.max(iMax, gVar5 != null ? gVar5.f36312i : 0) + 1;
    }

    private void p(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.f36305b;
        g<K, V> gVar3 = gVar.f36306c;
        g<K, V> gVar4 = gVar2.f36305b;
        g<K, V> gVar5 = gVar2.f36306c;
        gVar.f36305b = gVar5;
        if (gVar5 != null) {
            gVar5.f36304a = gVar;
        }
        n(gVar, gVar2);
        gVar2.f36306c = gVar;
        gVar.f36304a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.f36312i : 0, gVar5 != null ? gVar5.f36312i : 0) + 1;
        gVar.f36312i = iMax;
        gVar2.f36312i = Math.max(iMax, gVar4 != null ? gVar4.f36312i : 0) + 1;
    }

    private static int q(int i7) {
        int i8 = i7 ^ ((i7 >>> 20) ^ (i7 >>> 12));
        return (i8 >>> 4) ^ ((i8 >>> 7) ^ i8);
    }

    private Object r() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f36284b, (Object) null);
        this.f36286d = 0;
        this.f36287e++;
        g<K, V> gVar = this.f36285c;
        g<K, V> gVar2 = gVar.f36307d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.f36307d;
            gVar2.f36308e = null;
            gVar2.f36307d = null;
            gVar2 = gVar3;
        }
        gVar.f36308e = gVar;
        gVar.f36307d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return i(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        f<K, V>.d dVar = this.f36289g;
        if (dVar != null) {
            return dVar;
        }
        f<K, V>.d dVar2 = new d();
        this.f36289g = dVar2;
        return dVar2;
    }

    g<K, V> f(K k7, boolean z7) {
        g<K, V> gVar;
        int i7;
        g<K, V> gVar2;
        Comparator<? super K> comparator = this.f36283a;
        g<K, V>[] gVarArr = this.f36284b;
        int iQ = q(k7.hashCode());
        int length = (gVarArr.length - 1) & iQ;
        g<K, V> gVar3 = gVarArr[length];
        if (gVar3 != null) {
            Comparable comparable = comparator == f36281i ? (Comparable) k7 : null;
            while (true) {
                int iCompareTo = comparable != null ? comparable.compareTo(gVar3.f36309f) : comparator.compare(k7, gVar3.f36309f);
                if (iCompareTo == 0) {
                    return gVar3;
                }
                g<K, V> gVar4 = iCompareTo < 0 ? gVar3.f36305b : gVar3.f36306c;
                if (gVar4 == null) {
                    gVar = gVar3;
                    i7 = iCompareTo;
                    break;
                }
                gVar3 = gVar4;
            }
        } else {
            gVar = gVar3;
            i7 = 0;
        }
        if (!z7) {
            return null;
        }
        g<K, V> gVar5 = this.f36285c;
        if (gVar != null) {
            gVar2 = new g<>(gVar, k7, iQ, gVar5, gVar5.f36308e);
            if (i7 < 0) {
                gVar.f36305b = gVar2;
            } else {
                gVar.f36306c = gVar2;
            }
            j(gVar, true);
        } else {
            if (comparator == f36281i && !(k7 instanceof Comparable)) {
                throw new ClassCastException(k7.getClass().getName() + " is not Comparable");
            }
            gVar2 = new g<>(gVar, k7, iQ, gVar5, gVar5.f36308e);
            gVarArr[length] = gVar2;
        }
        int i8 = this.f36286d;
        this.f36286d = i8 + 1;
        if (i8 > this.f36288f) {
            c();
        }
        this.f36287e++;
        return gVar2;
    }

    g<K, V> g(Map.Entry<?, ?> entry) {
        g<K, V> gVarI = i(entry.getKey());
        if (gVarI == null || !e(gVarI.f36311h, entry.getValue())) {
            return null;
        }
        return gVarI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> gVarI = i(obj);
        if (gVarI != null) {
            return gVarI.f36311h;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    g<K, V> i(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return f(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    void k(g<K, V> gVar, boolean z7) {
        int i7;
        if (z7) {
            g<K, V> gVar2 = gVar.f36308e;
            gVar2.f36307d = gVar.f36307d;
            gVar.f36307d.f36308e = gVar2;
            gVar.f36308e = null;
            gVar.f36307d = null;
        }
        g<K, V> gVar3 = gVar.f36305b;
        g<K, V> gVar4 = gVar.f36306c;
        g<K, V> gVar5 = gVar.f36304a;
        int i8 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                n(gVar, gVar3);
                gVar.f36305b = null;
            } else if (gVar4 != null) {
                n(gVar, gVar4);
                gVar.f36306c = null;
            } else {
                n(gVar, null);
            }
            j(gVar5, false);
            this.f36286d--;
            this.f36287e++;
            return;
        }
        g<K, V> gVarB = gVar3.f36312i > gVar4.f36312i ? gVar3.b() : gVar4.a();
        k(gVarB, false);
        g<K, V> gVar6 = gVar.f36305b;
        if (gVar6 != null) {
            i7 = gVar6.f36312i;
            gVarB.f36305b = gVar6;
            gVar6.f36304a = gVarB;
            gVar.f36305b = null;
        } else {
            i7 = 0;
        }
        g<K, V> gVar7 = gVar.f36306c;
        if (gVar7 != null) {
            i8 = gVar7.f36312i;
            gVarB.f36306c = gVar7;
            gVar7.f36304a = gVarB;
            gVar.f36306c = null;
        }
        gVarB.f36312i = Math.max(i7, i8) + 1;
        n(gVar, gVarB);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        f<K, V>.e eVar = this.f36290h;
        if (eVar != null) {
            return eVar;
        }
        f<K, V>.e eVar2 = new e();
        this.f36290h = eVar2;
        return eVar2;
    }

    g<K, V> m(Object obj) {
        g<K, V> gVarI = i(obj);
        if (gVarI != null) {
            k(gVarI, true);
        }
        return gVarI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k7, V v7) {
        if (k7 == null) {
            throw new NullPointerException("key == null");
        }
        g<K, V> gVarF = f(k7, true);
        V v8 = gVarF.f36311h;
        gVarF.f36311h = v7;
        return v8;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> gVarM = m(obj);
        if (gVarM != null) {
            return gVarM.f36311h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f36286d;
    }

    f(Comparator<? super K> comparator) {
        this.f36286d = 0;
        this.f36287e = 0;
        this.f36283a = comparator == null ? f36281i : comparator;
        this.f36285c = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.f36284b = gVarArr;
        this.f36288f = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    static final class g<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g<K, V> f36304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g<K, V> f36305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g<K, V> f36306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        g<K, V> f36307d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g<K, V> f36308e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f36309f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f36310g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        V f36311h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f36312i;

        g() {
            this.f36309f = null;
            this.f36310g = -1;
            this.f36308e = this;
            this.f36307d = this;
        }

        public g<K, V> a() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f36305b; gVar2 != null; gVar2 = gVar2.f36305b) {
                gVar = gVar2;
            }
            return gVar;
        }

        public g<K, V> b() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.f36306c; gVar2 != null; gVar2 = gVar2.f36306c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k7 = this.f36309f;
            if (k7 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k7.equals(entry.getKey())) {
                return false;
            }
            V v7 = this.f36311h;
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
            return this.f36309f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f36311h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k7 = this.f36309f;
            int iHashCode = k7 == null ? 0 : k7.hashCode();
            V v7 = this.f36311h;
            return iHashCode ^ (v7 != null ? v7.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            V v8 = this.f36311h;
            this.f36311h = v7;
            return v8;
        }

        public String toString() {
            return this.f36309f + "=" + this.f36311h;
        }

        g(g<K, V> gVar, K k7, int i7, g<K, V> gVar2, g<K, V> gVar3) {
            this.f36304a = gVar;
            this.f36309f = k7;
            this.f36310g = i7;
            this.f36312i = 1;
            this.f36307d = gVar2;
            this.f36308e = gVar3;
            gVar3.f36307d = this;
            gVar2.f36308e = this;
        }
    }
}
