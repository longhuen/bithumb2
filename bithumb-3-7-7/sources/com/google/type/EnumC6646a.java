package com.google.type;

import com.google.protobuf.C6619o0;

/* JADX INFO: renamed from: com.google.type.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC6646a implements C6619o0.c {
    CALENDAR_PERIOD_UNSPECIFIED(0),
    DAY(1),
    WEEK(2),
    FORTNIGHT(3),
    MONTH(4),
    QUARTER(5),
    HALF(6),
    YEAR(7),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f103378k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f103379l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f103380m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f103381n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f103382o = 4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f103383p = 5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f103384q = 6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f103385r = 7;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final C6619o0.d<EnumC6646a> f103386s = new C6619o0.d<EnumC6646a>() { // from class: com.google.type.a.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EnumC6646a findValueByNumber(int i7) {
            return EnumC6646a.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103388a;

    /* JADX INFO: renamed from: com.google.type.a$b */
    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f103389a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return EnumC6646a.a(i7) != null;
        }
    }

    EnumC6646a(int i7) {
        this.f103388a = i7;
    }

    public static EnumC6646a a(int i7) {
        switch (i7) {
            case 0:
                return CALENDAR_PERIOD_UNSPECIFIED;
            case 1:
                return DAY;
            case 2:
                return WEEK;
            case 3:
                return FORTNIGHT;
            case 4:
                return MONTH;
            case 5:
                return QUARTER;
            case 6:
                return HALF;
            case 7:
                return YEAR;
            default:
                return null;
        }
    }

    public static C6619o0.d<EnumC6646a> b() {
        return f103386s;
    }

    public static C6619o0.e c() {
        return b.f103389a;
    }

    @Deprecated
    public static EnumC6646a d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f103388a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
