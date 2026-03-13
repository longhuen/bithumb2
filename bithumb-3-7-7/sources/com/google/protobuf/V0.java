package com.google.protobuf;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum V0 implements C6619o0.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f102793d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6619o0.d<V0> f102794e = new C6619o0.d<V0>() { // from class: com.google.protobuf.V0.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public V0 findValueByNumber(int i7) {
            return V0.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f102796a;

    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f102797a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return V0.a(i7) != null;
        }
    }

    V0(int i7) {
        this.f102796a = i7;
    }

    public static V0 a(int i7) {
        if (i7 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static C6619o0.d<V0> b() {
        return f102794e;
    }

    public static C6619o0.e c() {
        return b.f102797a;
    }

    @Deprecated
    public static V0 d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f102796a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
