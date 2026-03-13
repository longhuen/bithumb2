package com.google.type;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum l implements C6619o0.c {
    DAY_OF_WEEK_UNSPECIFIED(0),
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f103407k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f103408l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f103409m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f103410n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f103411o = 4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f103412p = 5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f103413q = 6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f103414r = 7;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final C6619o0.d<l> f103415s = new C6619o0.d<l>() { // from class: com.google.type.l.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l findValueByNumber(int i7) {
            return l.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103417a;

    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f103418a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return l.a(i7) != null;
        }
    }

    l(int i7) {
        this.f103417a = i7;
    }

    public static l a(int i7) {
        switch (i7) {
            case 0:
                return DAY_OF_WEEK_UNSPECIFIED;
            case 1:
                return MONDAY;
            case 2:
                return TUESDAY;
            case 3:
                return WEDNESDAY;
            case 4:
                return THURSDAY;
            case 5:
                return FRIDAY;
            case 6:
                return SATURDAY;
            case 7:
                return SUNDAY;
            default:
                return null;
        }
    }

    public static C6619o0.d<l> b() {
        return f103415s;
    }

    public static C6619o0.e c() {
        return b.f103418a;
    }

    @Deprecated
    public static l d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f103417a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
