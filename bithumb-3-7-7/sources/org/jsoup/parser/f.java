package org.jsoup.parser;

/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f151888c = new f(false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f151889d = new f(true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f151890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f151891b;

    public f(boolean z7, boolean z8) {
        this.f151890a = z7;
        this.f151891b = z8;
    }

    static String a(String str) {
        return org.jsoup.internal.d.a(str.trim());
    }

    public String b(String str) {
        String strTrim = str.trim();
        return !this.f151891b ? org.jsoup.internal.d.a(strTrim) : strTrim;
    }

    org.jsoup.nodes.b c(org.jsoup.nodes.b bVar) {
        if (bVar != null && !this.f151891b) {
            bVar.U();
        }
        return bVar;
    }

    public String d(String str) {
        String strTrim = str.trim();
        return !this.f151890a ? org.jsoup.internal.d.a(strTrim) : strTrim;
    }

    public boolean e() {
        return this.f151891b;
    }

    public boolean f() {
        return this.f151890a;
    }

    f(f fVar) {
        this(fVar.f151890a, fVar.f151891b);
    }
}
