package com.google.zxing.qrcode.decoder;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f104442a;

    i(boolean z7) {
        this.f104442a = z7;
    }

    public void a(p[] pVarArr) {
        if (!this.f104442a || pVarArr == null || pVarArr.length < 3) {
            return;
        }
        p pVar = pVarArr[0];
        pVarArr[0] = pVarArr[2];
        pVarArr[2] = pVar;
    }

    public boolean b() {
        return this.f104442a;
    }
}
