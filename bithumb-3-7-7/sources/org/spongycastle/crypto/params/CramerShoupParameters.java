package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.Digest;

/* JADX INFO: loaded from: classes6.dex */
public class CramerShoupParameters implements CipherParameters {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Digest f154341H;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private BigInteger f154342g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private BigInteger f154343g2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154344p;

    public CramerShoupParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Digest digest) {
        this.f154344p = bigInteger;
        this.f154342g1 = bigInteger2;
        this.f154343g2 = bigInteger3;
        this.f154341H = digest;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        CramerShoupParameters cramerShoupParameters = (CramerShoupParameters) obj;
        return cramerShoupParameters.getP().equals(this.f154344p) && cramerShoupParameters.getG1().equals(this.f154342g1) && cramerShoupParameters.getG2().equals(this.f154343g2);
    }

    public BigInteger getG1() {
        return this.f154342g1;
    }

    public BigInteger getG2() {
        return this.f154343g2;
    }

    public Digest getH() {
        this.f154341H.reset();
        return this.f154341H;
    }

    public BigInteger getP() {
        return this.f154344p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG1().hashCode()) ^ getG2().hashCode();
    }
}
