package org.spongycastle.pqc.jcajce.spec;

import java.security.spec.KeySpec;
import org.spongycastle.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class McEliecePublicKeySpec implements KeySpec {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GF2Matrix f154696g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f154697n;
    private String oid;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f154698t;

    public McEliecePublicKeySpec(String str, int i7, int i8, GF2Matrix gF2Matrix) {
        this.oid = str;
        this.f154697n = i7;
        this.f154698t = i8;
        this.f154696g = new GF2Matrix(gF2Matrix);
    }

    public GF2Matrix getG() {
        return this.f154696g;
    }

    public int getN() {
        return this.f154697n;
    }

    public String getOIDString() {
        return this.oid;
    }

    public int getT() {
        return this.f154698t;
    }

    public McEliecePublicKeySpec(String str, int i7, int i8, byte[] bArr) {
        this.oid = str;
        this.f154697n = i8;
        this.f154698t = i7;
        this.f154696g = new GF2Matrix(bArr);
    }
}
