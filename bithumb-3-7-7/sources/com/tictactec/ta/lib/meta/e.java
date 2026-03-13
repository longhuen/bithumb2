package com.tictactec.ta.lib.meta;

/* JADX INFO: loaded from: classes5.dex */
public class e extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f127482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f127483i;

    public e(int i7, double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4, double[] dArr5, double[] dArr6) throws IllegalArgumentException, NullPointerException {
        super(dArr, dArr2, dArr3, dArr4, dArr5, dArr6);
        k(i7);
    }

    private void k(int i7) {
        this.f127482h = i7;
        this.f127483i = 0;
        int i8 = (i7 & 1) != 0 ? 1 : 0;
        this.f127483i = i8;
        int i9 = i8 + ((i7 & 2) != 0 ? 1 : 0);
        this.f127483i = i9;
        int i10 = i9 + ((i7 & 4) != 0 ? 1 : 0);
        this.f127483i = i10;
        int i11 = i10 + ((i7 & 8) != 0 ? 1 : 0);
        this.f127483i = i11;
        int i12 = i11 + ((i7 & 16) != 0 ? 1 : 0);
        this.f127483i = i12;
        this.f127483i = i12 + ((i7 & 32) != 0 ? 1 : 0);
    }

    @Override // com.tictactec.ta.lib.meta.d
    public Object[] h() {
        Object[] objArr = new Object[this.f127483i];
        int i7 = 1;
        if ((this.f127482h & 1) != 0) {
            objArr[0] = e();
        } else {
            i7 = 0;
        }
        if ((this.f127482h & 2) != 0) {
            objArr[i7] = b();
            i7++;
        }
        if ((this.f127482h & 4) != 0) {
            objArr[i7] = d();
            i7++;
        }
        if ((this.f127482h & 8) != 0) {
            objArr[i7] = a();
            i7++;
        }
        if ((this.f127482h & 16) != 0) {
            objArr[i7] = g();
            i7++;
        }
        if ((this.f127482h & 32) != 0) {
            objArr[i7] = c();
        }
        return objArr;
    }

    public int i() {
        return this.f127483i;
    }

    public int j() {
        return this.f127482h;
    }

    public e(d dVar) {
        super(dVar.e(), dVar.b(), dVar.d(), dVar.a(), dVar.g(), dVar.c());
        k(this.f127482h);
    }
}
