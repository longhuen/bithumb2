package org.spongycastle.crypto.params;

import java.math.BigInteger;
import org.spongycastle.math.ec.ECConstants;
import org.spongycastle.math.ec.ECCurve;
import org.spongycastle.math.ec.ECPoint;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class ECDomainParameters implements ECConstants {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ECPoint f154368G;
    private ECCurve curve;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BigInteger f154369h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BigInteger f154370n;
    private byte[] seed;

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger) {
        this(eCCurve, eCPoint, bigInteger, ECConstants.ONE, null);
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public ECPoint getG() {
        return this.f154368G;
    }

    public BigInteger getH() {
        return this.f154369h;
    }

    public BigInteger getN() {
        return this.f154370n;
    }

    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eCCurve, eCPoint, bigInteger, bigInteger2, null);
    }

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = eCCurve;
        this.f154368G = eCPoint.normalize();
        this.f154370n = bigInteger;
        this.f154369h = bigInteger2;
        this.seed = bArr;
    }
}
