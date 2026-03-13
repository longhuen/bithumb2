package org.spongycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class CramerShoupPrivateKeyParameters extends CramerShoupKeyParameters {
    private CramerShoupPublicKeyParameters pk;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private BigInteger f154345x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private BigInteger f154346x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private BigInteger f154347y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private BigInteger f154348y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BigInteger f154349z;

    public CramerShoupPrivateKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(true, cramerShoupParameters);
        this.f154345x1 = bigInteger;
        this.f154346x2 = bigInteger2;
        this.f154347y1 = bigInteger3;
        this.f154348y2 = bigInteger4;
        this.f154349z = bigInteger5;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPrivateKeyParameters)) {
            return false;
        }
        CramerShoupPrivateKeyParameters cramerShoupPrivateKeyParameters = (CramerShoupPrivateKeyParameters) obj;
        return cramerShoupPrivateKeyParameters.getX1().equals(this.f154345x1) && cramerShoupPrivateKeyParameters.getX2().equals(this.f154346x2) && cramerShoupPrivateKeyParameters.getY1().equals(this.f154347y1) && cramerShoupPrivateKeyParameters.getY2().equals(this.f154348y2) && cramerShoupPrivateKeyParameters.getZ().equals(this.f154349z) && super.equals(obj);
    }

    public CramerShoupPublicKeyParameters getPk() {
        return this.pk;
    }

    public BigInteger getX1() {
        return this.f154345x1;
    }

    public BigInteger getX2() {
        return this.f154346x2;
    }

    public BigInteger getY1() {
        return this.f154347y1;
    }

    public BigInteger getY2() {
        return this.f154348y2;
    }

    public BigInteger getZ() {
        return this.f154349z;
    }

    @Override // org.spongycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((((this.f154345x1.hashCode() ^ this.f154346x2.hashCode()) ^ this.f154347y1.hashCode()) ^ this.f154348y2.hashCode()) ^ this.f154349z.hashCode()) ^ super.hashCode();
    }

    public void setPk(CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters) {
        this.pk = cramerShoupPublicKeyParameters;
    }
}
