package kotlin.reflect;

import kotlin.InterfaceC7318e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface n extends InterfaceC7423b {

    public static final class a {
        @InterfaceC7318e0(version = "1.1")
        public static /* synthetic */ void a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f144417a = new b("INSTANCE", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f144418b = new b("EXTENSION_RECEIVER", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f144419c = new b("VALUE", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ b[] f144420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ kotlin.enums.a f144421e;

        static {
            b[] bVarArrA = a();
            f144420d = bVarArrA;
            f144421e = kotlin.enums.c.c(bVarArrA);
        }

        private b(String str, int i7) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f144417a, f144418b, f144419c};
        }

        @NotNull
        public static kotlin.enums.a<b> b() {
            return f144421e;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f144420d.clone();
        }
    }

    boolean c();

    int getIndex();

    @Nullable
    String getName();

    @NotNull
    s getType();

    boolean u();

    @NotNull
    b v();
}
