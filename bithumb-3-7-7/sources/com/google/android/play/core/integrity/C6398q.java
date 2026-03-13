package com.google.android.play.core.integrity;

import android.os.Build;
import androidx.annotation.InterfaceC1511k;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6398q extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f101051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    private final Long f101052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.P
    private final Object f101053c = null;

    /* synthetic */ C6398q(String str, Long l7, Object obj, C6397p c6397p) {
        this.f101051a = str;
        this.f101052b = l7;
    }

    @InterfaceC1511k(api = 23)
    private static boolean c() {
        return Build.VERSION.SDK_INT >= 23;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    @androidx.annotation.P
    public final Long a() {
        return this.f101052b;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String b() {
        return this.f101051a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.play.core.integrity.IntegrityTokenRequest
            r2 = 0
            if (r1 == 0) goto L24
            r1 = r6
            com.google.android.play.core.integrity.IntegrityTokenRequest r1 = (com.google.android.play.core.integrity.IntegrityTokenRequest) r1
            java.lang.String r3 = r5.f101051a
            java.lang.String r4 = r1.b()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            java.lang.Long r3 = r5.f101052b
            if (r3 != 0) goto L26
            java.lang.Long r1 = r1.a()
            if (r1 != 0) goto L24
        L22:
            r1 = 1
            goto L31
        L24:
            r1 = 0
            goto L31
        L26:
            java.lang.Long r1 = r1.a()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L24
            goto L22
        L31:
            boolean r3 = r6 instanceof com.google.android.play.core.integrity.C6398q
            if (r3 == 0) goto L44
            boolean r3 = c()
            if (r3 == 0) goto L44
            com.google.android.play.core.integrity.q r6 = (com.google.android.play.core.integrity.C6398q) r6
            if (r1 == 0) goto L42
            java.lang.Object r6 = r6.f101053c
            goto L45
        L42:
            r0 = 0
            goto L45
        L44:
            r0 = r1
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.integrity.C6398q.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode = this.f101051a.hashCode() ^ 1000003;
        Long l7 = this.f101052b;
        int iHashCode2 = (iHashCode * 1000003) ^ (l7 == null ? 0 : l7.hashCode());
        return c() ? iHashCode2 * 1000003 : iHashCode2;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f101051a + ", cloudProjectNumber=" + this.f101052b;
        if (c()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
