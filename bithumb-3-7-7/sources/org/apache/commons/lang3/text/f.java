package org.apache.commons.lang3.text;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f<String> f151150a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f<String> f151151b;

    static class a<V> extends f<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<String, V> f151152c;

        a(Map<String, V> map) {
            this.f151152c = map;
        }

        @Override // org.apache.commons.lang3.text.f
        public String a(String str) {
            V v7;
            Map<String, V> map = this.f151152c;
            if (map == null || (v7 = map.get(str)) == null) {
                return null;
            }
            return v7.toString();
        }
    }

    static {
        f<String> aVar;
        try {
            aVar = new a<>(System.getProperties());
        } catch (SecurityException unused) {
            aVar = f151150a;
        }
        f151151b = aVar;
    }

    protected f() {
    }

    public static <V> f<V> b(Map<String, V> map) {
        return new a(map);
    }

    public static f<?> c() {
        return f151150a;
    }

    public static f<String> d() {
        return f151151b;
    }

    public abstract String a(String str);
}
