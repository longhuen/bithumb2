package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class NaccacheSternKeyParameters extends AsymmetricKeyParameter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f154388g;
    int lowerSigmaBound;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BigInteger f154389n;

    public NaccacheSternKeyParameters(boolean z7, BigInteger bigInteger, BigInteger bigInteger2, int i7) {
        super(z7);
        this.f154388g = bigInteger;
        this.f154389n = bigInteger2;
        this.lowerSigmaBound = i7;
    }

    public BigInteger getG() {
        return this.f154388g;
    }

    public int getLowerSigmaBound() {
        return this.lowerSigmaBound;
    }

    public BigInteger getModulus() {
        return this.f154389n;
    }
}
