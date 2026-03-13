package org.spongycastle.crypto.agreement.srp;

import java.math.BigInteger;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes6.dex */
public class SRP6VerifierGenerator {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected BigInteger f154086N;
    protected Digest digest;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected BigInteger f154087g;

    public BigInteger generateVerifier(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.f154087g.modPow(SRP6Util.calculateX(this.digest, this.f154086N, bArr, bArr2, bArr3), this.f154086N);
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, Digest digest) {
        this.f154086N = bigInteger;
        this.f154087g = bigInteger2;
        this.digest = digest;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, Digest digest) {
        this.f154086N = sRP6GroupParameters.getN();
        this.f154087g = sRP6GroupParameters.getG();
        this.digest = digest;
    }
}
