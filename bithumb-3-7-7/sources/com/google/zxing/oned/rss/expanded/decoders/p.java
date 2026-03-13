package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: classes4.dex */
final class p extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f104221d = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f104222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104223c;

    p(int i7, int i8, int i9) throws FormatException {
        super(i7);
        if (i8 < 0 || i8 > 10 || i9 < 0 || i9 > 10) {
            throw FormatException.a();
        }
        this.f104222b = i8;
        this.f104223c = i9;
    }

    int b() {
        return this.f104222b;
    }

    int c() {
        return this.f104223c;
    }

    int d() {
        return (this.f104222b * 10) + this.f104223c;
    }

    boolean e() {
        return this.f104222b == 10 || this.f104223c == 10;
    }

    boolean f() {
        return this.f104222b == 10;
    }

    boolean g() {
        return this.f104223c == 10;
    }
}
