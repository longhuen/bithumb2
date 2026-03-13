package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.InterfaceC6382a;

/* JADX INFO: loaded from: classes4.dex */
final class a0 extends InterfaceC6382a.AbstractC0886a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f101006a;

    /* synthetic */ a0(long j7, int i7, Z z7) {
        this.f101006a = j7;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC6382a.AbstractC0886a
    final int a() {
        return 0;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC6382a.AbstractC0886a
    public final long b() {
        return this.f101006a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC6382a.AbstractC0886a) {
            InterfaceC6382a.AbstractC0886a abstractC0886a = (InterfaceC6382a.AbstractC0886a) obj;
            if (this.f101006a == abstractC0886a.b()) {
                abstractC0886a.a();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.f101006a;
        return (((int) (j7 ^ (j7 >>> 32))) ^ 1000003) * 1000003;
    }

    public final String toString() {
        return "PrepareIntegrityTokenRequest{cloudProjectNumber=" + this.f101006a + ", webViewRequestMode=0}";
    }
}
