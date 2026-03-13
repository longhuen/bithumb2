package org.spongycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.CryptoException;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes6.dex */
public class SRP6Server {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected BigInteger f154076A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected BigInteger f154077B;
    protected BigInteger Key;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    protected BigInteger f154078M1;

    /* JADX INFO: renamed from: M2, reason: collision with root package name */
    protected BigInteger f154079M2;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected BigInteger f154080N;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected BigInteger f154081S;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected BigInteger f154082b;
    protected Digest digest;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected BigInteger f154083g;
    protected SecureRandom random;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected BigInteger f154084u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected BigInteger f154085v;

    private BigInteger calculateS() {
        return this.f154085v.modPow(this.f154084u, this.f154080N).multiply(this.f154076A).mod(this.f154080N).modPow(this.f154082b, this.f154080N);
    }

    public BigInteger calculateSecret(BigInteger bigInteger) throws CryptoException {
        BigInteger bigIntegerValidatePublicValue = SRP6Util.validatePublicValue(this.f154080N, bigInteger);
        this.f154076A = bigIntegerValidatePublicValue;
        this.f154084u = SRP6Util.calculateU(this.digest, this.f154080N, bigIntegerValidatePublicValue, this.f154077B);
        BigInteger bigIntegerCalculateS = calculateS();
        this.f154081S = bigIntegerCalculateS;
        return bigIntegerCalculateS;
    }

    public BigInteger calculateServerEvidenceMessage() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f154076A;
        if (bigInteger3 == null || (bigInteger = this.f154078M1) == null || (bigInteger2 = this.f154081S) == null) {
            throw new CryptoException("Impossible to compute M2: some data are missing from the previous operations (A,M1,S)");
        }
        BigInteger bigIntegerCalculateM2 = SRP6Util.calculateM2(this.digest, this.f154080N, bigInteger3, bigInteger, bigInteger2);
        this.f154079M2 = bigIntegerCalculateM2;
        return bigIntegerCalculateM2;
    }

    public BigInteger calculateSessionKey() throws CryptoException {
        BigInteger bigInteger = this.f154081S;
        if (bigInteger == null || this.f154078M1 == null || this.f154079M2 == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger bigIntegerCalculateKey = SRP6Util.calculateKey(this.digest, this.f154080N, bigInteger);
        this.Key = bigIntegerCalculateKey;
        return bigIntegerCalculateKey;
    }

    public BigInteger generateServerCredentials() {
        BigInteger bigIntegerCalculateK = SRP6Util.calculateK(this.digest, this.f154080N, this.f154083g);
        this.f154082b = selectPrivateValue();
        BigInteger bigIntegerMod = bigIntegerCalculateK.multiply(this.f154085v).mod(this.f154080N).add(this.f154083g.modPow(this.f154082b, this.f154080N)).mod(this.f154080N);
        this.f154077B = bigIntegerMod;
        return bigIntegerMod;
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Digest digest, SecureRandom secureRandom) {
        this.f154080N = bigInteger;
        this.f154083g = bigInteger2;
        this.f154085v = bigInteger3;
        this.random = secureRandom;
        this.digest = digest;
    }

    protected BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.f154080N, this.f154083g, this.random);
    }

    public boolean verifyClientEvidenceMessage(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f154076A;
        if (bigInteger4 == null || (bigInteger2 = this.f154077B) == null || (bigInteger3 = this.f154081S) == null) {
            throw new CryptoException("Impossible to compute and verify M1: some data are missing from the previous operations (A,B,S)");
        }
        if (!SRP6Util.calculateM1(this.digest, this.f154080N, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        }
        this.f154078M1 = bigInteger;
        return true;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, BigInteger bigInteger, Digest digest, SecureRandom secureRandom) {
        init(sRP6GroupParameters.getN(), sRP6GroupParameters.getG(), bigInteger, digest, secureRandom);
    }
}
