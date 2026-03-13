package com.appsflyer.internal;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.w0;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1qSDK extends FilterInputStream {
    private int AFKeystoreWrapper;
    private final byte[] areAllFieldsValid;
    private final byte[][] component1;
    private final int[] component2;
    private final int[] component3;
    private final int component4;
    private final int copy;
    private int copydefault;
    private int equals;
    private final byte[] hashCode;
    private int registerClient;
    private final int toString;
    private static final byte[] AFAdRevenueData = AFk1vSDK.getRevenue;
    private static final int[] getRevenue = AFk1vSDK.AFAdRevenueData;
    private static final int[] getCurrencyIso4217Code = AFk1vSDK.getMediationNetwork;
    private static final int[] getMediationNetwork = AFk1vSDK.getCurrencyIso4217Code;
    private static final int[] getMonetizationNetwork = AFk1vSDK.getMonetizationNetwork;

    public AFk1qSDK(InputStream inputStream, int i7, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i7, bArr, bArr2, (byte) 0);
    }

    private int AFAdRevenueData() throws IOException {
        if (this.copydefault == Integer.MAX_VALUE) {
            this.copydefault = ((FilterInputStream) this).in.read();
        }
        if (this.AFKeystoreWrapper == 16) {
            byte[] bArr = this.areAllFieldsValid;
            int i7 = this.copydefault;
            bArr[0] = (byte) i7;
            if (i7 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i8 = 1;
            do {
                int i9 = ((FilterInputStream) this).in.read(this.areAllFieldsValid, i8, 16 - i8);
                if (i9 <= 0) {
                    break;
                }
                i8 += i9;
            } while (i8 < 16);
            if (i8 < 16) {
                throw new IllegalStateException("unexpected block size");
            }
            int i10 = this.toString;
            if (i10 == this.copy) {
                getMonetizationNetwork(this.areAllFieldsValid, this.hashCode);
            } else {
                if (this.equals <= i10) {
                    getMonetizationNetwork(this.areAllFieldsValid, this.hashCode);
                } else {
                    byte[] bArr2 = this.areAllFieldsValid;
                    System.arraycopy(bArr2, 0, this.hashCode, 0, bArr2.length);
                }
                int i11 = this.equals;
                if (i11 < this.copy) {
                    this.equals = i11 + 1;
                } else {
                    this.equals = 1;
                }
            }
            int i12 = ((FilterInputStream) this).in.read();
            this.copydefault = i12;
            this.AFKeystoreWrapper = 0;
            this.registerClient = i12 < 0 ? 16 - (this.hashCode[15] & w0.f144910d) : 16;
        }
        return this.registerClient;
    }

    private static byte[][] getCurrencyIso4217Code(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length][];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr2[i7] = new byte[bArr[i7].length];
            int i8 = 0;
            while (true) {
                byte[] bArr3 = bArr[i7];
                if (i8 < bArr3.length) {
                    bArr2[i7][bArr3[i8]] = (byte) i8;
                    i8++;
                }
            }
        }
        return bArr2;
    }

    private void getMonetizationNetwork(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.component2;
        char c7 = 1;
        int i7 = (bArr[0] << oms_ab.f122600i) | ((bArr[1] & w0.f144910d) << 16) | ((bArr[2] & w0.f144910d) << 8) | (bArr[3] & w0.f144910d);
        int[] iArr2 = this.component3;
        iArr[0] = i7 ^ iArr2[0];
        iArr[1] = ((((bArr[4] << oms_ab.f122600i) | ((bArr[5] & w0.f144910d) << 16)) | ((bArr[6] & w0.f144910d) << 8)) | (bArr[7] & w0.f144910d)) ^ iArr2[1];
        iArr[2] = ((((bArr[8] << oms_ab.f122600i) | ((bArr[9] & w0.f144910d) << 16)) | ((bArr[10] & w0.f144910d) << 8)) | (bArr[11] & w0.f144910d)) ^ iArr2[2];
        iArr[3] = iArr2[3] ^ (((((bArr[13] & w0.f144910d) << 16) | (bArr[12] << oms_ab.f122600i)) | ((bArr[14] & w0.f144910d) << 8)) | (bArr[15] & w0.f144910d));
        int i8 = 1;
        int i9 = 4;
        while (i8 < this.component4) {
            int[] iArr3 = getRevenue;
            int[] iArr4 = this.component2;
            byte[][] bArr3 = this.component1;
            byte[] bArr4 = bArr3[0];
            int i10 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = getCurrencyIso4217Code;
            byte[] bArr5 = bArr3[c7];
            int i11 = i10 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & 255];
            int[] iArr6 = getMediationNetwork;
            byte[] bArr6 = bArr3[2];
            int i12 = iArr6[(iArr4[bArr6[0]] >>> 8) & 255] ^ i11;
            int[] iArr7 = getMonetizationNetwork;
            byte[] bArr7 = bArr3[3];
            int i13 = iArr7[iArr4[bArr7[0]] & 255] ^ i12;
            int[] iArr8 = this.component3;
            int i14 = i13 ^ iArr8[i9];
            int i15 = ((iArr6[(iArr4[bArr6[c7]] >>> 8) & 255] ^ (iArr3[iArr4[bArr4[c7]] >>> 24] ^ iArr5[(iArr4[bArr5[c7]] >>> 16) & 255])) ^ iArr7[iArr4[bArr7[c7]] & 255]) ^ iArr8[i9 + 1];
            int i16 = (((iArr5[(iArr4[bArr5[2]] >>> 16) & 255] ^ iArr3[iArr4[bArr4[2]] >>> 24]) ^ iArr6[(iArr4[bArr6[2]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[2]] & 255]) ^ iArr8[i9 + 2];
            int i17 = (((iArr3[iArr4[bArr4[3]] >>> 24] ^ iArr5[(iArr4[bArr5[3]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[3]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[3]] & 255]) ^ iArr8[i9 + 3];
            iArr4[0] = i14;
            iArr4[1] = i15;
            iArr4[2] = i16;
            iArr4[3] = i17;
            i8++;
            i9 += 4;
            c7 = 1;
        }
        int[] iArr9 = this.component3;
        int i18 = iArr9[i9];
        byte[] bArr8 = AFAdRevenueData;
        int[] iArr10 = this.component2;
        byte[][] bArr9 = this.component1;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i18 >>> 24));
        byte[] bArr11 = bArr9[1];
        bArr2[1] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & 255] ^ (i18 >>> 16));
        byte[] bArr12 = bArr9[2];
        bArr2[2] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & 255] ^ (i18 >>> 8));
        byte[] bArr13 = bArr9[3];
        bArr2[3] = (byte) (bArr8[iArr10[bArr13[0]] & 255] ^ i18);
        int i19 = iArr9[i9 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[1]] >>> 24] ^ (i19 >>> 24));
        bArr2[5] = (byte) (bArr8[(iArr10[bArr11[1]] >>> 16) & 255] ^ (i19 >>> 16));
        bArr2[6] = (byte) (bArr8[(iArr10[bArr12[1]] >>> 8) & 255] ^ (i19 >>> 8));
        bArr2[7] = (byte) (i19 ^ bArr8[iArr10[bArr13[1]] & 255]);
        int i20 = iArr9[i9 + 2];
        bArr2[8] = (byte) (bArr8[iArr10[bArr10[2]] >>> 24] ^ (i20 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[2]] >>> 16) & 255] ^ (i20 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[2]] >>> 8) & 255] ^ (i20 >>> 8));
        bArr2[11] = (byte) (i20 ^ bArr8[iArr10[bArr13[2]] & 255]);
        int i21 = iArr9[i9 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[3]] >>> 24] ^ (i21 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[3]] >>> 16) & 255] ^ (i21 >>> 16));
        bArr2[14] = (byte) (bArr8[(iArr10[bArr12[3]] >>> 8) & 255] ^ (i21 >>> 8));
        bArr2[15] = (byte) (i21 ^ bArr8[iArr10[bArr13[3]] & 255]);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFAdRevenueData();
        return this.registerClient - this.AFKeystoreWrapper;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i7) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFAdRevenueData();
        int i7 = this.AFKeystoreWrapper;
        if (i7 >= this.registerClient) {
            return -1;
        }
        byte[] bArr = this.hashCode;
        this.AFKeystoreWrapper = i7 + 1;
        return bArr[i7] & w0.f144910d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j7) throws IOException {
        long j8 = 0;
        while (j8 < j7 && read() != -1) {
            j8++;
        }
        return j8;
    }

    private AFk1qSDK(InputStream inputStream, int i7, byte[] bArr, byte[][] bArr2, byte b7) {
        super(new BufferedInputStream(inputStream, 4096));
        this.component2 = new int[4];
        this.areAllFieldsValid = new byte[16];
        this.hashCode = new byte[16];
        this.equals = 1;
        this.copydefault = Integer.MAX_VALUE;
        this.AFKeystoreWrapper = 16;
        this.registerClient = 16;
        this.component4 = i7;
        this.component3 = AFk1vSDK.getRevenue(bArr, i7);
        this.component1 = getCurrencyIso4217Code(bArr2);
        this.toString = 100;
        this.copy = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = i7 + i8;
        for (int i10 = i7; i10 < i9; i10++) {
            AFAdRevenueData();
            int i11 = this.AFKeystoreWrapper;
            if (i11 >= this.registerClient) {
                if (i10 == i7) {
                    return -1;
                }
                return i8 - (i9 - i10);
            }
            byte[] bArr2 = this.hashCode;
            this.AFKeystoreWrapper = i11 + 1;
            bArr[i10] = bArr2[i11];
        }
        return i8;
    }
}
