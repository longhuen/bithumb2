package com.google.zxing.oned.rss;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f104151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f104152b;

    public b(int i7, int i8) {
        this.f104151a = i7;
        this.f104152b = i8;
    }

    public final int a() {
        return this.f104152b;
    }

    public final int b() {
        return this.f104151a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f104151a == bVar.f104151a && this.f104152b == bVar.f104152b;
    }

    public final int hashCode() {
        return this.f104151a ^ this.f104152b;
    }

    public final String toString() {
        return this.f104151a + "(" + this.f104152b + ')';
    }
}
