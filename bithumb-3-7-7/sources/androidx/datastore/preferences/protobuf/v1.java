package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;

/* JADX INFO: loaded from: classes.dex */
public enum v1 implements C1919n0.c {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f21115e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f21116f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C1919n0.d<v1> f21117g = new C1919n0.d<v1>() { // from class: androidx.datastore.preferences.protobuf.v1.a
        @Override // androidx.datastore.preferences.protobuf.C1919n0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v1 findValueByNumber(int i7) {
            return v1.a(i7);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21119a;

    private static final class b implements C1919n0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C1919n0.e f21120a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.C1919n0.e
        public boolean isInRange(int i7) {
            return v1.a(i7) != null;
        }
    }

    v1(int i7) {
        this.f21119a = i7;
    }

    public static v1 a(int i7) {
        if (i7 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i7 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    public static C1919n0.d<v1> b() {
        return f21117g;
    }

    public static C1919n0.e c() {
        return b.f21120a;
    }

    @Deprecated
    public static v1 d(int i7) {
        return a(i7);
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21119a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
