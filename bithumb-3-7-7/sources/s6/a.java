package s6;

/* JADX INFO: loaded from: classes6.dex */
public final class a<L, R> extends c<L, R> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f157340d = 4954918890077093841L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f157341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R f157342c;

    public a(L l7, R r7) {
        this.f157341b = l7;
        this.f157342c = r7;
    }

    public static <L, R> a<L, R> f(L l7, R r7) {
        return new a<>(l7, r7);
    }

    @Override // s6.c
    public L b() {
        return this.f157341b;
    }

    @Override // s6.c
    public R c() {
        return this.f157342c;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r7) {
        throw new UnsupportedOperationException();
    }
}
