package org.spongycastle.crypto.params;

/* JADX INFO: loaded from: classes6.dex */
public class ECKeyParameters extends AsymmetricKeyParameter {
    ECDomainParameters params;

    protected ECKeyParameters(boolean z7, ECDomainParameters eCDomainParameters) {
        super(z7);
        this.params = eCDomainParameters;
    }

    public ECDomainParameters getParameters() {
        return this.params;
    }
}
