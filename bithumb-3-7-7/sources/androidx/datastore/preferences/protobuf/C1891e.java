package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1891e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f20866a = a("libcore.io.Memory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f20867b;

    static {
        f20867b = a("org.robolectric.Robolectric") != null;
    }

    C1891e() {
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f20866a;
    }

    static boolean c() {
        return (f20866a == null || f20867b) ? false : true;
    }
}
