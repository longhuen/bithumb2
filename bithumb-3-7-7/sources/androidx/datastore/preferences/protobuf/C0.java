package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1947z0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class C0 implements B0 {
    C0() {
    }

    private static <K, V> int i(int i7, Object obj, Object obj2) {
        A0 a02 = (A0) obj;
        C1947z0 c1947z0 = (C1947z0) obj2;
        int iA = 0;
        if (a02.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : a02.entrySet()) {
            iA += c1947z0.a(i7, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> A0<K, V> j(Object obj, Object obj2) {
        A0<K, V> a0Q = (A0) obj;
        A0<K, V> a02 = (A0) obj2;
        if (!a02.isEmpty()) {
            if (!a0Q.n()) {
                a0Q = a0Q.q();
            }
            a0Q.p(a02);
        }
        return a0Q;
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public C1947z0.b<?, ?> b(Object obj) {
        return ((C1947z0) obj).d();
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public Map<?, ?> c(Object obj) {
        return (A0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public Object d(Object obj) {
        return A0.i().q();
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public Map<?, ?> e(Object obj) {
        return (A0) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public Object f(Object obj) {
        ((A0) obj).o();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public int g(int i7, Object obj, Object obj2) {
        return i(i7, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.B0
    public boolean h(Object obj) {
        return !((A0) obj).n();
    }
}
