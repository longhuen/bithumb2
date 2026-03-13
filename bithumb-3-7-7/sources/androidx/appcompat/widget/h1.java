package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class h1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f9684i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9685a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9686b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9687c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9688d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9689e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9690f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9691g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9692h = false;

    h1() {
    }

    public int a() {
        return this.f9691g ? this.f9685a : this.f9686b;
    }

    public int b() {
        return this.f9685a;
    }

    public int c() {
        return this.f9686b;
    }

    public int d() {
        return this.f9691g ? this.f9686b : this.f9685a;
    }

    public void e(int i7, int i8) {
        this.f9692h = false;
        if (i7 != Integer.MIN_VALUE) {
            this.f9689e = i7;
            this.f9685a = i7;
        }
        if (i8 != Integer.MIN_VALUE) {
            this.f9690f = i8;
            this.f9686b = i8;
        }
    }

    public void f(boolean z7) {
        if (z7 == this.f9691g) {
            return;
        }
        this.f9691g = z7;
        if (!this.f9692h) {
            this.f9685a = this.f9689e;
            this.f9686b = this.f9690f;
            return;
        }
        if (z7) {
            int i7 = this.f9688d;
            if (i7 == Integer.MIN_VALUE) {
                i7 = this.f9689e;
            }
            this.f9685a = i7;
            int i8 = this.f9687c;
            if (i8 == Integer.MIN_VALUE) {
                i8 = this.f9690f;
            }
            this.f9686b = i8;
            return;
        }
        int i9 = this.f9687c;
        if (i9 == Integer.MIN_VALUE) {
            i9 = this.f9689e;
        }
        this.f9685a = i9;
        int i10 = this.f9688d;
        if (i10 == Integer.MIN_VALUE) {
            i10 = this.f9690f;
        }
        this.f9686b = i10;
    }

    public void g(int i7, int i8) {
        this.f9687c = i7;
        this.f9688d = i8;
        this.f9692h = true;
        if (this.f9691g) {
            if (i8 != Integer.MIN_VALUE) {
                this.f9685a = i8;
            }
            if (i7 != Integer.MIN_VALUE) {
                this.f9686b = i7;
                return;
            }
            return;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f9685a = i7;
        }
        if (i8 != Integer.MIN_VALUE) {
            this.f9686b = i8;
        }
    }
}
