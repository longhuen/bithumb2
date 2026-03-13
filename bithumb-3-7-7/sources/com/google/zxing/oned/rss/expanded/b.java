package com.google.zxing.oned.rss.expanded;

import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f104167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.zxing.oned.rss.b f104168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.zxing.oned.rss.b f104169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.zxing.oned.rss.c f104170d;

    b(com.google.zxing.oned.rss.b bVar, com.google.zxing.oned.rss.b bVar2, com.google.zxing.oned.rss.c cVar, boolean z7) {
        this.f104168b = bVar;
        this.f104169c = bVar2;
        this.f104170d = cVar;
        this.f104167a = z7;
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static int e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    com.google.zxing.oned.rss.c b() {
        return this.f104170d;
    }

    com.google.zxing.oned.rss.b c() {
        return this.f104168b;
    }

    com.google.zxing.oned.rss.b d() {
        return this.f104169c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return a(this.f104168b, bVar.f104168b) && a(this.f104169c, bVar.f104169c) && a(this.f104170d, bVar.f104170d);
    }

    boolean f() {
        return this.f104167a;
    }

    public boolean g() {
        return this.f104169c == null;
    }

    public int hashCode() {
        return (e(this.f104168b) ^ e(this.f104169c)) ^ e(this.f104170d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f104168b);
        sb.append(" , ");
        sb.append(this.f104169c);
        sb.append(" : ");
        com.google.zxing.oned.rss.c cVar = this.f104170d;
        sb.append(cVar == null ? OPBioAuthKeyManager.f123414o : Integer.valueOf(cVar.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
