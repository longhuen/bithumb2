package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.InterfaceC6382a;

/* JADX INFO: loaded from: classes4.dex */
final class Y extends InterfaceC6382a.AbstractC0886a.AbstractC0887a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f101004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f101005b;

    Y() {
    }

    @Override // com.google.android.play.core.integrity.InterfaceC6382a.AbstractC0886a.AbstractC0887a
    public final InterfaceC6382a.AbstractC0886a a() {
        if (this.f101005b == 3) {
            return new a0(this.f101004a, 0, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f101005b & 1) == 0) {
            sb.append(" cloudProjectNumber");
        }
        if ((this.f101005b & 2) == 0) {
            sb.append(" webViewRequestMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.play.core.integrity.InterfaceC6382a.AbstractC0886a.AbstractC0887a
    public final InterfaceC6382a.AbstractC0886a.AbstractC0887a b(long j7) {
        this.f101004a = j7;
        this.f101005b = (byte) (this.f101005b | 1);
        return this;
    }

    public final InterfaceC6382a.AbstractC0886a.AbstractC0887a c(int i7) {
        this.f101005b = (byte) (this.f101005b | 2);
        return this;
    }
}
