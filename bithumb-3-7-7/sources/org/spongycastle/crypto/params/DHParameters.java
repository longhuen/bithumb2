package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes6.dex */
public class DHParameters implements CipherParameters {
    private static final int DEFAULT_MINIMUM_LENGTH = 160;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f154353g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BigInteger f154354j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f154355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f154356m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BigInteger f154358q;
    private DHValidationParameters validation;

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    private static int getDefaultMParam(int i7) {
        if (i7 != 0 && i7 < 160) {
            return i7;
        }
        return 160;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHParameters)) {
            return false;
        }
        DHParameters dHParameters = (DHParameters) obj;
        if (getQ() != null) {
            if (!getQ().equals(dHParameters.getQ())) {
                return false;
            }
        } else if (dHParameters.getQ() != null) {
            return false;
        }
        return dHParameters.getP().equals(this.f154357p) && dHParameters.getG().equals(this.f154353g);
    }

    public BigInteger getG() {
        return this.f154353g;
    }

    public BigInteger getJ() {
        return this.f154354j;
    }

    public int getL() {
        return this.f154355l;
    }

    public int getM() {
        return this.f154356m;
    }

    public BigInteger getP() {
        return this.f154357p;
    }

    public BigInteger getQ() {
        return this.f154358q;
    }

    public DHValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) ^ (getQ() != null ? getQ().hashCode() : 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i7) {
        this(bigInteger, bigInteger2, bigInteger3, getDefaultMParam(i7), i7, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i7, int i8) {
        this(bigInteger, bigInteger2, bigInteger3, i7, i8, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        this(bigInteger, bigInteger2, bigInteger3, 160, 0, bigInteger4, dHValidationParameters);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i7, int i8, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        if (i8 != 0) {
            if (i8 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i8 < i7) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        this.f154353g = bigInteger2;
        this.f154357p = bigInteger;
        this.f154358q = bigInteger3;
        this.f154356m = i7;
        this.f154355l = i8;
        this.f154354j = bigInteger4;
        this.validation = dHValidationParameters;
    }
}
