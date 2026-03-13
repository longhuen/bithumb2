package org.spongycastle.crypto.prng;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.io.encoding.a;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;
import okio.k0;
import org.spongycastle.crypto.signers.PSSSigner;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class VMPCRandomGenerator implements RandomGenerator {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f154396n = 0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private byte[] f154395P = {-69, 44, 98, C7394o.f140445c, -75, -86, -44, 13, -127, -2, -78, -126, -53, oms_ab.f122607w, -95, 8, oms_ab.f122600i, 113, 86, -24, 73, 2, 16, -60, -34, 53, -91, -20, C7394o.f140444b, 18, -72, 105, -38, 47, 117, -52, -94, 9, 54, 3, 97, 45, -3, -32, -35, 5, 67, -112, -83, -56, -31, -81, 87, -101, 76, -40, 81, -82, 80, -123, 60, 10, -28, -13, -100, 38, 35, 83, -55, -125, -105, 70, -79, -103, 100, oms_ab.f122601o, 119, -43, 29, -42, 120, -67, 94, -80, -118, 34, 56, -8, 104, 43, 42, -59, -45, -9, PSSSigner.TRAILER_IMPLICIT, 111, -33, 4, -27, -107, 62, 37, -122, -90, 11, -113, -15, 36, 14, -41, 64, -77, -49, 126, 6, 21, -102, 77, 28, -93, -37, 50, -110, 88, 17, 39, -12, 89, -48, 78, 106, oms_ab.f122609y, 91, -84, -1, 7, -64, 101, 121, -4, -57, -51, 118, 66, 93, -25, 58, 52, 122, oms_ab.f122604t, 40, 15, 115, 1, -7, -47, -46, 25, -23, -111, -71, 90, -19, 65, 109, -76, -61, -98, -65, 99, -6, 31, 51, 96, 71, -119, -16, -106, 26, 95, -109, a.f140210i, 55, 75, -39, -88, -63, 27, -10, 57, -117, -73, oms_ab.f122597c, 32, -50, -120, 110, -74, 116, -114, -115, oms_ab.f122602r, 41, -14, -121, -11, -21, 112, -29, -5, 85, -97, -58, 68, 74, 69, 125, -30, 107, 92, 108, 102, -87, -116, -18, -124, oms_ab.f122599f, -89, 30, -99, -36, 103, 72, -70, 46, -26, -92, -85, 124, -108, 0, 33, -17, -22, -66, -54, 114, 79, 82, -104, k0.f150821a, -62, 20, 123, 59, 84};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f154397s = -66;

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] bArr) {
        for (byte b7 : bArr) {
            byte[] bArr2 = this.f154395P;
            byte b8 = this.f154397s;
            byte b9 = this.f154396n;
            byte b10 = bArr2[(b8 + bArr2[b9 & w0.f144910d] + b7) & 255];
            this.f154397s = b10;
            byte b11 = bArr2[b9 & w0.f144910d];
            bArr2[b9 & w0.f144910d] = bArr2[b10 & w0.f144910d];
            bArr2[b10 & w0.f144910d] = b11;
            this.f154396n = (byte) ((b9 + 1) & 255);
        }
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr) {
        nextBytes(bArr, 0, bArr.length);
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr, int i7, int i8) {
        synchronized (this.f154395P) {
            int i9 = i8 + i7;
            while (i7 != i9) {
                try {
                    byte[] bArr2 = this.f154395P;
                    byte b7 = this.f154397s;
                    byte b8 = this.f154396n;
                    byte b9 = bArr2[(b7 + bArr2[b8 & w0.f144910d]) & 255];
                    this.f154397s = b9;
                    bArr[i7] = bArr2[(bArr2[bArr2[b9 & w0.f144910d] & w0.f144910d] + 1) & 255];
                    byte b10 = bArr2[b8 & w0.f144910d];
                    bArr2[b8 & w0.f144910d] = bArr2[b9 & w0.f144910d];
                    bArr2[b9 & w0.f144910d] = b10;
                    this.f154396n = (byte) ((b8 + 1) & 255);
                    i7++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // org.spongycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long j7) {
        addSeedMaterial(Pack.longToBigEndian(j7));
    }
}
