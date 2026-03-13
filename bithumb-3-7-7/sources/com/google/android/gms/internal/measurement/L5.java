package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class L5 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f95742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f95743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ R5 f95744c;

    L5(R5 r52, Comparable comparable, Object obj) {
        this.f95744c = r52;
        this.f95742a = comparable;
        this.f95743b = obj;
    }

    private static final boolean b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f95742a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f95742a.compareTo(((L5) obj).f95742a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return b(this.f95742a, entry.getKey()) && b(this.f95743b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f95742a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f95743b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f95742a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f95743b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f95744c.r();
        Object obj2 = this.f95743b;
        this.f95743b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f95742a) + "=" + String.valueOf(this.f95743b);
    }
}
