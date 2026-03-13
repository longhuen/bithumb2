package f6;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: f6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC6965a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C1033a f130481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final EnumC6965a f130482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC6965a f130483c = new EnumC6965a("SPARSE_ARRAY", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC6965a f130484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC6965a f130485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumC6965a[] f130486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ kotlin.enums.a f130487g;

    /* JADX INFO: renamed from: f6.a$a, reason: collision with other inner class name */
    public static final class C1033a {
        public /* synthetic */ C1033a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EnumC6965a a() {
            return EnumC6965a.f130482b;
        }

        private C1033a() {
        }
    }

    static {
        EnumC6965a enumC6965a = new EnumC6965a("HASH_MAP", 1);
        f130484d = enumC6965a;
        f130485e = new EnumC6965a("NO_CACHE", 2);
        EnumC6965a[] enumC6965aArrA = a();
        f130486f = enumC6965aArrA;
        f130487g = kotlin.enums.c.c(enumC6965aArrA);
        f130481a = new C1033a(null);
        f130482b = enumC6965a;
    }

    private EnumC6965a(String str, int i7) {
    }

    private static final /* synthetic */ EnumC6965a[] a() {
        return new EnumC6965a[]{f130483c, f130484d, f130485e};
    }

    @NotNull
    public static kotlin.enums.a<EnumC6965a> c() {
        return f130487g;
    }

    public static EnumC6965a valueOf(String str) {
        return (EnumC6965a) Enum.valueOf(EnumC6965a.class, str);
    }

    public static EnumC6965a[] values() {
        return (EnumC6965a[]) f130486f.clone();
    }
}
