package androidx.core.content;

/* JADX INFO: renamed from: androidx.core.content.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1630m implements androidx.core.util.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18062a;

    @Override // androidx.core.util.F
    public /* synthetic */ androidx.core.util.F a(androidx.core.util.F f7) {
        return androidx.core.util.E.a(this, f7);
    }

    @Override // androidx.core.util.F
    public /* synthetic */ androidx.core.util.F b(androidx.core.util.F f7) {
        return androidx.core.util.E.c(this, f7);
    }

    @Override // androidx.core.util.F
    public /* synthetic */ androidx.core.util.F negate() {
        return androidx.core.util.E.b(this);
    }

    @Override // androidx.core.util.F
    public final boolean test(Object obj) {
        return this.f18062a.equals((String) obj);
    }
}
