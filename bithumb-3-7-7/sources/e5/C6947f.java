package e5;

/* JADX INFO: renamed from: e5.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C6947f {
    private C6947f() {
    }

    public static void a(boolean expression, String errorMessageTemplate, Object... args) {
        if (!expression) {
            throw new IllegalArgumentException(String.format(errorMessageTemplate, args));
        }
    }

    public static <T> T b(T reference) {
        reference.getClass();
        return reference;
    }

    public static <T> T c(T reference, String errorMessage) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException(errorMessage);
    }

    public static void d(boolean expression, String errorMessageTemplate, Object... args) {
        if (!expression) {
            throw new IllegalStateException(String.format(errorMessageTemplate, args));
        }
    }
}
