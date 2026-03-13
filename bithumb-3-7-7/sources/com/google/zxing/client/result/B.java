package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes4.dex */
public final class B extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103631c;

    public B(String str, String str2) {
        super(r.TEXT);
        this.f103630b = str;
        this.f103631c = str2;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f103630b;
    }

    public String e() {
        return this.f103631c;
    }

    public String f() {
        return this.f103630b;
    }
}
