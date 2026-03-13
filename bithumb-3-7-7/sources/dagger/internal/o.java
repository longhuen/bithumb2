package dagger.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class o<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, V> f128920a;

    private o(int size) {
        this.f128920a = d.d(size);
    }

    public static <K, V> o<K, V> b(int size) {
        return new o<>(size);
    }

    public Map<K, V> a() {
        return this.f128920a.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f128920a);
    }

    public o<K, V> c(K key, V value) {
        this.f128920a.put(key, value);
        return this;
    }

    public o<K, V> d(Map<K, V> map) {
        this.f128920a.putAll(map);
        return this;
    }
}
