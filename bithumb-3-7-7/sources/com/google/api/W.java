package com.google.api;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum W implements C6619o0.c {
    FIELD_BEHAVIOR_UNSPECIFIED(0),
    OPTIONAL(1),
    REQUIRED(2),
    OUTPUT_ONLY(3),
    INPUT_ONLY(4),
    IMMUTABLE(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f101520i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f101521j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f101522k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f101523l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f101524m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f101525n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final C6619o0.d<W> f101526o = new C6619o0.d<W>() { // from class: com.google.api.W.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public W findValueByNumber(int i7) {
            return W.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f101528a;

    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f101529a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return W.a(i7) != null;
        }
    }

    W(int i7) {
        this.f101528a = i7;
    }

    public static W a(int i7) {
        if (i7 == 0) {
            return FIELD_BEHAVIOR_UNSPECIFIED;
        }
        if (i7 == 1) {
            return OPTIONAL;
        }
        if (i7 == 2) {
            return REQUIRED;
        }
        if (i7 == 3) {
            return OUTPUT_ONLY;
        }
        if (i7 == 4) {
            return INPUT_ONLY;
        }
        if (i7 != 5) {
            return null;
        }
        return IMMUTABLE;
    }

    public static C6619o0.d<W> b() {
        return f101526o;
    }

    public static C6619o0.e c() {
        return b.f101529a;
    }

    @Deprecated
    public static W d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f101528a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
