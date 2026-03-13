package org.spongycastle.pqc.crypto.mceliece;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.pqc.math.linearalgebra.PolynomialRingGF2;

/* JADX INFO: loaded from: classes6.dex */
public class McElieceParameters implements CipherParameters {
    public static final int DEFAULT_M = 11;
    public static final int DEFAULT_T = 50;
    private int fieldPoly;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f154612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f154613n;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f154614t;

    public McElieceParameters() {
        this(11, 50);
    }

    public int getFieldPoly() {
        return this.fieldPoly;
    }

    public int getM() {
        return this.f154612m;
    }

    public int getN() {
        return this.f154613n;
    }

    public int getT() {
        return this.f154614t;
    }

    public McElieceParameters(int i7) throws IllegalArgumentException {
        if (i7 < 1) {
            throw new IllegalArgumentException("key size must be positive");
        }
        this.f154612m = 0;
        this.f154613n = 1;
        while (true) {
            int i8 = this.f154613n;
            if (i8 >= i7) {
                int i9 = i8 >>> 1;
                this.f154614t = i9;
                int i10 = this.f154612m;
                this.f154614t = i9 / i10;
                this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(i10);
                return;
            }
            this.f154613n = i8 << 1;
            this.f154612m++;
        }
    }

    public McElieceParameters(int i7, int i8) throws IllegalArgumentException {
        if (i7 < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        if (i7 <= 32) {
            this.f154612m = i7;
            int i9 = 1 << i7;
            this.f154613n = i9;
            if (i8 < 0) {
                throw new IllegalArgumentException("t must be positive");
            }
            if (i8 <= i9) {
                this.f154614t = i8;
                this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(i7);
                return;
            }
            throw new IllegalArgumentException("t must be less than n = 2^m");
        }
        throw new IllegalArgumentException("m is too large");
    }

    public McElieceParameters(int i7, int i8, int i9) throws IllegalArgumentException {
        this.f154612m = i7;
        if (i7 < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        if (i7 <= 32) {
            int i10 = 1 << i7;
            this.f154613n = i10;
            this.f154614t = i8;
            if (i8 < 0) {
                throw new IllegalArgumentException("t must be positive");
            }
            if (i8 <= i10) {
                if (PolynomialRingGF2.degree(i9) == i7 && PolynomialRingGF2.isIrreducible(i9)) {
                    this.fieldPoly = i9;
                    return;
                }
                throw new IllegalArgumentException("polynomial is not a field polynomial for GF(2^m)");
            }
            throw new IllegalArgumentException("t must be less than n = 2^m");
        }
        throw new IllegalArgumentException(" m is too large");
    }
}
