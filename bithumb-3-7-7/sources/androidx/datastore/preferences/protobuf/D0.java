package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final B0 f20486a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final B0 f20487b = new C0();

    D0() {
    }

    static B0 a() {
        return f20486a;
    }

    static B0 b() {
        return f20487b;
    }

    private static B0 c() {
        try {
            return (B0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
