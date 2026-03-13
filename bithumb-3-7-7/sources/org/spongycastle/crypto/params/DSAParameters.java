package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes6.dex */
public class DSAParameters implements CipherParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f154363g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154364p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f154365q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f154363g = bigInteger3;
        this.f154364p = bigInteger;
        this.f154365q = bigInteger2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f154364p) && dSAParameters.getQ().equals(this.f154365q) && dSAParameters.getG().equals(this.f154363g);
    }

    public BigInteger getG() {
        return this.f154363g;
    }

    public BigInteger getP() {
        return this.f154364p;
    }

    public BigInteger getQ() {
        return this.f154365q;
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, DSAValidationParameters dSAValidationParameters) {
        this.f154363g = bigInteger3;
        this.f154364p = bigInteger;
        this.f154365q = bigInteger2;
        this.validation = dSAValidationParameters;
    }
}
