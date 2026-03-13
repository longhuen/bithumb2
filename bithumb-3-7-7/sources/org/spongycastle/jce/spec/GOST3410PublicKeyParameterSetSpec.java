package org.spongycastle.jce.spec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class GOST3410PublicKeyParameterSetSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f154459a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154460p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f154461q;

    public GOST3410PublicKeyParameterSetSpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f154460p = bigInteger;
        this.f154461q = bigInteger2;
        this.f154459a = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PublicKeyParameterSetSpec)) {
            return false;
        }
        GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec = (GOST3410PublicKeyParameterSetSpec) obj;
        return this.f154459a.equals(gOST3410PublicKeyParameterSetSpec.f154459a) && this.f154460p.equals(gOST3410PublicKeyParameterSetSpec.f154460p) && this.f154461q.equals(gOST3410PublicKeyParameterSetSpec.f154461q);
    }

    public BigInteger getA() {
        return this.f154459a;
    }

    public BigInteger getP() {
        return this.f154460p;
    }

    public BigInteger getQ() {
        return this.f154461q;
    }

    public int hashCode() {
        return (this.f154459a.hashCode() ^ this.f154460p.hashCode()) ^ this.f154461q.hashCode();
    }
}
