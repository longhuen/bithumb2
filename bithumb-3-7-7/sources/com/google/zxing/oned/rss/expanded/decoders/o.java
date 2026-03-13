package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes4.dex */
final class o extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f104218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f104220d;

    o(int i7, String str) {
        super(i7);
        this.f104218b = str;
        this.f104220d = false;
        this.f104219c = 0;
    }

    String b() {
        return this.f104218b;
    }

    int c() {
        return this.f104219c;
    }

    boolean d() {
        return this.f104220d;
    }

    o(int i7, String str, int i8) {
        super(i7);
        this.f104220d = true;
        this.f104219c = i8;
        this.f104218b = str;
    }
}
