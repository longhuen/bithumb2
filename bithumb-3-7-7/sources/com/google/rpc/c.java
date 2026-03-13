package com.google.rpc;

import com.google.protobuf.C6619o0;

/* JADX INFO: loaded from: classes4.dex */
public enum c implements C6619o0.c {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    UNAUTHENTICATED(16),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int f103311A = 7;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f103312B = 16;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int f103313C = 8;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f103314D = 9;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f103315E = 10;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f103316F = 11;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f103317G = 12;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int f103318H = 13;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int f103319I = 14;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final int f103320J = 15;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final C6619o0.d<c> f103321K = new C6619o0.d<c>() { // from class: com.google.rpc.c.a
        @Override // com.google.protobuf.C6619o0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c findValueByNumber(int i7) {
            return c.a(i7);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f103341t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f103342u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f103343v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f103344w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f103345x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f103346y = 5;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f103347z = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103348a;

    private static final class b implements C6619o0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C6619o0.e f103349a = new b();

        private b() {
        }

        @Override // com.google.protobuf.C6619o0.e
        public boolean isInRange(int i7) {
            return c.a(i7) != null;
        }
    }

    c(int i7) {
        this.f103348a = i7;
    }

    public static c a(int i7) {
        switch (i7) {
            case 0:
                return OK;
            case 1:
                return CANCELLED;
            case 2:
                return UNKNOWN;
            case 3:
                return INVALID_ARGUMENT;
            case 4:
                return DEADLINE_EXCEEDED;
            case 5:
                return NOT_FOUND;
            case 6:
                return ALREADY_EXISTS;
            case 7:
                return PERMISSION_DENIED;
            case 8:
                return RESOURCE_EXHAUSTED;
            case 9:
                return FAILED_PRECONDITION;
            case 10:
                return ABORTED;
            case 11:
                return OUT_OF_RANGE;
            case 12:
                return UNIMPLEMENTED;
            case 13:
                return INTERNAL;
            case 14:
                return UNAVAILABLE;
            case 15:
                return DATA_LOSS;
            case 16:
                return UNAUTHENTICATED;
            default:
                return null;
        }
    }

    public static C6619o0.d<c> b() {
        return f103321K;
    }

    public static C6619o0.e c() {
        return b.f103349a;
    }

    @Deprecated
    public static c d(int i7) {
        return a(i7);
    }

    @Override // com.google.protobuf.C6619o0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f103348a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
