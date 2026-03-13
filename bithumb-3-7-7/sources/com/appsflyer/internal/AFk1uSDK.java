package com.appsflyer.internal;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.w0;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1uSDK extends FilterInputStream {
    private final int AFAdRevenueData;
    private int areAllFieldsValid;
    private short component1;
    private byte[] component2;
    private long[] component3;
    private int component4;
    private int equals;
    private final int getCurrencyIso4217Code;
    private final int getMediationNetwork;
    private long[] getMonetizationNetwork;
    private int getRevenue;

    public AFk1uSDK(InputStream inputStream, int i7, int i8, short s7, int i9, int i10) throws IOException {
        this(inputStream, i7, i8, s7, i9, i10, (byte) 0);
    }

    private int AFAdRevenueData() throws IOException {
        int i7;
        if (this.areAllFieldsValid == Integer.MAX_VALUE) {
            this.areAllFieldsValid = ((FilterInputStream) this).in.read();
        }
        if (this.component4 == this.AFAdRevenueData) {
            byte[] bArr = this.component2;
            int i8 = this.areAllFieldsValid;
            bArr[0] = (byte) i8;
            if (i8 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i9 = 1;
            do {
                int i10 = ((FilterInputStream) this).in.read(this.component2, i9, this.AFAdRevenueData - i9);
                if (i10 <= 0) {
                    break;
                }
                i9 += i10;
            } while (i9 < this.AFAdRevenueData);
            if (i9 < this.AFAdRevenueData) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = this.getMediationNetwork;
            if (i11 == this.getCurrencyIso4217Code) {
                getMediationNetwork();
            } else {
                if (this.getRevenue <= i11) {
                    getMediationNetwork();
                }
                int i12 = this.getRevenue;
                if (i12 < this.getCurrencyIso4217Code) {
                    this.getRevenue = i12 + 1;
                } else {
                    this.getRevenue = 1;
                }
            }
            int i13 = ((FilterInputStream) this).in.read();
            this.areAllFieldsValid = i13;
            this.component4 = 0;
            if (i13 < 0) {
                int i14 = this.AFAdRevenueData;
                i7 = i14 - (this.component2[i14 - 1] & w0.f144910d);
            } else {
                i7 = this.AFAdRevenueData;
            }
            this.equals = i7;
        }
        return this.equals;
    }

    private void getMediationNetwork() {
        long[] jArr = this.getMonetizationNetwork;
        long[] jArr2 = this.component3;
        short s7 = this.component1;
        long j7 = jArr[s7 % 4] * 2147483085;
        long j8 = jArr2[(s7 + 2) % 4];
        int i7 = (s7 + 3) % 4;
        jArr2[i7] = ((jArr[i7] * 2147483085) + j8) / 2147483647L;
        jArr[i7] = (j7 + j8) % 2147483647L;
        for (int i8 = 0; i8 < this.AFAdRevenueData; i8++) {
            this.component2[i8] = (byte) (((long) r1[i8]) ^ ((this.getMonetizationNetwork[this.component1] >> (i8 << 3)) & 255));
        }
        this.component1 = (short) ((this.component1 + 1) % 4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFAdRevenueData();
        return this.equals - this.component4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFAdRevenueData();
        int i7 = this.component4;
        if (i7 >= this.equals) {
            return -1;
        }
        byte[] bArr = this.component2;
        this.component4 = i7 + 1;
        return bArr[i7] & w0.f144910d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j7) throws IOException {
        long j8 = 0;
        while (j8 < j7 && read() != -1) {
            j8++;
        }
        return j8;
    }

    private AFk1uSDK(InputStream inputStream, int i7, int i8, short s7, int i9, int i10, byte b7) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.getRevenue = 1;
        this.areAllFieldsValid = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max((int) s7, 4), 8);
        this.AFAdRevenueData = iMin;
        this.component2 = new byte[iMin];
        this.getMonetizationNetwork = new long[4];
        this.component3 = new long[4];
        this.component4 = iMin;
        this.equals = iMin;
        this.getMonetizationNetwork = AFk1rSDK.AFAdRevenueData(i7 ^ i10, iMin ^ i10);
        this.component3 = AFk1rSDK.AFAdRevenueData(i8 ^ i10, i9 ^ i10);
        this.getMediationNetwork = 100;
        this.getCurrencyIso4217Code = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = i7 + i8;
        for (int i10 = i7; i10 < i9; i10++) {
            AFAdRevenueData();
            int i11 = this.component4;
            if (i11 >= this.equals) {
                if (i10 == i7) {
                    return -1;
                }
                return i8 - (i9 - i10);
            }
            byte[] bArr2 = this.component2;
            this.component4 = i11 + 1;
            bArr[i10] = bArr2[i11];
        }
        return i8;
    }
}
