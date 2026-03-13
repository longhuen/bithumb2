package org.spongycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.CryptoException;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes6.dex */
public class SRP6Client {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected BigInteger f154066A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected BigInteger f154067B;
    protected BigInteger Key;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    protected BigInteger f154068M1;

    /* JADX INFO: renamed from: M2, reason: collision with root package name */
    protected BigInteger f154069M2;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected BigInteger f154070N;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected BigInteger f154071S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected BigInteger f154072a;
    protected Digest digest;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected BigInteger f154073g;
    protected SecureRandom random;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected BigInteger f154074u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected BigInteger f154075x;

    private BigInteger calculateS() {
        BigInteger bigIntegerCalculateK = SRP6Util.calculateK(this.digest, this.f154070N, this.f154073g);
        return this.f154067B.subtract(this.f154073g.modPow(this.f154075x, this.f154070N).multiply(bigIntegerCalculateK).mod(this.f154070N)).mod(this.f154070N).modPow(this.f154074u.multiply(this.f154075x).add(this.f154072a), this.f154070N);
    }

    public BigInteger calculateClientEvidenceMessage() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f154066A;
        if (bigInteger3 == null || (bigInteger = this.f154067B) == null || (bigInteger2 = this.f154071S) == null) {
            throw new CryptoException("Impossible to compute M1: some data are missing from the previous operations (A,B,S)");
        }
        BigInteger bigIntegerCalculateM1 = SRP6Util.calculateM1(this.digest, this.f154070N, bigInteger3, bigInteger, bigInteger2);
        this.f154068M1 = bigIntegerCalculateM1;
        return bigIntegerCalculateM1;
    }

    public BigInteger calculateSecret(BigInteger bigInteger) throws CryptoException {
        BigInteger bigIntegerValidatePublicValue = SRP6Util.validatePublicValue(this.f154070N, bigInteger);
        this.f154067B = bigIntegerValidatePublicValue;
        this.f154074u = SRP6Util.calculateU(this.digest, this.f154070N, this.f154066A, bigIntegerValidatePublicValue);
        BigInteger bigIntegerCalculateS = calculateS();
        this.f154071S = bigIntegerCalculateS;
        return bigIntegerCalculateS;
    }

    public BigInteger calculateSessionKey() throws CryptoException {
        BigInteger bigInteger = this.f154071S;
        if (bigInteger == null || this.f154068M1 == null || this.f154069M2 == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger bigIntegerCalculateKey = SRP6Util.calculateKey(this.digest, this.f154070N, bigInteger);
        this.Key = bigIntegerCalculateKey;
        return bigIntegerCalculateKey;
    }

    public BigInteger generateClientCredentials(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f154075x = SRP6Util.calculateX(this.digest, this.f154070N, bArr, bArr2, bArr3);
        BigInteger bigIntegerSelectPrivateValue = selectPrivateValue();
        this.f154072a = bigIntegerSelectPrivateValue;
        BigInteger bigIntegerModPow = this.f154073g.modPow(bigIntegerSelectPrivateValue, this.f154070N);
        this.f154066A = bigIntegerModPow;
        return bigIntegerModPow;
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, Digest digest, SecureRandom secureRandom) {
        this.f154070N = bigInteger;
        this.f154073g = bigInteger2;
        this.digest = digest;
        this.random = secureRandom;
    }

    protected BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.f154070N, this.f154073g, this.random);
    }

    public boolean verifyServerEvidenceMessage(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f154066A;
        if (bigInteger4 == null || (bigInteger2 = this.f154068M1) == null || (bigInteger3 = this.f154071S) == null) {
            throw new CryptoException("Impossible to compute and verify M2: some data are missing from the previous operations (A,M1,S)");
        }
        if (!SRP6Util.calculateM2(this.digest, this.f154070N, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        }
        this.f154069M2 = bigInteger;
        return true;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, Digest digest, SecureRandom secureRandom) {
        init(sRP6GroupParameters.getN(), sRP6GroupParameters.getG(), digest, secureRandom);
    }
}
