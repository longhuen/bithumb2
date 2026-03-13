package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2030f implements v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f26614f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f26615g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f26616h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f26617i = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f26618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f26619b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f26620c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f26621d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f26622e = null;

    public C2030f(@NonNull v vVar) {
        this.f26618a = vVar;
    }

    @Override // androidx.recyclerview.widget.v
    public void a(int i7, int i8) {
        int i9;
        if (this.f26619b == 1 && i7 >= (i9 = this.f26620c)) {
            int i10 = this.f26621d;
            if (i7 <= i9 + i10) {
                this.f26621d = i10 + i8;
                this.f26620c = Math.min(i7, i9);
                return;
            }
        }
        e();
        this.f26620c = i7;
        this.f26621d = i8;
        this.f26619b = 1;
    }

    @Override // androidx.recyclerview.widget.v
    public void b(int i7, int i8) {
        int i9;
        if (this.f26619b == 2 && (i9 = this.f26620c) >= i7 && i9 <= i7 + i8) {
            this.f26621d += i8;
            this.f26620c = i7;
        } else {
            e();
            this.f26620c = i7;
            this.f26621d = i8;
            this.f26619b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.v
    public void c(int i7, int i8, Object obj) {
        int i9;
        if (this.f26619b == 3) {
            int i10 = this.f26620c;
            int i11 = this.f26621d;
            if (i7 <= i10 + i11 && (i9 = i7 + i8) >= i10 && this.f26622e == obj) {
                this.f26620c = Math.min(i7, i10);
                this.f26621d = Math.max(i11 + i10, i9) - this.f26620c;
                return;
            }
        }
        e();
        this.f26620c = i7;
        this.f26621d = i8;
        this.f26622e = obj;
        this.f26619b = 3;
    }

    @Override // androidx.recyclerview.widget.v
    public void d(int i7, int i8) {
        e();
        this.f26618a.d(i7, i8);
    }

    public void e() {
        int i7 = this.f26619b;
        if (i7 == 0) {
            return;
        }
        if (i7 == 1) {
            this.f26618a.a(this.f26620c, this.f26621d);
        } else if (i7 == 2) {
            this.f26618a.b(this.f26620c, this.f26621d);
        } else if (i7 == 3) {
            this.f26618a.c(this.f26620c, this.f26621d, this.f26622e);
        }
        this.f26622e = null;
        this.f26619b = 0;
    }
}
