package com.google.protobuf;

import com.google.protobuf.A0;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class D0 implements C0 {
    D0() {
    }

    private static <K, V> int i(int i7, Object obj, Object obj2) {
        B0 b02 = (B0) obj;
        A0 a02 = (A0) obj2;
        int iA = 0;
        if (b02.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : b02.entrySet()) {
            iA += a02.a(i7, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> B0<K, V> j(Object obj, Object obj2) {
        B0<K, V> b0Q = (B0) obj;
        B0<K, V> b02 = (B0) obj2;
        if (!b02.isEmpty()) {
            if (!b0Q.n()) {
                b0Q = b0Q.q();
            }
            b0Q.p(b02);
        }
        return b0Q;
    }

    @Override // com.google.protobuf.C0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.protobuf.C0
    public A0.b<?, ?> b(Object obj) {
        return ((A0) obj).d();
    }

    @Override // com.google.protobuf.C0
    public Map<?, ?> c(Object obj) {
        return (B0) obj;
    }

    @Override // com.google.protobuf.C0
    public Object d(Object obj) {
        return B0.i().q();
    }

    @Override // com.google.protobuf.C0
    public Map<?, ?> e(Object obj) {
        return (B0) obj;
    }

    @Override // com.google.protobuf.C0
    public Object f(Object obj) {
        ((B0) obj).o();
        return obj;
    }

    @Override // com.google.protobuf.C0
    public int g(int i7, Object obj, Object obj2) {
        return i(i7, obj, obj2);
    }

    @Override // com.google.protobuf.C0
    public boolean h(Object obj) {
        return !((B0) obj).n();
    }
}
