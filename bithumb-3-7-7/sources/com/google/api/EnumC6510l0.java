package com.google.api;

import com.google.protobuf.C6619o0;

/* JADX INFO: renamed from: com.google.api.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC6510l0 implements C6619o0.c {
    LAUNCH_STAGE_UNSPECIFIED(0),
    EARLY_ACCESS(1),
    ALPHA(2),
    BETA(3),
    GA(4),
    DEPRECATED(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f101598i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f101599j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f101600k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f101601l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f101602m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f101603n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final C6619o0.d<EnumC6510l0> f101604o = new C6619o0.d<EnumC6510l0>() { // from class: com.google.api.l0.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC6510l0 findValueByNumber(int i7) {
            return EnumC6510l0.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f101606a;

    /* JADX INFO: renamed from: com.google.api.l0$b */
    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f101607a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return EnumC6510l0.a(i7) != null;
        }
    }

    EnumC6510l0(int i7) {
        this.f101606a = i7;
    }

    public static EnumC6510l0 a(int i7) {
        if (i7 == 0) {
            return LAUNCH_STAGE_UNSPECIFIED;
        }
        if (i7 == 1) {
            return EARLY_ACCESS;
        }
        if (i7 == 2) {
            return ALPHA;
        }
        if (i7 == 3) {
            return BETA;
        }
        if (i7 == 4) {
            return GA;
        }
        if (i7 != 5) {
            return null;
        }
        return DEPRECATED;
    }

    public static C6619o0.d<EnumC6510l0> b() {
        return f101604o;
    }

    public static C6619o0.e c() {
        return b.f101607a;
    }

    @Deprecated
    public static EnumC6510l0 d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f101606a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
