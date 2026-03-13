package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Q0 f20662a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Q0 f20663b = new R0();

    S0() {
    }

    static Q0 a() {
        return f20662a;
    }

    static Q0 b() {
        return f20663b;
    }

    private static Q0 c() {
        try {
            return (Q0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
