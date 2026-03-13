package com.google.zxing.client.result;

import java.util.Map;

/* JADX INFO: renamed from: com.google.zxing.client.result.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6666k extends q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f103699q = "KG";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f103700r = "LB";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f103703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f103705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f103706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f103707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f103708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f103709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f103710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f103711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f103712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f103713n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f103714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<String, String> f103715p;

    public C6666k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(r.PRODUCT);
        this.f103701b = str;
        this.f103702c = str2;
        this.f103703d = str3;
        this.f103704e = str4;
        this.f103705f = str5;
        this.f103706g = str6;
        this.f103707h = str7;
        this.f103708i = str8;
        this.f103709j = str9;
        this.f103710k = str10;
        this.f103711l = str11;
        this.f103712m = str12;
        this.f103713n = str13;
        this.f103714o = str14;
        this.f103715p = map;
    }

    private static boolean e(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static int u(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return String.valueOf(this.f103701b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6666k)) {
            return false;
        }
        C6666k c6666k = (C6666k) obj;
        return e(this.f103702c, c6666k.f103702c) && e(this.f103703d, c6666k.f103703d) && e(this.f103704e, c6666k.f103704e) && e(this.f103705f, c6666k.f103705f) && e(this.f103707h, c6666k.f103707h) && e(this.f103708i, c6666k.f103708i) && e(this.f103709j, c6666k.f103709j) && e(this.f103710k, c6666k.f103710k) && e(this.f103711l, c6666k.f103711l) && e(this.f103712m, c6666k.f103712m) && e(this.f103713n, c6666k.f103713n) && e(this.f103714o, c6666k.f103714o) && e(this.f103715p, c6666k.f103715p);
    }

    public String f() {
        return this.f103707h;
    }

    public String g() {
        return this.f103708i;
    }

    public String h() {
        return this.f103704e;
    }

    public int hashCode() {
        return (((((((((((u(this.f103702c) ^ u(this.f103703d)) ^ u(this.f103704e)) ^ u(this.f103705f)) ^ u(this.f103707h)) ^ u(this.f103708i)) ^ u(this.f103709j)) ^ u(this.f103710k)) ^ u(this.f103711l)) ^ u(this.f103712m)) ^ u(this.f103713n)) ^ u(this.f103714o)) ^ u(this.f103715p);
    }

    public String i() {
        return this.f103706g;
    }

    public String j() {
        return this.f103712m;
    }

    public String k() {
        return this.f103714o;
    }

    public String l() {
        return this.f103713n;
    }

    public String m() {
        return this.f103702c;
    }

    public String n() {
        return this.f103705f;
    }

    public String o() {
        return this.f103701b;
    }

    public String p() {
        return this.f103703d;
    }

    public Map<String, String> q() {
        return this.f103715p;
    }

    public String r() {
        return this.f103709j;
    }

    public String s() {
        return this.f103711l;
    }

    public String t() {
        return this.f103710k;
    }
}
