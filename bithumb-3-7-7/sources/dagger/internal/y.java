package dagger.internal;

import com.xshield.dc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class y<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f128929b = "Set contributions cannot be null";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<T> f128930a;

    private y(int estimatedSize) {
        this.f128930a = new ArrayList(estimatedSize);
    }

    public static <T> y<T> d(int estimatedSize) {
        return new y<>(estimatedSize);
    }

    public y<T> a(T t7) {
        this.f128930a.add((T) s.c(t7, dc.m992(-872448805)));
        return this;
    }

    public y<T> b(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            s.c(it.next(), dc.m992(-872448805));
        }
        this.f128930a.addAll(collection);
        return this;
    }

    public Set<T> c() {
        return this.f128930a.isEmpty() ? Collections.emptySet() : this.f128930a.size() == 1 ? Collections.singleton(this.f128930a.get(0)) : Collections.unmodifiableSet(new HashSet(this.f128930a));
    }
}
