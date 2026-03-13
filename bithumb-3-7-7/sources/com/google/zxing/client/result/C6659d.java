package com.google.zxing.client.result;

/* JADX INFO: renamed from: com.google.zxing.client.result.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6659d extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f103662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f103663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f103664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f103665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f103666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f103667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String[] f103668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f103669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f103670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String[] f103671k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String[] f103672l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f103673m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f103674n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f103675o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String[] f103676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String[] f103677q;

    public C6659d(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, null, null, strArr2, strArr3, strArr4, strArr5, null, null, strArr6, strArr7, null, null, null, null, null);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(100);
        q.d(this.f103662b, sb);
        q.d(this.f103663c, sb);
        q.c(this.f103664d, sb);
        q.c(this.f103675o, sb);
        q.c(this.f103673m, sb);
        q.d(this.f103671k, sb);
        q.d(this.f103665e, sb);
        q.d(this.f103667g, sb);
        q.c(this.f103669i, sb);
        q.d(this.f103676p, sb);
        q.c(this.f103674n, sb);
        q.d(this.f103677q, sb);
        q.c(this.f103670j, sb);
        return sb.toString();
    }

    public String[] e() {
        return this.f103672l;
    }

    public String[] f() {
        return this.f103671k;
    }

    public String g() {
        return this.f103674n;
    }

    public String[] h() {
        return this.f103668h;
    }

    public String[] i() {
        return this.f103667g;
    }

    public String[] j() {
        return this.f103677q;
    }

    public String k() {
        return this.f103669i;
    }

    public String[] l() {
        return this.f103662b;
    }

    public String[] m() {
        return this.f103663c;
    }

    public String n() {
        return this.f103670j;
    }

    public String o() {
        return this.f103673m;
    }

    public String[] p() {
        return this.f103665e;
    }

    public String[] q() {
        return this.f103666f;
    }

    public String r() {
        return this.f103664d;
    }

    public String s() {
        return this.f103675o;
    }

    public String[] t() {
        return this.f103676p;
    }

    public C6659d(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(r.ADDRESSBOOK);
        this.f103662b = strArr;
        this.f103663c = strArr2;
        this.f103664d = str;
        this.f103665e = strArr3;
        this.f103666f = strArr4;
        this.f103667g = strArr5;
        this.f103668h = strArr6;
        this.f103669i = str2;
        this.f103670j = str3;
        this.f103671k = strArr7;
        this.f103672l = strArr8;
        this.f103673m = str4;
        this.f103674n = str5;
        this.f103675o = str6;
        this.f103676p = strArr9;
        this.f103677q = strArr10;
    }
}
