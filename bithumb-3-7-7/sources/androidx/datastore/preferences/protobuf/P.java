package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f20590a = "androidx.datastore.preferences.protobuf.ExtensionRegistry";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Class<?> f20591b = e();

    P() {
    }

    public static Q a() {
        if (f20591b != null) {
            try {
                return c("newInstance");
            } catch (Exception unused) {
            }
        }
        return new Q();
    }

    public static Q b() {
        if (f20591b != null) {
            try {
                return c("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return Q.f20655g;
    }

    private static final Q c(String str) throws Exception {
        return (Q) f20591b.getDeclaredMethod(str, null).invoke(null, null);
    }

    static boolean d(Q q7) {
        Class<?> cls = f20591b;
        return cls != null && cls.isAssignableFrom(q7.getClass());
    }

    static Class<?> e() {
        try {
            return Class.forName(f20590a);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
