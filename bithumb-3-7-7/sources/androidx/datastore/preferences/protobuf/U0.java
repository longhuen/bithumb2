package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;

/* JADX INFO: loaded from: classes.dex */
public enum U0 implements C1919n0.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f20672d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1919n0.d<U0> f20673e = new C1919n0.d<U0>() { // from class: androidx.datastore.preferences.protobuf.U0.a
        @Override // androidx.datastore.preferences.protobuf.C1919n0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public U0 findValueByNumber(int i7) {
            return U0.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20675a;

    private static final class b implements C1919n0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1919n0.e f20676a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1919n0.e
        public boolean isInRange(int i7) {
            return U0.a(i7) != null;
        }
    }

    U0(int i7) {
        this.f20675a = i7;
    }

    public static U0 a(int i7) {
        if (i7 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static C1919n0.d<U0> b() {
        return f20673e;
    }

    public static C1919n0.e c() {
        return b.f20676a;
    }

    @Deprecated
    public static U0 d(int i7) {
        return a(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f20675a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
