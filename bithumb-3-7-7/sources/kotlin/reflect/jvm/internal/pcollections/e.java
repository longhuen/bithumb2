package kotlin.reflect.jvm.internal.pcollections;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
final class e<K, V> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f144346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f144347b;

    public e(K k7, V v7) {
        this.f144346a = k7;
        this.f144347b = v7;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        K k7 = this.f144346a;
        if (k7 == null) {
            if (eVar.f144346a != null) {
                return false;
            }
        } else if (!k7.equals(eVar.f144346a)) {
            return false;
        }
        V v7 = this.f144347b;
        V v8 = eVar.f144347b;
        if (v7 == null) {
            if (v8 != null) {
                return false;
            }
        } else if (!v7.equals(v8)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        K k7 = this.f144346a;
        int iHashCode = k7 == null ? 0 : k7.hashCode();
        V v7 = this.f144347b;
        return iHashCode ^ (v7 != null ? v7.hashCode() : 0);
    }

    public String toString() {
        return this.f144346a + "=" + this.f144347b;
    }
}
