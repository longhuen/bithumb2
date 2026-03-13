package com.google.api;

import com.google.protobuf.C6619o0;

/* JADX INFO: renamed from: com.google.api.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC6526u implements C6619o0.c {
    CHANGE_TYPE_UNSPECIFIED(0),
    ADDED(1),
    REMOVED(2),
    MODIFIED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f101640g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f101641h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f101642i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f101643j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C6619o0.d<EnumC6526u> f101644k = new C6619o0.d<EnumC6526u>() { // from class: com.google.api.u.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC6526u findValueByNumber(int i7) {
            return EnumC6526u.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f101646a;

    /* JADX INFO: renamed from: com.google.api.u$b */
    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f101647a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return EnumC6526u.a(i7) != null;
        }
    }

    EnumC6526u(int i7) {
        this.f101646a = i7;
    }

    public static EnumC6526u a(int i7) {
        if (i7 == 0) {
            return CHANGE_TYPE_UNSPECIFIED;
        }
        if (i7 == 1) {
            return ADDED;
        }
        if (i7 == 2) {
            return REMOVED;
        }
        if (i7 != 3) {
            return null;
        }
        return MODIFIED;
    }

    public static C6619o0.d<EnumC6526u> b() {
        return f101644k;
    }

    public static C6619o0.e c() {
        return b.f101647a;
    }

    @Deprecated
    public static EnumC6526u d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f101646a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
