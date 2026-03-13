package org.spongycastle.pqc.jcajce.spec;

import java.security.spec.KeySpec;
import org.spongycastle.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class McElieceCCA2PublicKeySpec implements KeySpec {
    private GF2Matrix matrixG;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f154689n;
    private String oid;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f154690t;

    public McElieceCCA2PublicKeySpec(String str, int i7, int i8, GF2Matrix gF2Matrix) {
        this.oid = str;
        this.f154689n = i7;
        this.f154690t = i8;
        this.matrixG = new GF2Matrix(gF2Matrix);
    }

    public GF2Matrix getMatrixG() {
        return this.matrixG;
    }

    public int getN() {
        return this.f154689n;
    }

    public String getOIDString() {
        return this.oid;
    }

    public int getT() {
        return this.f154690t;
    }

    public McElieceCCA2PublicKeySpec(String str, int i7, int i8, byte[] bArr) {
        this.oid = str;
        this.f154689n = i7;
        this.f154690t = i8;
        this.matrixG = new GF2Matrix(bArr);
    }
}
