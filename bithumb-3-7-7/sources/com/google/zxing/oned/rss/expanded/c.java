package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f104171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f104172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f104173c;

    c(List<b> list, int i7, boolean z7) {
        this.f104171a = new ArrayList(list);
        this.f104172b = i7;
        this.f104173c = z7;
    }

    List<b> a() {
        return this.f104171a;
    }

    int b() {
        return this.f104172b;
    }

    boolean c(List<b> list) {
        return this.f104171a.equals(list);
    }

    boolean d() {
        return this.f104173c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f104171a.equals(cVar.a()) && this.f104173c == cVar.f104173c;
    }

    public int hashCode() {
        return this.f104171a.hashCode() ^ Boolean.valueOf(this.f104173c).hashCode();
    }

    public String toString() {
        return "{ " + this.f104171a + " }";
    }
}
