package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes4.dex */
public final class J extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f103660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f103661e;

    public J(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(80);
        q.c(this.f103658b, sb);
        q.c(this.f103659c, sb);
        q.c(this.f103660d, sb);
        q.c(Boolean.toString(this.f103661e), sb);
        return sb.toString();
    }

    public String e() {
        return this.f103659c;
    }

    public String f() {
        return this.f103660d;
    }

    public String g() {
        return this.f103658b;
    }

    public boolean h() {
        return this.f103661e;
    }

    public J(String str, String str2, String str3, boolean z7) {
        super(r.WIFI);
        this.f103658b = str2;
        this.f103659c = str;
        this.f103660d = str3;
        this.f103661e = z7;
    }
}
