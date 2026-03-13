package org.spongycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class GOST3410PublicKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f154462a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f154464q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f154465y;

    public GOST3410PublicKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f154465y = bigInteger;
        this.f154463p = bigInteger2;
        this.f154464q = bigInteger3;
        this.f154462a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f154462a;
    }

    public BigInteger getP() {
        return this.f154463p;
    }

    public BigInteger getQ() {
        return this.f154464q;
    }

    public BigInteger getY() {
        return this.f154465y;
    }
}
