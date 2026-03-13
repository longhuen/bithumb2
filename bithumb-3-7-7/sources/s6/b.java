package s6;

/* JADX INFO: loaded from: classes6.dex */
public class b<L, R> extends c<L, R> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f157343d = 4954918890077093841L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L f157344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public R f157345c;

    public b() {
    }

    public static <L, R> b<L, R> f(L l7, R r7) {
        return new b<>(l7, r7);
    }

    @Override // s6.c
    public L b() {
        return this.f157344b;
    }

    @Override // s6.c
    public R c() {
        return this.f157345c;
    }

    public void g(L l7) {
        this.f157344b = l7;
    }

    public void h(R r7) {
        this.f157345c = r7;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r7) {
        R rC = c();
        h(r7);
        return rC;
    }

    public b(L l7, R r7) {
        this.f157344b = l7;
        this.f157345c = r7;
    }
}
