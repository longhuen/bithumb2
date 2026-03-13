package org.spongycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class GOST3410PrivateKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f154455a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154456p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f154457q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f154458x;

    public GOST3410PrivateKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f154458x = bigInteger;
        this.f154456p = bigInteger2;
        this.f154457q = bigInteger3;
        this.f154455a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f154455a;
    }

    public BigInteger getP() {
        return this.f154456p;
    }

    public BigInteger getQ() {
        return this.f154457q;
    }

    public BigInteger getX() {
        return this.f154458x;
    }
}
