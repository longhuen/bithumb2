package com.google.zxing.client.result;

/* JADX INFO: renamed from: com.google.zxing.client.result.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6663h extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f103692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f103693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f103694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f103696f;

    C6663h(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(30);
        q.d(this.f103692b, sb);
        q.d(this.f103693c, sb);
        q.d(this.f103694d, sb);
        q.c(this.f103695e, sb);
        q.c(this.f103696f, sb);
        return sb.toString();
    }

    public String[] e() {
        return this.f103694d;
    }

    public String f() {
        return this.f103696f;
    }

    public String[] g() {
        return this.f103693c;
    }

    @Deprecated
    public String h() {
        String[] strArr = this.f103692b;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    @Deprecated
    public String i() {
        return androidx.core.net.c.f18556b;
    }

    public String j() {
        return this.f103695e;
    }

    public String[] k() {
        return this.f103692b;
    }

    C6663h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(r.EMAIL_ADDRESS);
        this.f103692b = strArr;
        this.f103693c = strArr2;
        this.f103694d = strArr3;
        this.f103695e = str;
        this.f103696f = str2;
    }
}
