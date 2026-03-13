package com.google.zxing.client.result;

/* JADX INFO: loaded from: classes4.dex */
public final class H extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f103648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f103649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f103650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f103651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f103652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f103653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final char f103654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f103655j;

    public H(String str, String str2, String str3, String str4, String str5, String str6, int i7, char c7, String str7) {
        super(r.VIN);
        this.f103647b = str;
        this.f103648c = str2;
        this.f103649d = str3;
        this.f103650e = str4;
        this.f103651f = str5;
        this.f103652g = str6;
        this.f103653h = i7;
        this.f103654i = c7;
        this.f103655j = str7;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(50);
        sb.append(this.f103648c);
        sb.append(' ');
        sb.append(this.f103649d);
        sb.append(' ');
        sb.append(this.f103650e);
        sb.append('\n');
        String str = this.f103651f;
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        sb.append(this.f103653h);
        sb.append(' ');
        sb.append(this.f103654i);
        sb.append(' ');
        sb.append(this.f103655j);
        sb.append('\n');
        return sb.toString();
    }

    public String e() {
        return this.f103651f;
    }

    public int f() {
        return this.f103653h;
    }

    public char g() {
        return this.f103654i;
    }

    public String h() {
        return this.f103655j;
    }

    public String i() {
        return this.f103647b;
    }

    public String j() {
        return this.f103652g;
    }

    public String k() {
        return this.f103649d;
    }

    public String l() {
        return this.f103650e;
    }

    public String m() {
        return this.f103648c;
    }
}
