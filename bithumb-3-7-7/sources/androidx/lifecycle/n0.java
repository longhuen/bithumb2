package androidx.lifecycle;

import androidx.annotation.NonNull;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.P
    private final Map<String, Object> f22566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    private final Set<Closeable> f22567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f22568c;

    public n0() {
        this.f22566a = new HashMap();
        this.f22567b = new LinkedHashSet();
        this.f22568c = false;
    }

    private static void s(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e7) {
                throw new RuntimeException(e7);
            }
        }
    }

    public void q(@NonNull Closeable closeable) {
        Set<Closeable> set = this.f22567b;
        if (set != null) {
            synchronized (set) {
                this.f22567b.add(closeable);
            }
        }
    }

    @androidx.annotation.L
    final void r() {
        this.f22568c = true;
        Map<String, Object> map = this.f22566a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator<Object> it = this.f22566a.values().iterator();
                    while (it.hasNext()) {
                        s(it.next());
                    }
                } finally {
                }
            }
        }
        Set<Closeable> set = this.f22567b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator<Closeable> it2 = this.f22567b.iterator();
                    while (it2.hasNext()) {
                        s(it2.next());
                    }
                } finally {
                }
            }
        }
        u();
    }

    <T> T t(String str) {
        T t7;
        Map<String, Object> map = this.f22566a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t7 = (T) this.f22566a.get(str);
        }
        return t7;
    }

    protected void u() {
    }

    <T> T v(String str, T t7) {
        Object obj;
        synchronized (this.f22566a) {
            try {
                obj = this.f22566a.get(str);
                if (obj == null) {
                    this.f22566a.put(str, t7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            t7 = (T) obj;
        }
        if (this.f22568c) {
            s(t7);
        }
        return t7;
    }

    public n0(@NonNull Closeable... closeableArr) {
        this.f22566a = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f22567b = linkedHashSet;
        this.f22568c = false;
        linkedHashSet.addAll(Arrays.asList(closeableArr));
    }
}
