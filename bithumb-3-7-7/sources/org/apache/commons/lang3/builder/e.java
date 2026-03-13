package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes6.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f150923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f150924b;

    public e(Object obj) {
        this.f150924b = System.identityHashCode(obj);
        this.f150923a = obj;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f150924b == eVar.f150924b && this.f150923a == eVar.f150923a;
    }

    public int hashCode() {
        return this.f150924b;
    }
}
