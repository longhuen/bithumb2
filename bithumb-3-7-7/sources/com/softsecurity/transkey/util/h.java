package com.softsecurity.transkey.util;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ h[] f127326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f127327d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f127328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f127329b;

    static {
        String str = "PATTERN";
        h hVar = new h(str, 0, 1, str);
        f127327d = hVar;
        f127326c = new h[]{hVar};
    }

    private /* synthetic */ h(String str, int i7, int i8, String str2) {
        this.f127329b = i8;
        this.f127328a = str2;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f127326c.clone();
    }

    public int a() {
        return this.f127329b;
    }

    public String c() {
        return this.f127328a;
    }
}
