package org.apache.commons.lang3.concurrent;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public class j extends c<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, c<?>> f150994d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, c<?>> f150995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, Object> f150996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<String, ConcurrentException> f150997c;

        private c<?> a(String str) {
            c<?> cVar = this.f150995a.get(str);
            if (cVar != null) {
                return cVar;
            }
            throw new NoSuchElementException("No child initializer with name " + str);
        }

        public ConcurrentException b(String str) {
            a(str);
            return this.f150997c.get(str);
        }

        public c<?> c(String str) {
            return a(str);
        }

        public Object d(String str) {
            a(str);
            return this.f150996b.get(str);
        }

        public Set<String> e() {
            return Collections.unmodifiableSet(this.f150995a.keySet());
        }

        public boolean f(String str) {
            a(str);
            return this.f150997c.containsKey(str);
        }

        public boolean g() {
            return this.f150997c.isEmpty();
        }

        private b(Map<String, c<?>> map, Map<String, Object> map2, Map<String, ConcurrentException> map3) {
            this.f150995a = map;
            this.f150996b = map2;
            this.f150997c = map3;
        }
    }

    public j() {
        this.f150994d = new HashMap();
    }

    @Override // org.apache.commons.lang3.concurrent.c
    protected int f() {
        Iterator<c<?>> it = this.f150994d.values().iterator();
        int iF = 1;
        while (it.hasNext()) {
            iF += it.next().f();
        }
        return iF;
    }

    public void k(String str, c<?> cVar) {
        if (str == null) {
            throw new IllegalArgumentException("Name of child initializer must not be null!");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Child initializer must not be null!");
        }
        synchronized (this) {
            try {
                if (h()) {
                    throw new IllegalStateException("addInitializer() must not be called after start()!");
                }
                this.f150994d.put(str, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.lang3.concurrent.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b g() throws Exception {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.f150994d);
        }
        ExecutorService executorServiceC = c();
        for (c cVar : map.values()) {
            if (cVar.d() == null) {
                cVar.i(executorServiceC);
            }
            cVar.j();
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            try {
                map2.put(entry.getKey(), ((c) entry.getValue()).get());
            } catch (ConcurrentException e7) {
                map3.put(entry.getKey(), e7);
            }
        }
        return new b(map, map2, map3);
    }

    public j(ExecutorService executorService) {
        super(executorService);
        this.f150994d = new HashMap();
    }
}
