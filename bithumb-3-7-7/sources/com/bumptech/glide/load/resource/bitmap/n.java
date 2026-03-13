package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f92339a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f92340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f92341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f92342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f92343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f92344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f92345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.bumptech.glide.load.h<n> f92346h;

    private static class a extends n {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public float b(int i7, int i8, int i9, int i10) {
            if (Math.min(i8 / i10, i7 / i9) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    private static class b extends n {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public g a(int i7, int i8, int i9, int i10) {
            return g.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public float b(int i7, int i8, int i9, int i10) {
            int iCeil = (int) Math.ceil(Math.max(i8 / i10, i7 / i9));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    private static class c extends n {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public float b(int i7, int i8, int i9, int i10) {
            return Math.min(1.0f, n.f92339a.b(i7, i8, i9, i10));
        }
    }

    private static class d extends n {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public float b(int i7, int i8, int i9, int i10) {
            return Math.max(i9 / i7, i10 / i8);
        }
    }

    private static class e extends n {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public float b(int i7, int i8, int i9, int i10) {
            return Math.min(i9 / i7, i10 / i8);
        }
    }

    private static class f extends n {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public g a(int i7, int i8, int i9, int i10) {
            return g.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.n
        public float b(int i7, int i8, int i9, int i10) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f92340b = dVar;
        f92341c = new a();
        f92342d = new b();
        f92343e = new c();
        f92344f = new f();
        f92345g = dVar;
        f92346h = com.bumptech.glide.load.h.g("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
    }

    public abstract g a(int i7, int i8, int i9, int i10);

    public abstract float b(int i7, int i8, int i9, int i10);
}
