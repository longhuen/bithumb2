package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
class R5 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f95885a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f95888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile P5 f95889e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f95886b = Collections.emptyList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f95887c = Collections.emptyMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f95890f = Collections.emptyMap();

    private final int o(Comparable comparable) {
        int size = this.f95886b.size();
        int i7 = size - 1;
        int i8 = 0;
        if (i7 >= 0) {
            int iCompareTo = comparable.compareTo(((L5) this.f95886b.get(i7)).a());
            if (iCompareTo > 0) {
                return -(size + 1);
            }
            if (iCompareTo == 0) {
                return i7;
            }
        }
        while (i8 <= i7) {
            int i9 = (i8 + i7) / 2;
            int iCompareTo2 = comparable.compareTo(((L5) this.f95886b.get(i9)).a());
            if (iCompareTo2 < 0) {
                i7 = i9 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i9;
                }
                i8 = i9 + 1;
            }
        }
        return -(i8 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object p(int i7) {
        r();
        Object value = ((L5) this.f95886b.remove(i7)).getValue();
        if (!this.f95887c.isEmpty()) {
            Iterator it = q().entrySet().iterator();
            List list = this.f95886b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new L5(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return value;
    }

    private final SortedMap q() {
        r();
        if (this.f95887c.isEmpty() && !(this.f95887c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f95887c = treeMap;
            this.f95890f = treeMap.descendingMap();
        }
        return (SortedMap) this.f95887c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        if (this.f95888d) {
            throw new UnsupportedOperationException();
        }
    }

    public void c() {
        if (this.f95888d) {
            return;
        }
        this.f95887c = this.f95887c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f95887c);
        this.f95890f = this.f95890f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f95890f);
        this.f95888d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        r();
        if (!this.f95886b.isEmpty()) {
            this.f95886b.clear();
        }
        if (this.f95887c.isEmpty()) {
            return;
        }
        this.f95887c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return o(comparable) >= 0 || this.f95887c.containsKey(comparable);
    }

    public final int d() {
        return this.f95886b.size();
    }

    public final Iterable e() {
        return this.f95887c.isEmpty() ? J5.a() : this.f95887c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f95889e == null) {
            this.f95889e = new P5(this, null);
        }
        return this.f95889e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R5)) {
            return super.equals(obj);
        }
        R5 r52 = (R5) obj;
        int size = size();
        if (size != r52.size()) {
            return false;
        }
        int iD = d();
        if (iD != r52.d()) {
            return entrySet().equals(r52.entrySet());
        }
        for (int i7 = 0; i7 < iD; i7++) {
            if (!j(i7).equals(r52.j(i7))) {
                return false;
            }
        }
        if (iD != size) {
            return this.f95887c.equals(r52.f95887c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        r();
        int iO = o(comparable);
        if (iO >= 0) {
            return ((L5) this.f95886b.get(iO)).setValue(obj);
        }
        r();
        if (this.f95886b.isEmpty() && !(this.f95886b instanceof ArrayList)) {
            this.f95886b = new ArrayList(this.f95885a);
        }
        int i7 = -(iO + 1);
        if (i7 >= this.f95885a) {
            return q().put(comparable, obj);
        }
        int size = this.f95886b.size();
        int i8 = this.f95885a;
        if (size == i8) {
            L5 l52 = (L5) this.f95886b.remove(i8 - 1);
            q().put(l52.a(), l52.getValue());
        }
        this.f95886b.add(i7, new L5(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iO = o(comparable);
        return iO >= 0 ? ((L5) this.f95886b.get(iO)).getValue() : this.f95887c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iD = d();
        int iHashCode = 0;
        for (int i7 = 0; i7 < iD; i7++) {
            iHashCode += ((L5) this.f95886b.get(i7)).hashCode();
        }
        return this.f95887c.size() > 0 ? iHashCode + this.f95887c.hashCode() : iHashCode;
    }

    public final Map.Entry j(int i7) {
        return (Map.Entry) this.f95886b.get(i7);
    }

    public final boolean n() {
        return this.f95888d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        r();
        Comparable comparable = (Comparable) obj;
        int iO = o(comparable);
        if (iO >= 0) {
            return p(iO);
        }
        if (this.f95887c.isEmpty()) {
            return null;
        }
        return this.f95887c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f95886b.size() + this.f95887c.size();
    }
}
