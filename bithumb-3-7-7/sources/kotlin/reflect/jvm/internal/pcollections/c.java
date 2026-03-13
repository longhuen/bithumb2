package kotlin.reflect.jvm.internal.pcollections;

/* JADX INFO: loaded from: classes5.dex */
final class c<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final c<Object> f144338f = new c<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f144339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f144340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c<V> f144341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c<V> f144342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f144343e;

    private c() {
        this.f144343e = 0;
        this.f144339a = 0L;
        this.f144340b = null;
        this.f144341c = null;
        this.f144342d = null;
    }

    private long b() {
        c<V> cVar = this.f144341c;
        return cVar.f144343e == 0 ? this.f144339a : cVar.b() + this.f144339a;
    }

    private static <V> c<V> e(long j7, V v7, c<V> cVar, c<V> cVar2) {
        int i7 = ((c) cVar).f144343e;
        int i8 = ((c) cVar2).f144343e;
        if (i7 + i8 > 1) {
            if (i7 >= i8 * 5) {
                c<V> cVar3 = ((c) cVar).f144341c;
                c<V> cVar4 = ((c) cVar).f144342d;
                if (((c) cVar4).f144343e < ((c) cVar3).f144343e * 2) {
                    long j8 = ((c) cVar).f144339a;
                    return new c<>(j8 + j7, ((c) cVar).f144340b, cVar3, new c(-j8, v7, cVar4.g(((c) cVar4).f144339a + j8), cVar2));
                }
                c<V> cVar5 = ((c) cVar4).f144341c;
                c<V> cVar6 = ((c) cVar4).f144342d;
                long j9 = ((c) cVar4).f144339a;
                long j10 = ((c) cVar).f144339a + j9 + j7;
                V v8 = ((c) cVar4).f144340b;
                c cVar7 = new c(-j9, ((c) cVar).f144340b, cVar3, cVar5.g(((c) cVar5).f144339a + j9));
                long j11 = ((c) cVar).f144339a;
                long j12 = ((c) cVar4).f144339a;
                return new c<>(j10, v8, cVar7, new c((-j11) - j12, v7, cVar6.g(((c) cVar6).f144339a + j12 + j11), cVar2));
            }
            if (i8 >= i7 * 5) {
                c<V> cVar8 = ((c) cVar2).f144341c;
                c<V> cVar9 = ((c) cVar2).f144342d;
                if (((c) cVar8).f144343e < ((c) cVar9).f144343e * 2) {
                    long j13 = ((c) cVar2).f144339a;
                    return new c<>(j13 + j7, ((c) cVar2).f144340b, new c(-j13, v7, cVar, cVar8.g(((c) cVar8).f144339a + j13)), cVar9);
                }
                c<V> cVar10 = ((c) cVar8).f144341c;
                c<V> cVar11 = ((c) cVar8).f144342d;
                long j14 = ((c) cVar8).f144339a;
                long j15 = ((c) cVar2).f144339a;
                long j16 = j14 + j15 + j7;
                V v9 = ((c) cVar8).f144340b;
                c cVar12 = new c((-j15) - j14, v7, cVar, cVar10.g(((c) cVar10).f144339a + j14 + j15));
                long j17 = ((c) cVar8).f144339a;
                return new c<>(j16, v9, cVar12, new c(-j17, ((c) cVar2).f144340b, cVar11.g(((c) cVar11).f144339a + j17), cVar9));
            }
        }
        return new c<>(j7, v7, cVar, cVar2);
    }

    private c<V> f(c<V> cVar, c<V> cVar2) {
        return (cVar == this.f144341c && cVar2 == this.f144342d) ? this : e(this.f144339a, this.f144340b, cVar, cVar2);
    }

    private c<V> g(long j7) {
        return (this.f144343e == 0 || j7 == this.f144339a) ? this : new c<>(j7, this.f144340b, this.f144341c, this.f144342d);
    }

    V a(long j7) {
        if (this.f144343e == 0) {
            return null;
        }
        long j8 = this.f144339a;
        return j7 < j8 ? this.f144341c.a(j7 - j8) : j7 > j8 ? this.f144342d.a(j7 - j8) : this.f144340b;
    }

    c<V> c(long j7) {
        if (this.f144343e == 0) {
            return this;
        }
        long j8 = this.f144339a;
        if (j7 < j8) {
            return f(this.f144341c.c(j7 - j8), this.f144342d);
        }
        if (j7 > j8) {
            return f(this.f144341c, this.f144342d.c(j7 - j8));
        }
        c<V> cVar = this.f144341c;
        if (cVar.f144343e == 0) {
            c<V> cVar2 = this.f144342d;
            return cVar2.g(cVar2.f144339a + j8);
        }
        c<V> cVar3 = this.f144342d;
        if (cVar3.f144343e == 0) {
            return cVar.g(cVar.f144339a + j8);
        }
        long jB = cVar3.b();
        long j9 = this.f144339a;
        long j10 = jB + j9;
        V vA = this.f144342d.a(j10 - j9);
        c<V> cVarC = this.f144342d.c(j10 - this.f144339a);
        c<V> cVarG = cVarC.g((cVarC.f144339a + this.f144339a) - j10);
        c<V> cVar4 = this.f144341c;
        return e(j10, vA, cVar4.g((cVar4.f144339a + this.f144339a) - j10), cVarG);
    }

    c<V> d(long j7, V v7) {
        if (this.f144343e == 0) {
            return new c<>(j7, v7, this, this);
        }
        long j8 = this.f144339a;
        return j7 < j8 ? f(this.f144341c.d(j7 - j8, v7), this.f144342d) : j7 > j8 ? f(this.f144341c, this.f144342d.d(j7 - j8, v7)) : v7 == this.f144340b ? this : new c<>(j7, v7, this.f144341c, this.f144342d);
    }

    private c(long j7, V v7, c<V> cVar, c<V> cVar2) {
        this.f144339a = j7;
        this.f144340b = v7;
        this.f144341c = cVar;
        this.f144342d = cVar2;
        this.f144343e = cVar.f144343e + 1 + cVar2.f144343e;
    }
}
