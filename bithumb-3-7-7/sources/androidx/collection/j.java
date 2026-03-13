package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<K, V> f11854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11861h;

    public j(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f11856c = i7;
        this.f11854a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int n(K k7, V v7) {
        int iP = p(k7, v7);
        if (iP >= 0) {
            return iP;
        }
        throw new IllegalStateException("Negative size: " + k7 + "=" + v7);
    }

    @P
    protected V a(@NonNull K k7) {
        return null;
    }

    public final synchronized int b() {
        return this.f11858e;
    }

    protected void c(boolean z7, @NonNull K k7, @NonNull V v7, @P V v8) {
    }

    public final void d() {
        r(-1);
    }

    public final synchronized int e() {
        return this.f11859f;
    }

    @P
    public final V f(@NonNull K k7) {
        V vPut;
        if (k7 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v7 = this.f11854a.get(k7);
                if (v7 != null) {
                    this.f11860g++;
                    return v7;
                }
                this.f11861h++;
                V vA = a(k7);
                if (vA == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f11858e++;
                        vPut = this.f11854a.put(k7, vA);
                        if (vPut != null) {
                            this.f11854a.put(k7, vPut);
                        } else {
                            this.f11855b += n(k7, vA);
                        }
                    } finally {
                    }
                }
                if (vPut != null) {
                    c(false, k7, vA, vPut);
                    return vPut;
                }
                r(this.f11856c);
                return vA;
            } finally {
            }
        }
    }

    public final synchronized int g() {
        return this.f11860g;
    }

    public final synchronized int h() {
        return this.f11856c;
    }

    public final synchronized int i() {
        return this.f11861h;
    }

    @P
    public final V j(@NonNull K k7, @NonNull V v7) {
        V vPut;
        if (k7 == null || v7 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f11857d++;
                this.f11855b += n(k7, v7);
                vPut = this.f11854a.put(k7, v7);
                if (vPut != null) {
                    this.f11855b -= n(k7, vPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vPut != null) {
            c(false, k7, vPut, v7);
        }
        r(this.f11856c);
        return vPut;
    }

    public final synchronized int k() {
        return this.f11857d;
    }

    @P
    public final V l(@NonNull K k7) {
        V vRemove;
        if (k7 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                vRemove = this.f11854a.remove(k7);
                if (vRemove != null) {
                    this.f11855b -= n(k7, vRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vRemove != null) {
            c(false, k7, vRemove, null);
        }
        return vRemove;
    }

    public void m(int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this) {
            this.f11856c = i7;
        }
        r(i7);
    }

    public final synchronized int o() {
        return this.f11855b;
    }

    protected int p(@NonNull K k7, @NonNull V v7) {
        return 1;
    }

    public final synchronized Map<K, V> q() {
        return new LinkedHashMap(this.f11854a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f11855b     // Catch: java.lang.Throwable -> L12
            if (r0 < 0) goto L55
            java.util.LinkedHashMap<K, V> r0 = r4.f11854a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r4.f11855b     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L55
            goto L14
        L12:
            r5 = move-exception
            goto L74
        L14:
            int r0 = r4.f11855b     // Catch: java.lang.Throwable -> L12
            if (r0 <= r5) goto L53
            java.util.LinkedHashMap<K, V> r0 = r4.f11854a     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L21
            goto L53
        L21:
            java.util.LinkedHashMap<K, V> r0 = r4.f11854a     // Catch: java.lang.Throwable -> L12
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L12
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L12
            java.util.LinkedHashMap<K, V> r2 = r4.f11854a     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f11855b     // Catch: java.lang.Throwable -> L12
            int r3 = r4.n(r1, r0)     // Catch: java.lang.Throwable -> L12
            int r2 = r2 - r3
            r4.f11855b = r2     // Catch: java.lang.Throwable -> L12
            int r2 = r4.f11859f     // Catch: java.lang.Throwable -> L12
            r3 = 1
            int r2 = r2 + r3
            r4.f11859f = r2     // Catch: java.lang.Throwable -> L12
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r4.c(r3, r1, r0, r2)
            goto L0
        L53:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            return
        L55:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r0.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L12
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L12
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L12
            throw r5     // Catch: java.lang.Throwable -> L12
        L74:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.j.r(int):void");
    }

    public final synchronized String toString() {
        int i7;
        int i8;
        try {
            i7 = this.f11860g;
            i8 = this.f11861h + i7;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f11856c), Integer.valueOf(this.f11860g), Integer.valueOf(this.f11861h), Integer.valueOf(i8 != 0 ? (i7 * 100) / i8 : 0));
    }
}
