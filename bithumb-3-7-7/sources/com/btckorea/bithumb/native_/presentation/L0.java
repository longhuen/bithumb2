package com.btckorea.bithumb.native_.presentation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final L0 f63447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L0 f63448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final L0 f63449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final L0 f63450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final L0 f63451h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ L0[] f63455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ kotlin.enums.a f63456m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f63457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f63458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L0 f63446c = new L0("HOME", 0, 0, null, 2, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final L0 f63452i = new L0("WALLET_HISTORY", 6, 3, "history");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final L0 f63453j = new L0("MORE", 7, 4, null, 2, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final L0 f63454k = new L0("NOTHING", 8, -1, null, 2, null);

    static {
        int i7 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        f63447d = new L0("HOME_EXCHANGE", 1, 0, str, i7, defaultConstructorMarker);
        int i8 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str2 = null;
        f63448e = new L0("HOME_SMART_VIEW", 2, 0, str2, i8, defaultConstructorMarker2);
        f63449f = new L0("GOODS", 3, 1, str, i7, defaultConstructorMarker);
        f63450g = new L0("MYASSETS", 4, 2, str2, i8, defaultConstructorMarker2);
        f63451h = new L0("WALLET", 5, 3, str, i7, defaultConstructorMarker);
        L0[] l0ArrA = a();
        f63455l = l0ArrA;
        f63456m = kotlin.enums.c.c(l0ArrA);
    }

    private L0(String str, int i7, int i8, String str2) {
        this.f63457a = i8;
        this.f63458b = str2;
    }

    private static final /* synthetic */ L0[] a() {
        return new L0[]{f63446c, f63447d, f63448e, f63449f, f63450g, f63451h, f63452i, f63453j, f63454k};
    }

    @NotNull
    public static kotlin.enums.a<L0> c() {
        return f63456m;
    }

    public static L0 valueOf(String str) {
        return (L0) Enum.valueOf(L0.class, str);
    }

    public static L0[] values() {
        return (L0[]) f63455l.clone();
    }

    @NotNull
    public final String b() {
        return this.f63458b;
    }

    public final int d() {
        return this.f63457a;
    }

    /* synthetic */ L0(String str, int i7, int i8, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i7, i8, (i9 & 2) != 0 ? "" : str2);
    }
}
