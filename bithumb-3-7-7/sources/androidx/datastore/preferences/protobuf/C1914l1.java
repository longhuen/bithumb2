package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1883b0;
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

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1914l1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<C1914l1<K, V>.e> f20941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f20942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile C1914l1<K, V>.g f20944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<K, V> f20945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile C1914l1<K, V>.c f20946g;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$a */
    static class a<FieldDescriptorType> extends C1914l1<FieldDescriptorType, Object> {
        a(int i7) {
            super(i7, null);
        }

        @Override // androidx.datastore.preferences.protobuf.C1914l1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((C1883b0.c) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.C1914l1
        public void u() {
            if (!t()) {
                for (int i7 = 0; i7 < o(); i7++) {
                    Map.Entry<FieldDescriptorType, Object> entryN = n(i7);
                    if (((C1883b0.c) entryN.getKey()).j()) {
                        entryN.setValue(Collections.unmodifiableList((List) entryN.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : q()) {
                    if (((C1883b0.c) entry.getKey()).j()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.u();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$c */
    private class c extends C1914l1<K, V>.g {
        private c() {
            super(C1914l1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.C1914l1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(C1914l1.this, null);
        }

        /* synthetic */ c(C1914l1 c1914l1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$d */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f20951a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f20952b = new b();

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$d$a */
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

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$d$b */
        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f20951a;
            }
        }

        private d() {
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f20952b;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$e */
    private class e implements Map.Entry<K, V>, Comparable<C1914l1<K, V>.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f20953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f20954b;

        e(C1914l1 c1914l1, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C1914l1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f20953a;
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
            return b(this.f20953a, entry.getKey()) && b(this.f20954b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f20954b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k7 = this.f20953a;
            int iHashCode = k7 == null ? 0 : k7.hashCode();
            V v7 = this.f20954b;
            return iHashCode ^ (v7 != null ? v7.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v7) {
            C1914l1.this.j();
            V v8 = this.f20954b;
            this.f20954b = v7;
            return v8;
        }

        public String toString() {
            return this.f20953a + "=" + this.f20954b;
        }

        e(K k7, V v7) {
            this.f20953a = k7;
            this.f20954b = v7;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$g */
    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            C1914l1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1914l1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = C1914l1.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(C1914l1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            C1914l1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1914l1.this.size();
        }

        /* synthetic */ g(C1914l1 c1914l1, a aVar) {
            this();
        }
    }

    /* synthetic */ C1914l1(int i7, a aVar) {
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
            java.util.List<androidx.datastore.preferences.protobuf.l1<K, V>$e> r0 = r4.f20941b
            int r0 = r0.size()
            int r1 = r0 + (-1)
            if (r1 < 0) goto L23
            java.util.List<androidx.datastore.preferences.protobuf.l1<K, V>$e> r2 = r4.f20941b
            java.lang.Object r2 = r2.get(r1)
            androidx.datastore.preferences.protobuf.l1$e r2 = (androidx.datastore.preferences.protobuf.C1914l1.e) r2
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
            java.util.List<androidx.datastore.preferences.protobuf.l1<K, V>$e> r3 = r4.f20941b
            java.lang.Object r3 = r3.get(r2)
            androidx.datastore.preferences.protobuf.l1$e r3 = (androidx.datastore.preferences.protobuf.C1914l1.e) r3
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1914l1.i(java.lang.Comparable):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.f20943d) {
            throw new UnsupportedOperationException();
        }
    }

    private void m() {
        j();
        if (!this.f20941b.isEmpty() || (this.f20941b instanceof ArrayList)) {
            return;
        }
        this.f20941b = new ArrayList(this.f20940a);
    }

    private SortedMap<K, V> s() {
        j();
        if (this.f20942c.isEmpty() && !(this.f20942c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f20942c = treeMap;
            this.f20945f = treeMap.descendingMap();
        }
        return (SortedMap) this.f20942c;
    }

    static <FieldDescriptorType extends C1883b0.c<FieldDescriptorType>> C1914l1<FieldDescriptorType, Object> v(int i7) {
        return new a(i7);
    }

    static <K extends Comparable<K>, V> C1914l1<K, V> w(int i7) {
        return new C1914l1<>(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V y(int i7) {
        j();
        V value = this.f20941b.remove(i7).getValue();
        if (!this.f20942c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = s().entrySet().iterator();
            this.f20941b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j();
        if (!this.f20941b.isEmpty()) {
            this.f20941b.clear();
        }
        if (this.f20942c.isEmpty()) {
            return;
        }
        this.f20942c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return i(comparable) >= 0 || this.f20942c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f20944e == null) {
            this.f20944e = new g(this, null);
        }
        return this.f20944e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1914l1)) {
            return super.equals(obj);
        }
        C1914l1 c1914l1 = (C1914l1) obj;
        int size = size();
        if (size != c1914l1.size()) {
            return false;
        }
        int iO = o();
        if (iO != c1914l1.o()) {
            return entrySet().equals(c1914l1.entrySet());
        }
        for (int i7 = 0; i7 < iO; i7++) {
            if (!n(i7).equals(c1914l1.n(i7))) {
                return false;
            }
        }
        if (iO != size) {
            return this.f20942c.equals(c1914l1.f20942c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int i7 = i(comparable);
        return i7 >= 0 ? this.f20941b.get(i7).getValue() : this.f20942c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iO = o();
        int iHashCode = 0;
        for (int i7 = 0; i7 < iO; i7++) {
            iHashCode += this.f20941b.get(i7).hashCode();
        }
        return p() > 0 ? iHashCode + this.f20942c.hashCode() : iHashCode;
    }

    Set<Map.Entry<K, V>> k() {
        if (this.f20946g == null) {
            this.f20946g = new c(this, null);
        }
        return this.f20946g;
    }

    public Map.Entry<K, V> n(int i7) {
        return this.f20941b.get(i7);
    }

    public int o() {
        return this.f20941b.size();
    }

    public int p() {
        return this.f20942c.size();
    }

    public Iterable<Map.Entry<K, V>> q() {
        return this.f20942c.isEmpty() ? d.b() : this.f20942c.entrySet();
    }

    Iterable<Map.Entry<K, V>> r() {
        return this.f20945f.isEmpty() ? d.b() : this.f20945f.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int i7 = i(comparable);
        if (i7 >= 0) {
            return y(i7);
        }
        if (this.f20942c.isEmpty()) {
            return null;
        }
        return this.f20942c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f20941b.size() + this.f20942c.size();
    }

    public boolean t() {
        return this.f20943d;
    }

    public void u() {
        if (this.f20943d) {
            return;
        }
        this.f20942c = this.f20942c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f20942c);
        this.f20945f = this.f20945f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f20945f);
        this.f20943d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public V put(K k7, V v7) {
        j();
        int i7 = i(k7);
        if (i7 >= 0) {
            return this.f20941b.get(i7).setValue(v7);
        }
        m();
        int i8 = -(i7 + 1);
        if (i8 >= this.f20940a) {
            return s().put(k7, v7);
        }
        int size = this.f20941b.size();
        int i9 = this.f20940a;
        if (size == i9) {
            C1914l1<K, V>.e eVarRemove = this.f20941b.remove(i9 - 1);
            s().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f20941b.add(i8, new e(k7, v7));
        return null;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$b */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f20948b;

        private b() {
            this.f20947a = C1914l1.this.f20941b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f20948b == null) {
                this.f20948b = C1914l1.this.f20945f.entrySet().iterator();
            }
            return this.f20948b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = C1914l1.this.f20941b;
            int i7 = this.f20947a - 1;
            this.f20947a = i7;
            return (Map.Entry) list.get(i7);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i7 = this.f20947a;
            return (i7 > 0 && i7 <= C1914l1.this.f20941b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(C1914l1 c1914l1, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$f */
    private class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f20957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f20958c;

        private f() {
            this.f20956a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f20958c == null) {
                this.f20958c = C1914l1.this.f20942c.entrySet().iterator();
            }
            return this.f20958c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f20957b = true;
            int i7 = this.f20956a + 1;
            this.f20956a = i7;
            return i7 < C1914l1.this.f20941b.size() ? (Map.Entry) C1914l1.this.f20941b.get(this.f20956a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f20956a + 1 >= C1914l1.this.f20941b.size()) {
                return !C1914l1.this.f20942c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f20957b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f20957b = false;
            C1914l1.this.j();
            if (this.f20956a >= C1914l1.this.f20941b.size()) {
                a().remove();
                return;
            }
            C1914l1 c1914l1 = C1914l1.this;
            int i7 = this.f20956a;
            this.f20956a = i7 - 1;
            c1914l1.y(i7);
        }

        /* synthetic */ f(C1914l1 c1914l1, a aVar) {
            this();
        }
    }

    private C1914l1(int i7) {
        this.f20940a = i7;
        this.f20941b = Collections.emptyList();
        this.f20942c = Collections.emptyMap();
        this.f20945f = Collections.emptyMap();
    }
}
