package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f103749d;

    public z(String str, String str2, String str3) {
        super(r.TEL);
        this.f103747b = str;
        this.f103748c = str2;
        this.f103749d = str3;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(20);
        q.c(this.f103747b, sb);
        q.c(this.f103749d, sb);
        return sb.toString();
    }

    public String e() {
        return this.f103747b;
    }

    public String f() {
        return this.f103748c;
    }

    public String g() {
        return this.f103749d;
    }
}
