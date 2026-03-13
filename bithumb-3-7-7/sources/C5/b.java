package C5;

import kotlin.InterfaceC7318e0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5121a = new b("CLASS", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f5122b = new b("ANNOTATION_CLASS", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5123c = new b("TYPE_PARAMETER", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5124d = new b("PROPERTY", 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5125e = new b("FIELD", 4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f5126f = new b("LOCAL_VARIABLE", 5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f5127g = new b("VALUE_PARAMETER", 6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f5128h = new b("CONSTRUCTOR", 7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f5129i = new b("FUNCTION", 8);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f5130j = new b("PROPERTY_GETTER", 9);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f5131k = new b("PROPERTY_SETTER", 10);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f5132l = new b("TYPE", 11);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f5133m = new b("EXPRESSION", 12);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f5134n = new b("FILE", 13);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @InterfaceC7318e0(version = "1.1")
    public static final b f5135o = new b("TYPEALIAS", 14);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ b[] f5136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ kotlin.enums.a f5137q;

    static {
        b[] bVarArrA = a();
        f5136p = bVarArrA;
        f5137q = kotlin.enums.c.c(bVarArrA);
    }

    private b(String str, int i7) {
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{f5121a, f5122b, f5123c, f5124d, f5125e, f5126f, f5127g, f5128h, f5129i, f5130j, f5131k, f5132l, f5133m, f5134n, f5135o};
    }

    @NotNull
    public static kotlin.enums.a<b> b() {
        return f5137q;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f5136p.clone();
    }
}
