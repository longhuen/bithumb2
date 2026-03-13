package org.spongycastle.crypto.params;

import org.spongycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes6.dex */
public class ECPublicKeyParameters extends ECKeyParameters {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    ECPoint f154372Q;

    public ECPublicKeyParameters(ECPoint eCPoint, ECDomainParameters eCDomainParameters) {
        super(false, eCDomainParameters);
        this.f154372Q = eCPoint.normalize();
    }

    public ECPoint getQ() {
        return this.f154372Q;
    }
}
