package com.google.zxing;

import f4.C6961a;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f104253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f104254b;

    public p(float f7, float f8) {
        this.f104253a = f7;
        this.f104254b = f8;
    }

    private static float a(p pVar, p pVar2, p pVar3) {
        float f7 = pVar2.f104253a;
        float f8 = pVar2.f104254b;
        return ((pVar3.f104253a - f7) * (pVar.f104254b - f8)) - ((pVar3.f104254b - f8) * (pVar.f104253a - f7));
    }

    public static float b(p pVar, p pVar2) {
        return C6961a.a(pVar.f104253a, pVar.f104254b, pVar2.f104253a, pVar2.f104254b);
    }

    public static void e(p[] pVarArr) {
        p pVar;
        p pVar2;
        p pVar3;
        float fB = b(pVarArr[0], pVarArr[1]);
        float fB2 = b(pVarArr[1], pVarArr[2]);
        float fB3 = b(pVarArr[0], pVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            pVar = pVarArr[0];
            pVar2 = pVarArr[1];
            pVar3 = pVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            pVar = pVarArr[2];
            pVar2 = pVarArr[0];
            pVar3 = pVarArr[1];
        } else {
            pVar = pVarArr[1];
            pVar2 = pVarArr[0];
            pVar3 = pVarArr[2];
        }
        if (a(pVar2, pVar, pVar3) < 0.0f) {
            p pVar4 = pVar3;
            pVar3 = pVar2;
            pVar2 = pVar4;
        }
        pVarArr[0] = pVar2;
        pVarArr[1] = pVar;
        pVarArr[2] = pVar3;
    }

    public final float c() {
        return this.f104253a;
    }

    public final float d() {
        return this.f104254b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f104253a == pVar.f104253a && this.f104254b == pVar.f104254b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f104253a) * 31) + Float.floatToIntBits(this.f104254b);
    }

    public final String toString() {
        return "(" + this.f104253a + ',' + this.f104254b + ')';
    }
}
