package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class SRP6GroupParameters {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private BigInteger f154393N;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f154394g;

    public SRP6GroupParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f154393N = bigInteger;
        this.f154394g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f154394g;
    }

    public BigInteger getN() {
        return this.f154393N;
    }
}
