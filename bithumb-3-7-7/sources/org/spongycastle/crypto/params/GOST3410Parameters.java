package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes6.dex */
public class GOST3410Parameters implements CipherParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f154378a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f154380q;
    private GOST3410ValidationParameters validation;

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f154379p = bigInteger;
        this.f154380q = bigInteger2;
        this.f154378a = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410Parameters)) {
            return false;
        }
        GOST3410Parameters gOST3410Parameters = (GOST3410Parameters) obj;
        return gOST3410Parameters.getP().equals(this.f154379p) && gOST3410Parameters.getQ().equals(this.f154380q) && gOST3410Parameters.getA().equals(this.f154378a);
    }

    public BigInteger getA() {
        return this.f154378a;
    }

    public BigInteger getP() {
        return this.f154379p;
    }

    public BigInteger getQ() {
        return this.f154380q;
    }

    public GOST3410ValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (this.f154379p.hashCode() ^ this.f154380q.hashCode()) ^ this.f154378a.hashCode();
    }

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, GOST3410ValidationParameters gOST3410ValidationParameters) {
        this.f154378a = bigInteger3;
        this.f154379p = bigInteger;
        this.f154380q = bigInteger2;
        this.validation = gOST3410ValidationParameters;
    }
}
