package com.google.zxing.common.reedsolomon;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f103832h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f103833i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f103834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f103835k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f103836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f103837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f103838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f103839o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f103840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f103841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f103842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f103843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f103844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f103845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f103846g;

    static {
        a aVar = new a(67, 64, 1);
        f103834j = aVar;
        f103835k = new a(19, 16, 1);
        f103836l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f103837m = aVar2;
        f103838n = aVar2;
        f103839o = aVar;
    }

    public a(int i7, int i8, int i9) {
        this.f103845f = i7;
        this.f103844e = i8;
        this.f103846g = i9;
        this.f103840a = new int[i8];
        this.f103841b = new int[i8];
        int i10 = 1;
        for (int i11 = 0; i11 < i8; i11++) {
            this.f103840a[i11] = i10;
            i10 <<= 1;
            if (i10 >= i8) {
                i10 = (i10 ^ i7) & (i8 - 1);
            }
        }
        for (int i12 = 0; i12 < i8 - 1; i12++) {
            this.f103841b[this.f103840a[i12]] = i12;
        }
        this.f103842c = new b(this, new int[]{0});
        this.f103843d = new b(this, new int[]{1});
    }

    static int a(int i7, int i8) {
        return i7 ^ i8;
    }

    b b(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 == 0) {
            return this.f103842c;
        }
        int[] iArr = new int[i7 + 1];
        iArr[0] = i8;
        return new b(this, iArr);
    }

    int c(int i7) {
        return this.f103840a[i7];
    }

    public int d() {
        return this.f103846g;
    }

    b e() {
        return this.f103843d;
    }

    public int f() {
        return this.f103844e;
    }

    b g() {
        return this.f103842c;
    }

    int h(int i7) {
        if (i7 != 0) {
            return this.f103840a[(this.f103844e - this.f103841b[i7]) - 1];
        }
        throw new ArithmeticException();
    }

    int i(int i7) {
        if (i7 != 0) {
            return this.f103841b[i7];
        }
        throw new IllegalArgumentException();
    }

    int j(int i7, int i8) {
        if (i7 == 0 || i8 == 0) {
            return 0;
        }
        int[] iArr = this.f103840a;
        int[] iArr2 = this.f103841b;
        return iArr[(iArr2[i7] + iArr2[i8]) % (this.f103844e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f103845f) + ',' + this.f103844e + ')';
    }
}
