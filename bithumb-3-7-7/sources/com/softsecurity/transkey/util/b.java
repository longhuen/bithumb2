package com.softsecurity.transkey.util;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f127309d = "Timer";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f127310e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f127311a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f127312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f127313c;

    private /* synthetic */ b() {
    }

    public static b a() {
        if (f127310e == null) {
            f127310e = new b();
        }
        return f127310e;
    }

    public void b() {
        if (this.f127311a == 0) {
            d.b(f127309d, f.a("kTkTkTkTkTkTkTkTkTkTkTkT"));
            this.f127313c = System.currentTimeMillis();
        }
        this.f127311a = System.currentTimeMillis();
    }

    public void c(String str) {
        this.f127312b = System.currentTimeMillis();
        String str2 = f127309d;
        StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.sha.b.a(")\u0007=\u0002lCjA"));
        sbInsert.append((this.f127312b - this.f127311a) / 1000.0d);
        sbInsert.append(f.a("wKuM2\u00003\u0010"));
        sbInsert.append(str);
        d.b(str2, sbInsert.toString());
        if (this.f127311a != 0) {
            this.f127311a = this.f127312b;
        }
        if (str.equals(com.softsecurity.transkey.sha.b.a("4\u0011+\u0004"))) {
            String str3 = f127309d;
            StringBuilder sbInsert2 = new StringBuilder().insert(0, f.a("D{D{D{D{D7\u000e#\u000brJtH"));
            sbInsert2.append((this.f127312b - this.f127313c) / 1000.0d);
            sbInsert2.append(com.softsecurity.transkey.sha.b.a("AjCl\u0004!\u00051MeMeMeMeM"));
            d.b(str3, sbInsert2.toString());
        }
    }
}
