package org.spongycastle.pqc.crypto.ntru;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.digests.SHA256Digest;
import org.spongycastle.crypto.digests.SHA512Digest;

/* JADX INFO: loaded from: classes6.dex */
public class NTRUSigningParameters implements Cloneable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f154646B;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f154647N;
    double beta;
    public double betaSq;
    int bitsF;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f154648d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f154649d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public int f154650d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public int f154651d3;
    public Digest hashAlg;
    double normBound;
    public double normBoundSq;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f154652q;
    public int signFailTolerance;

    public NTRUSigningParameters(int i7, int i8, int i9, int i10, double d7, double d8, Digest digest) {
        this.signFailTolerance = 100;
        this.bitsF = 6;
        this.f154647N = i7;
        this.f154652q = i8;
        this.f154648d = i9;
        this.f154646B = i10;
        this.beta = d7;
        this.normBound = d8;
        this.hashAlg = digest;
        init();
    }

    private void init() {
        double d7 = this.beta;
        this.betaSq = d7 * d7;
        double d8 = this.normBound;
        this.normBoundSq = d8 * d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NTRUSigningParameters)) {
            return false;
        }
        NTRUSigningParameters nTRUSigningParameters = (NTRUSigningParameters) obj;
        if (this.f154646B != nTRUSigningParameters.f154646B || this.f154647N != nTRUSigningParameters.f154647N || Double.doubleToLongBits(this.beta) != Double.doubleToLongBits(nTRUSigningParameters.beta) || Double.doubleToLongBits(this.betaSq) != Double.doubleToLongBits(nTRUSigningParameters.betaSq) || this.bitsF != nTRUSigningParameters.bitsF || this.f154648d != nTRUSigningParameters.f154648d || this.f154649d1 != nTRUSigningParameters.f154649d1 || this.f154650d2 != nTRUSigningParameters.f154650d2 || this.f154651d3 != nTRUSigningParameters.f154651d3) {
            return false;
        }
        Digest digest = this.hashAlg;
        if (digest == null) {
            if (nTRUSigningParameters.hashAlg != null) {
                return false;
            }
        } else if (!digest.getAlgorithmName().equals(nTRUSigningParameters.hashAlg.getAlgorithmName())) {
            return false;
        }
        return Double.doubleToLongBits(this.normBound) == Double.doubleToLongBits(nTRUSigningParameters.normBound) && Double.doubleToLongBits(this.normBoundSq) == Double.doubleToLongBits(nTRUSigningParameters.normBoundSq) && this.f154652q == nTRUSigningParameters.f154652q && this.signFailTolerance == nTRUSigningParameters.signFailTolerance;
    }

    public int hashCode() {
        int i7 = ((this.f154646B + 31) * 31) + this.f154647N;
        long jDoubleToLongBits = Double.doubleToLongBits(this.beta);
        int i8 = (i7 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.betaSq);
        int i9 = ((((((((((((i8 * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + this.bitsF) * 31) + this.f154648d) * 31) + this.f154649d1) * 31) + this.f154650d2) * 31) + this.f154651d3) * 31;
        Digest digest = this.hashAlg;
        int iHashCode = i9 + (digest == null ? 0 : digest.getAlgorithmName().hashCode());
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.normBound);
        int i10 = (iHashCode * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.normBoundSq);
        return (((((i10 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31) + this.f154652q) * 31) + this.signFailTolerance;
    }

    public String toString() {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        StringBuilder sb = new StringBuilder("SignatureParameters(N=" + this.f154647N + " q=" + this.f154652q);
        sb.append(" B=" + this.f154646B + " beta=" + decimalFormat.format(this.beta) + " normBound=" + decimalFormat.format(this.normBound) + " hashAlg=" + this.hashAlg + ")");
        return sb.toString();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeInt(this.f154647N);
        dataOutputStream.writeInt(this.f154652q);
        dataOutputStream.writeInt(this.f154648d);
        dataOutputStream.writeInt(this.f154649d1);
        dataOutputStream.writeInt(this.f154650d2);
        dataOutputStream.writeInt(this.f154651d3);
        dataOutputStream.writeInt(this.f154646B);
        dataOutputStream.writeDouble(this.beta);
        dataOutputStream.writeDouble(this.normBound);
        dataOutputStream.writeInt(this.signFailTolerance);
        dataOutputStream.writeInt(this.bitsF);
        dataOutputStream.writeUTF(this.hashAlg.getAlgorithmName());
    }

    public NTRUSigningParameters clone() {
        return new NTRUSigningParameters(this.f154647N, this.f154652q, this.f154648d, this.f154646B, this.beta, this.normBound, this.hashAlg);
    }

    public NTRUSigningParameters(int i7, int i8, int i9, int i10, int i11, int i12, double d7, double d8, double d9, Digest digest) {
        this.signFailTolerance = 100;
        this.bitsF = 6;
        this.f154647N = i7;
        this.f154652q = i8;
        this.f154649d1 = i9;
        this.f154650d2 = i10;
        this.f154651d3 = i11;
        this.f154646B = i12;
        this.beta = d7;
        this.normBound = d8;
        this.hashAlg = digest;
        init();
    }

    public NTRUSigningParameters(InputStream inputStream) throws IOException {
        this.signFailTolerance = 100;
        this.bitsF = 6;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f154647N = dataInputStream.readInt();
        this.f154652q = dataInputStream.readInt();
        this.f154648d = dataInputStream.readInt();
        this.f154649d1 = dataInputStream.readInt();
        this.f154650d2 = dataInputStream.readInt();
        this.f154651d3 = dataInputStream.readInt();
        this.f154646B = dataInputStream.readInt();
        this.beta = dataInputStream.readDouble();
        this.normBound = dataInputStream.readDouble();
        this.signFailTolerance = dataInputStream.readInt();
        this.bitsF = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if ("SHA-512".equals(utf)) {
            this.hashAlg = new SHA512Digest();
        } else if ("SHA-256".equals(utf)) {
            this.hashAlg = new SHA256Digest();
        }
        init();
    }
}
