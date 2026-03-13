package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class K2 extends AbstractC5960h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f95731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC6085v3 f95732b;

    K2(Context context, @y5.h InterfaceC6085v3 interfaceC6085v3) {
        this.f95731a = context;
        this.f95732b = interfaceC6085v3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5960h3
    final Context a() {
        return this.f95731a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5960h3
    @y5.h
    final InterfaceC6085v3 b() {
        return this.f95732b;
    }

    public final boolean equals(Object obj) {
        InterfaceC6085v3 interfaceC6085v3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5960h3) {
            AbstractC5960h3 abstractC5960h3 = (AbstractC5960h3) obj;
            if (this.f95731a.equals(abstractC5960h3.a()) && ((interfaceC6085v3 = this.f95732b) != null ? interfaceC6085v3.equals(abstractC5960h3.b()) : abstractC5960h3.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f95731a.hashCode() ^ 1000003;
        InterfaceC6085v3 interfaceC6085v3 = this.f95732b;
        return (iHashCode * 1000003) ^ (interfaceC6085v3 == null ? 0 : interfaceC6085v3.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f95731a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f95732b) + "}";
    }
}
