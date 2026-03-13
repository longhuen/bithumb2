package kotlin.reflect.jvm.internal.pcollections;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b<Object, Object> f144335c = new b<>(d.a(), 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d<a<e<K, V>>> f144336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f144337b;

    private b(d<a<e<K, V>>> dVar, int i7) {
        this.f144336a = dVar;
        this.f144337b = i7;
    }

    private static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[2];
        objArr[0] = "kotlin/reflect/jvm/internal/pcollections/HashPMap";
        if (i7 != 1) {
            objArr[1] = "empty";
        } else {
            objArr[1] = "minus";
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", objArr));
    }

    @NotNull
    public static <K, V> b<K, V> c() {
        b<K, V> bVar = (b<K, V>) f144335c;
        if (bVar == null) {
            a(0);
        }
        return bVar;
    }

    private a<e<K, V>> e(int i7) {
        a<e<K, V>> aVarB = this.f144336a.b(i7);
        return aVarB == null ? a.h() : aVarB;
    }

    private static <K, V> int f(a<e<K, V>> aVar, Object obj) {
        int i7 = 0;
        while (aVar != null && aVar.size() > 0) {
            if (aVar.f144331a.f144346a.equals(obj)) {
                return i7;
            }
            aVar = aVar.f144332b;
            i7++;
        }
        return -1;
    }

    public boolean b(Object obj) {
        return f(e(obj.hashCode()), obj) != -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V d(Object obj) {
        for (a aVarE = e(obj.hashCode()); aVarE != null && aVarE.size() > 0; aVarE = aVarE.f144332b) {
            e eVar = (e) aVarE.f144331a;
            if (eVar.f144346a.equals(obj)) {
                return eVar.f144347b;
            }
        }
        return null;
    }

    @NotNull
    public b<K, V> g(Object obj) {
        a<e<K, V>> aVarE = e(obj.hashCode());
        int iF = f(aVarE, obj);
        if (iF == -1) {
            return this;
        }
        a<e<K, V>> aVarJ = aVarE.j(iF);
        return aVarJ.size() == 0 ? new b<>(this.f144336a.c(obj.hashCode()), this.f144337b - 1) : new b<>(this.f144336a.d(obj.hashCode(), aVarJ), this.f144337b - 1);
    }

    @NotNull
    public b<K, V> h(K k7, V v7) {
        a<e<K, V>> aVarE = e(k7.hashCode());
        int size = aVarE.size();
        int iF = f(aVarE, k7);
        if (iF != -1) {
            aVarE = aVarE.j(iF);
        }
        a<e<K, V>> aVarO = aVarE.o(new e<>(k7, v7));
        return new b<>(this.f144336a.d(k7.hashCode(), aVarO), (this.f144337b - size) + aVarO.size());
    }

    public int i() {
        return this.f144337b;
    }
}
