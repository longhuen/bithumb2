package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f154350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f154351d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BigInteger f154352h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f154350c = bigInteger;
        this.f154351d = bigInteger2;
        this.f154352h = bigInteger3;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f154350c) && cramerShoupPublicKeyParameters.getD().equals(this.f154351d) && cramerShoupPublicKeyParameters.getH().equals(this.f154352h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f154350c;
    }

    public BigInteger getD() {
        return this.f154351d;
    }

    public BigInteger getH() {
        return this.f154352h;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((this.f154350c.hashCode() ^ this.f154351d.hashCode()) ^ this.f154352h.hashCode()) ^ super.hashCode();
    }
}
