package com.btckorea.bithumb.api.pushapi;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f49672b = new a("SUCCESS", 0, "00");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f49673c = new a("UUID_NULL", 1, "91");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f49674d = new a("DEVICE_VERSION_NULL", 2, "92");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f49675e = new a("DEVICE_MODEL_NULL", 3, "93");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f49676f = new a("APP_VERSION_NULL", 4, "94");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f49677g = new a("PUSH_TOKEN_NULL", 5, "95");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f49678h = new a("PLATFORMINVALID_PARAM", 6, "96");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f49679i = new a("ALARM_REGIST_LIMIT", 7, "97");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f49680j = new a("ALARM_REGIST_FAIL", 8, "98");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f49681k = new a("WRONG_ACCESS", 9, "99");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ a[] f49682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ kotlin.enums.a f49683m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f49684a;

    static {
        a[] aVarArrA = a();
        f49682l = aVarArrA;
        f49683m = kotlin.enums.c.c(aVarArrA);
    }

    private a(String str, int i7, String str2) {
        this.f49684a = str2;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f49672b, f49673c, f49674d, f49675e, f49676f, f49677g, f49678h, f49679i, f49680j, f49681k};
    }

    @NotNull
    public static kotlin.enums.a<a> b() {
        return f49683m;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f49682l.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f49684a;
    }
}
