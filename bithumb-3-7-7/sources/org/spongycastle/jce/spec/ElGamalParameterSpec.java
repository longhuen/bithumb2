package org.spongycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes6.dex */
public class ElGamalParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f154451g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BigInteger f154452p;

    public ElGamalParameterSpec(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f154452p = bigInteger;
        this.f154451g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f154451g;
    }

    public BigInteger getP() {
        return this.f154452p;
    }
}
