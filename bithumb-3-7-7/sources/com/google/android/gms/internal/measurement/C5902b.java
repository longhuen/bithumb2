package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C5902b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f96008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f96009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f96010c;

    public C5902b(String str, long j7, Map map) {
        this.f96008a = str;
        this.f96009b = j7;
        HashMap map2 = new HashMap();
        this.f96010c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public final long a() {
        return this.f96009b;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C5902b clone() {
        return new C5902b(this.f96008a, this.f96009b, new HashMap(this.f96010c));
    }

    public final Object c(String str) {
        if (this.f96010c.containsKey(str)) {
            return this.f96010c.get(str);
        }
        return null;
    }

    public final String d() {
        return this.f96008a;
    }

    public final Map e() {
        return this.f96010c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5902b)) {
            return false;
        }
        C5902b c5902b = (C5902b) obj;
        if (this.f96009b == c5902b.f96009b && this.f96008a.equals(c5902b.f96008a)) {
            return this.f96010c.equals(c5902b.f96010c);
        }
        return false;
    }

    public final void f(String str) {
        this.f96008a = str;
    }

    public final void g(String str, Object obj) {
        if (obj == null) {
            this.f96010c.remove(str);
        } else {
            this.f96010c.put(str, obj);
        }
    }

    public final int hashCode() {
        int iHashCode = this.f96008a.hashCode() * 31;
        long j7 = this.f96009b;
        return ((iHashCode + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f96010c.hashCode();
    }

    public final String toString() {
        return "Event{name='" + this.f96008a + "', timestamp=" + this.f96009b + ", params=" + this.f96010c.toString() + "}";
    }
}
