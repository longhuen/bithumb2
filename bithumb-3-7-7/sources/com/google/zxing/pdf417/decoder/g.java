package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* JADX INFO: loaded from: classes4.dex */
class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f104338c = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f104339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f104340b;

    g(c cVar) {
        this.f104339a = new c(cVar);
        this.f104340b = new d[(cVar.f() - cVar.h()) + 1];
    }

    final c a() {
        return this.f104339a;
    }

    final d b(int i7) {
        return this.f104340b[e(i7)];
    }

    final d c(int i7) {
        d dVar;
        d dVar2;
        d dVarB = b(i7);
        if (dVarB != null) {
            return dVarB;
        }
        for (int i8 = 1; i8 < 5; i8++) {
            int iE = e(i7) - i8;
            if (iE >= 0 && (dVar2 = this.f104340b[iE]) != null) {
                return dVar2;
            }
            int iE2 = e(i7) + i8;
            d[] dVarArr = this.f104340b;
            if (iE2 < dVarArr.length && (dVar = dVarArr[iE2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    final d[] d() {
        return this.f104340b;
    }

    final int e(int i7) {
        return i7 - this.f104339a.h();
    }

    final void f(int i7, d dVar) {
        this.f104340b[e(i7)] = dVar;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        int i7 = 0;
        for (d dVar : this.f104340b) {
            if (dVar == null) {
                formatter.format("%3d:    |   %n", Integer.valueOf(i7));
                i7++;
            } else {
                formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i7), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                i7++;
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
