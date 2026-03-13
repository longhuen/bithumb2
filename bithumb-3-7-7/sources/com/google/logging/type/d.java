package com.google.logging.type;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum d implements C6619o0.c {
    DEFAULT(0),
    DEBUG(100),
    INFO(200),
    NOTICE(300),
    WARNING(400),
    ERROR(500),
    CRITICAL(600),
    ALERT(700),
    EMERGENCY(f102446t),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f102438l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f102439m = 100;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f102440n = 200;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f102441o = 300;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f102442p = 400;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f102443q = 500;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f102444r = 600;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f102445s = 700;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f102446t = 800;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final C6619o0.d<d> f102447u = new C6619o0.d<d>() { // from class: com.google.logging.type.d.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d findValueByNumber(int i7) {
            return d.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f102449a;

    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f102450a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return d.a(i7) != null;
        }
    }

    d(int i7) {
        this.f102449a = i7;
    }

    public static d a(int i7) {
        if (i7 == 0) {
            return DEFAULT;
        }
        if (i7 == 100) {
            return DEBUG;
        }
        if (i7 == 200) {
            return INFO;
        }
        if (i7 == 300) {
            return NOTICE;
        }
        if (i7 == 400) {
            return WARNING;
        }
        if (i7 == 500) {
            return ERROR;
        }
        if (i7 == 600) {
            return CRITICAL;
        }
        if (i7 == 700) {
            return ALERT;
        }
        if (i7 != 800) {
            return null;
        }
        return EMERGENCY;
    }

    public static C6619o0.d<d> b() {
        return f102447u;
    }

    public static C6619o0.e c() {
        return b.f102450a;
    }

    @Deprecated
    public static d d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f102449a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
