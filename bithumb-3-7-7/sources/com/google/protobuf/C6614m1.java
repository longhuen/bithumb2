package com.google.protobuf;

import com.google.protobuf.C6583c0;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
class C6614m1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<C6614m1<K, V>.e> f103067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f103068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f103069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile C6614m1<K, V>.g f103070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<K, V> f103071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile C6614m1<K, V>.c f103072g;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: com.google.protobuf.m1$a */
    static class a<FieldDescriptorType> extends C6614m1<FieldDescriptorType, Object> {
        a(int i7) {
            super(i7, null);
        }

        @Override // com.google.protobuf.C6614m1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((C6583c0.c) obj, obj2);
        }

        @Override // com.google.protobuf.C6614m1
        public void u() {
            if (!t()) {
                for (int i7 = 0; i7 < o(); i7++) {
                    Map.Entry<FieldDescriptorType, Object> entryN = n(i7);
                    if (((C6583c0.c) entryN.getKey()).j()) {
                        entryN.setValue(Collections.unmodifiableList((List) entryN.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : q()) {
                    if (((C6583c0.c) entry.getKey()).j()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.u();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.m1$c */
    private class c extends C6614m1<K, V>.g {
        private c() {
            super(C6614m1.this, null);
        }

        @Override // com.google.protobuf.C6614m1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C6614m1.this, null);
        }

        /* synthetic */ c(C6614m1 c6614m1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.m1$d */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f103077a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f103078b = new b();

        /* JADX INFO: renamed from: com.google.protobuf.m1$d$a */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.m1$d$b */
        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f103077a;
            }
        }

        private d() {
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f103078b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.m1$e */
    private class e implements Map.Entry<K, V>, Comparable<C6614m1<K, V>.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f103079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f103080b;

        e(C6614m1 c6614m1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C6614m1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f103079a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f103079a, entry.getKey()) && b(this.f103080b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f103080b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k7 = this.f103079a;
            int iHashCode = k7 == null ? 0 : k7.hashCode();
            V v7 = this.f103080b;
            return iHashCode ^ (v7 != null ? v7.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            C6614m1.this.j();
            V v8 = this.f103080b;
            this.f103080b = v7;
            return v8;
        }

        public String toString() {
            return this.f103079a + "=" + this.f103080b;
        }

        e(K k7, V v7) {
            this.f103079a = k7;
            this.f103080b = v7;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.m1$g */
    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C6614m1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C6614m1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C6614m1.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(C6614m1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C6614m1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C6614m1.this.size();
        }

        /* synthetic */ g(C6614m1 c6614m1, a aVar) {
            this();
        }
    }

    /* synthetic */ C6614m1(int i7, a aVar) {
        this(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int i(K r5) {
        /*
            r4 = this;
            java.util.List<com.google.protobuf.m1<K, V>$e> r0 = r4.f103067b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<com.google.protobuf.m1<K, V>$e> r2 = r4.f103067b
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.m1$e r2 = (com.google.protobuf.C6614m1.e) r2
            java.lang.Comparable r2 = r2.getKey()
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L20
            int r0 = r0 + 1
        L1e:
            int r5 = -r0
            return r5
        L20:
            if (r2 != 0) goto L23
            return r1
        L23:
            r0 = 0
        L24:
            if (r0 > r1) goto L47
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.util.List<com.google.protobuf.m1<K, V>$e> r3 = r4.f103067b
            java.lang.Object r3 = r3.get(r2)
            com.google.protobuf.m1$e r3 = (com.google.protobuf.C6614m1.e) r3
            java.lang.Comparable r3 = r3.getKey()
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L40
            int r2 = r2 + (-1)
            r1 = r2
            goto L24
        L40:
            if (r3 <= 0) goto L46
            int r2 = r2 + 1
            r0 = r2
            goto L24
        L46:
            return r2
        L47:
            int r0 = r0 + 1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C6614m1.i(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f103069d) {
            throw new UnsupportedOperationException();
        }
    }

    private void m() {
        j();
        if (!this.f103067b.isEmpty() || (this.f103067b instanceof ArrayList)) {
            return;
        }
        this.f103067b = new ArrayList(this.f103066a);
    }

    private SortedMap<K, V> s() {
        j();
        if (this.f103068c.isEmpty() && !(this.f103068c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f103068c = treeMap;
            this.f103071f = treeMap.descendingMap();
        }
        return (SortedMap) this.f103068c;
    }

    static <FieldDescriptorType extends C6583c0.c<FieldDescriptorType>> C6614m1<FieldDescriptorType, Object> v(int i7) {
        return new a(i7);
    }

    static <K extends Comparable<K>, V> C6614m1<K, V> w(int i7) {
        return new C6614m1<>(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V y(int i7) {
        j();
        V value = this.f103067b.remove(i7).getValue();
        if (!this.f103068c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = s().entrySet().iterator();
            this.f103067b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j();
        if (!this.f103067b.isEmpty()) {
            this.f103067b.clear();
        }
        if (this.f103068c.isEmpty()) {
            return;
        }
        this.f103068c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return i(comparable) >= 0 || this.f103068c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f103070e == null) {
            this.f103070e = new g(this, null);
        }
        return this.f103070e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6614m1)) {
            return super.equals(obj);
        }
        C6614m1 c6614m1 = (C6614m1) obj;
        int size = size();
        if (size != c6614m1.size()) {
            return false;
        }
        int iO = o();
        if (iO != c6614m1.o()) {
            return entrySet().equals(c6614m1.entrySet());
        }
        for (int i7 = 0; i7 < iO; i7++) {
            if (!n(i7).equals(c6614m1.n(i7))) {
                return false;
            }
        }
        if (iO != size) {
            return this.f103068c.equals(c6614m1.f103068c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int i7 = i(comparable);
        return i7 >= 0 ? this.f103067b.get(i7).getValue() : this.f103068c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iO = o();
        int iHashCode = 0;
        for (int i7 = 0; i7 < iO; i7++) {
            iHashCode += this.f103067b.get(i7).hashCode();
        }
        return p() > 0 ? iHashCode + this.f103068c.hashCode() : iHashCode;
    }

    Set<Map.Entry<K, V>> k() {
        if (this.f103072g == null) {
            this.f103072g = new c(this, null);
        }
        return this.f103072g;
    }

    public Map.Entry<K, V> n(int i7) {
        return this.f103067b.get(i7);
    }

    public int o() {
        return this.f103067b.size();
    }

    public int p() {
        return this.f103068c.size();
    }

    public Iterable<Map.Entry<K, V>> q() {
        return this.f103068c.isEmpty() ? d.b() : this.f103068c.entrySet();
    }

    Iterable<Map.Entry<K, V>> r() {
        return this.f103071f.isEmpty() ? d.b() : this.f103071f.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int i7 = i(comparable);
        if (i7 >= 0) {
            return y(i7);
        }
        if (this.f103068c.isEmpty()) {
            return null;
        }
        return this.f103068c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f103067b.size() + this.f103068c.size();
    }

    public boolean t() {
        return this.f103069d;
    }

    public void u() {
        if (this.f103069d) {
            return;
        }
        this.f103068c = this.f103068c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f103068c);
        this.f103071f = this.f103071f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f103071f);
        this.f103069d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public V put(K k7, V v7) {
        j();
        int i7 = i(k7);
        if (i7 >= 0) {
            return this.f103067b.get(i7).setValue(v7);
        }
        m();
        int i8 = -(i7 + 1);
        if (i8 >= this.f103066a) {
            return s().put(k7, v7);
        }
        int size = this.f103067b.size();
        int i9 = this.f103066a;
        if (size == i9) {
            C6614m1<K, V>.e eVarRemove = this.f103067b.remove(i9 - 1);
            s().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f103067b.add(i8, new e(k7, v7));
        return null;
    }

    /* JADX INFO: renamed from: com.google.protobuf.m1$b */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f103073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f103074b;

        private b() {
            this.f103073a = C6614m1.this.f103067b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f103074b == null) {
                this.f103074b = C6614m1.this.f103071f.entrySet().iterator();
            }
            return this.f103074b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = C6614m1.this.f103067b;
            int i7 = this.f103073a - 1;
            this.f103073a = i7;
            return (Map.Entry) list.get(i7);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i7 = this.f103073a;
            return (i7 > 0 && i7 <= C6614m1.this.f103067b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(C6614m1 c6614m1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.m1$f */
    private class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f103082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f103083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f103084c;

        private f() {
            this.f103082a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f103084c == null) {
                this.f103084c = C6614m1.this.f103068c.entrySet().iterator();
            }
            return this.f103084c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f103083b = true;
            int i7 = this.f103082a + 1;
            this.f103082a = i7;
            return i7 < C6614m1.this.f103067b.size() ? (Map.Entry) C6614m1.this.f103067b.get(this.f103082a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f103082a + 1 >= C6614m1.this.f103067b.size()) {
                return !C6614m1.this.f103068c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f103083b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f103083b = false;
            C6614m1.this.j();
            if (this.f103082a >= C6614m1.this.f103067b.size()) {
                a().remove();
                return;
            }
            C6614m1 c6614m1 = C6614m1.this;
            int i7 = this.f103082a;
            this.f103082a = i7 - 1;
            c6614m1.y(i7);
        }

        /* synthetic */ f(C6614m1 c6614m1, a aVar) {
            this();
        }
    }

    private C6614m1(int i7) {
        this.f103066a = i7;
        this.f103067b = Collections.emptyList();
        this.f103068c = Collections.emptyMap();
        this.f103071f = Collections.emptyMap();
    }
}
