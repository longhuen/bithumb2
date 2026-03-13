package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13566d;

    public boolean a(int i7, int i8) {
        int i9;
        int i10 = this.f13563a;
        return i7 >= i10 && i7 < i10 + this.f13565c && i8 >= (i9 = this.f13564b) && i8 < i9 + this.f13566d;
    }

    public int b() {
        return (this.f13563a + this.f13565c) / 2;
    }

    public int c() {
        return (this.f13564b + this.f13566d) / 2;
    }

    void d(int i7, int i8) {
        this.f13563a -= i7;
        this.f13564b -= i8;
        this.f13565c += i7 * 2;
        this.f13566d += i8 * 2;
    }

    boolean e(l lVar) {
        int i7;
        int i8;
        int i9 = this.f13563a;
        int i10 = lVar.f13563a;
        return i9 >= i10 && i9 < i10 + lVar.f13565c && (i7 = this.f13564b) >= (i8 = lVar.f13564b) && i7 < i8 + lVar.f13566d;
    }

    public void f(int i7, int i8, int i9, int i10) {
        this.f13563a = i7;
        this.f13564b = i8;
        this.f13565c = i9;
        this.f13566d = i10;
    }
}
