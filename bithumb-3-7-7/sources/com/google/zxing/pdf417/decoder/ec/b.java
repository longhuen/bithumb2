package com.google.zxing.pdf417.decoder.ec;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f104325f = new b(com.google.zxing.pdf417.a.f104255a, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f104326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f104327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f104328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f104329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f104330e;

    private b(int i7, int i8) {
        this.f104330e = i7;
        this.f104326a = new int[i7];
        this.f104327b = new int[i7];
        int i9 = 1;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f104326a[i10] = i9;
            i9 = (i9 * i8) % i7;
        }
        for (int i11 = 0; i11 < i7 - 1; i11++) {
            this.f104327b[this.f104326a[i11]] = i11;
        }
        this.f104328c = new c(this, new int[]{0});
        this.f104329d = new c(this, new int[]{1});
    }

    int a(int i7, int i8) {
        return (i7 + i8) % this.f104330e;
    }

    c b(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 == 0) {
            return this.f104328c;
        }
        int[] iArr = new int[i7 + 1];
        iArr[0] = i8;
        return new c(this, iArr);
    }

    int c(int i7) {
        return this.f104326a[i7];
    }

    c d() {
        return this.f104329d;
    }

    int e() {
        return this.f104330e;
    }

    c f() {
        return this.f104328c;
    }

    int g(int i7) {
        if (i7 != 0) {
            return this.f104326a[(this.f104330e - this.f104327b[i7]) - 1];
        }
        throw new ArithmeticException();
    }

    int h(int i7) {
        if (i7 != 0) {
            return this.f104327b[i7];
        }
        throw new IllegalArgumentException();
    }

    int i(int i7, int i8) {
        if (i7 == 0 || i8 == 0) {
            return 0;
        }
        int[] iArr = this.f104326a;
        int[] iArr2 = this.f104327b;
        return iArr[(iArr2[i7] + iArr2[i8]) % (this.f104330e - 1)];
    }

    int j(int i7, int i8) {
        int i9 = this.f104330e;
        return ((i7 + i9) - i8) % i9;
    }
}
