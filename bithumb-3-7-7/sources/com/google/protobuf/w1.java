package com.google.protobuf;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum w1 implements C6619o0.c {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f103231e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f103232f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C6619o0.d<w1> f103233g = new C6619o0.d<w1>() { // from class: com.google.protobuf.w1.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w1 findValueByNumber(int i7) {
            return w1.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103235a;

    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f103236a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return w1.a(i7) != null;
        }
    }

    w1(int i7) {
        this.f103235a = i7;
    }

    public static w1 a(int i7) {
        if (i7 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i7 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    public static C6619o0.d<w1> b() {
        return f103233g;
    }

    public static C6619o0.e c() {
        return b.f103236a;
    }

    @Deprecated
    public static w1 d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f103235a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
