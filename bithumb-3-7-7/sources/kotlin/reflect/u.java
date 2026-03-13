package kotlin.reflect;

import kotlin.InterfaceC7318e0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.1")
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f144422a = new u("INVARIANT", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f144423b = new u("IN", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f144424c = new u("OUT", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ u[] f144425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kotlin.enums.a f144426e;

    static {
        u[] uVarArrA = a();
        f144425d = uVarArrA;
        f144426e = kotlin.enums.c.c(uVarArrA);
    }

    private u(String str, int i7) {
    }

    private static final /* synthetic */ u[] a() {
        return new u[]{f144422a, f144423b, f144424c};
    }

    @NotNull
    public static kotlin.enums.a<u> b() {
        return f144426e;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f144425d.clone();
    }
}
