package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103737c;

    s(String str) {
        this(str, str);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f103736b;
    }

    public String e() {
        return this.f103737c;
    }

    public String f() {
        return this.f103736b;
    }

    s(String str, String str2) {
        super(r.PRODUCT);
        this.f103736b = str;
        this.f103737c = str2;
    }
}
