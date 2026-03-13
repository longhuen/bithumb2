package com.squareup.otto;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f127375a = new a();

    static class a implements f {
        a() {
        }

        @Override // com.squareup.otto.f
        public Map<Class<?>, Set<d>> a(Object obj) {
            return com.squareup.otto.a.b(obj);
        }

        @Override // com.squareup.otto.f
        public Map<Class<?>, e> b(Object obj) {
            return com.squareup.otto.a.a(obj);
        }
    }

    Map<Class<?>, Set<d>> a(Object obj);

    Map<Class<?>, e> b(Object obj);
}
