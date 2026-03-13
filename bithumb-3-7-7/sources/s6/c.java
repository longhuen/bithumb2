package s6;

import java.io.Serializable;
import java.util.Map;
import org.apache.commons.lang3.o;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c<L, R> implements Map.Entry<L, R>, Comparable<c<L, R>>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f157346a = 4954918890077093841L;

    public static <L, R> c<L, R> d(L l7, R r7) {
        return new a(l7, r7);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c<L, R> cVar) {
        return new org.apache.commons.lang3.builder.b().g(b(), cVar.b()).g(c(), cVar.c()).C();
    }

    public abstract L b();

    public abstract R c();

    public String e(String str) {
        return String.format(str, b(), c());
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
        return o.f(getKey(), entry.getKey()) && o.f(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final L getKey() {
        return b();
    }

    @Override // java.util.Map.Entry
    public R getValue() {
        return c();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(b());
        sb.append(',');
        sb.append(c());
        sb.append(')');
        return sb.toString();
    }
}
