package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes6.dex */
public class ElGamalParameters implements CipherParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f154373g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f154374l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154375p;

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ElGamalParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters = (ElGamalParameters) obj;
        return elGamalParameters.getP().equals(this.f154375p) && elGamalParameters.getG().equals(this.f154373g) && elGamalParameters.getL() == this.f154374l;
    }

    public BigInteger getG() {
        return this.f154373g;
    }

    public int getL() {
        return this.f154374l;
    }

    public BigInteger getP() {
        return this.f154375p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f154374l;
    }

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2, int i7) {
        this.f154373g = bigInteger2;
        this.f154375p = bigInteger;
        this.f154374l = i7;
    }
}
