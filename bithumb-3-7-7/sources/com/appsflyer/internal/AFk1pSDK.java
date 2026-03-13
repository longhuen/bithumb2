package com.appsflyer.internal;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.w0;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1pSDK extends FilterInputStream {
    private static final short getRevenue = (short) ((Math.sqrt(5.0d) - 1.0d) * Math.pow(2.0d, 15.0d));
    private byte[] AFAdRevenueData;
    private int AFInAppEventType;
    private int areAllFieldsValid;
    private int component1;
    private int component2;
    private int component3;
    private int component4;
    private final int copy;
    private int copydefault;
    private int equals;
    private int getCurrencyIso4217Code;
    private byte[] getMediationNetwork;
    private byte[] getMonetizationNetwork;
    private final int hashCode;
    private int toString;

    public AFk1pSDK(InputStream inputStream, int[] iArr, int i7, byte[] bArr, int i8, int i9) throws IOException {
        this(inputStream, iArr, i7, bArr, i8, i9, (byte) 0);
    }

    private void AFAdRevenueData() {
        if (this.component1 == 3) {
            byte[] bArr = this.getMediationNetwork;
            System.arraycopy(bArr, 0, this.AFAdRevenueData, 0, bArr.length);
        }
        byte[] bArr2 = this.getMediationNetwork;
        int i7 = ((bArr2[0] << oms_ab.f122600i) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & androidx.core.view.T.f19215f) + (bArr2[3] & w0.f144910d);
        int i8 = ((-16777216) & (bArr2[4] << oms_ab.f122600i)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & w0.f144910d);
        int i9 = 0;
        while (true) {
            int i10 = this.component4;
            if (i9 >= i10) {
                break;
            }
            short s7 = getRevenue;
            i8 -= ((((i10 - i9) * s7) + i7) ^ ((i7 << 4) + this.copydefault)) ^ ((i7 >>> 5) + this.toString);
            i7 -= (((i8 << 4) + this.component2) ^ ((s7 * (i10 - i9)) + i8)) ^ ((i8 >>> 5) + this.equals);
            i9++;
        }
        byte[] bArr3 = this.getMediationNetwork;
        bArr3[0] = (byte) (i7 >> 24);
        bArr3[1] = (byte) (i7 >> 16);
        bArr3[2] = (byte) (i7 >> 8);
        bArr3[3] = (byte) i7;
        bArr3[4] = (byte) (i8 >> 24);
        bArr3[5] = (byte) (i8 >> 16);
        bArr3[6] = (byte) (i8 >> 8);
        bArr3[7] = (byte) i8;
        if (this.component1 == 3) {
            for (int i11 = 0; i11 < 8; i11++) {
                byte[] bArr4 = this.getMediationNetwork;
                bArr4[i11] = (byte) (bArr4[i11] ^ this.getMonetizationNetwork[i11]);
            }
            byte[] bArr5 = this.AFAdRevenueData;
            System.arraycopy(bArr5, 0, this.getMonetizationNetwork, 0, bArr5.length);
        }
    }

    private int getMonetizationNetwork() throws IOException {
        if (this.areAllFieldsValid == Integer.MAX_VALUE) {
            this.areAllFieldsValid = ((FilterInputStream) this).in.read();
        }
        if (this.getCurrencyIso4217Code == 8) {
            byte[] bArr = this.getMediationNetwork;
            int i7 = this.areAllFieldsValid;
            bArr[0] = (byte) i7;
            if (i7 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i8 = 1;
            do {
                int i9 = ((FilterInputStream) this).in.read(this.getMediationNetwork, i8, 8 - i8);
                if (i9 <= 0) {
                    break;
                }
                i8 += i9;
            } while (i8 < 8);
            if (i8 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            int i10 = this.hashCode;
            if (i10 == this.copy) {
                AFAdRevenueData();
            } else {
                if (this.AFInAppEventType <= i10) {
                    AFAdRevenueData();
                }
                int i11 = this.AFInAppEventType;
                if (i11 < this.copy) {
                    this.AFInAppEventType = i11 + 1;
                } else {
                    this.AFInAppEventType = 1;
                }
            }
            int i12 = ((FilterInputStream) this).in.read();
            this.areAllFieldsValid = i12;
            this.getCurrencyIso4217Code = 0;
            this.component3 = i12 < 0 ? 8 - (this.getMediationNetwork[7] & w0.f144910d) : 8;
        }
        return this.component3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        getMonetizationNetwork();
        return this.component3 - this.getCurrencyIso4217Code;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        getMonetizationNetwork();
        int i7 = this.getCurrencyIso4217Code;
        if (i7 >= this.component3) {
            return -1;
        }
        byte[] bArr = this.getMediationNetwork;
        this.getCurrencyIso4217Code = i7 + 1;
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

    private AFk1pSDK(InputStream inputStream, int[] iArr, int i7, byte[] bArr, int i8, int i9, byte b7) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.areAllFieldsValid = Integer.MAX_VALUE;
        this.AFInAppEventType = 1;
        this.getMediationNetwork = new byte[8];
        this.getMonetizationNetwork = new byte[8];
        this.AFAdRevenueData = new byte[8];
        this.getCurrencyIso4217Code = 8;
        this.component3 = 8;
        this.component4 = Math.min(Math.max(i8, 5), 16);
        this.component1 = i9;
        if (i9 == 3) {
            System.arraycopy(bArr, 0, this.getMonetizationNetwork, 0, 8);
        }
        long j7 = (((long) iArr[1]) & 4294967295L) | ((((long) iArr[0]) & 4294967295L) << 32);
        if (i7 == 0) {
            this.component2 = (int) j7;
            long j8 = j7 >> 3;
            short s7 = getRevenue;
            this.equals = (int) ((((long) s7) * j8) >> 32);
            this.copydefault = (int) (j7 >> 32);
            this.toString = (int) (j8 + ((long) s7));
        } else {
            int i10 = (int) j7;
            this.component2 = i10;
            this.equals = i10 * i7;
            this.copydefault = i7 ^ i10;
            this.toString = (int) (j7 >> 32);
        }
        this.hashCode = 100;
        this.copy = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = i7 + i8;
        for (int i10 = i7; i10 < i9; i10++) {
            getMonetizationNetwork();
            int i11 = this.getCurrencyIso4217Code;
            if (i11 >= this.component3) {
                if (i10 == i7) {
                    return -1;
                }
                return i8 - (i9 - i10);
            }
            byte[] bArr2 = this.getMediationNetwork;
            this.getCurrencyIso4217Code = i11 + 1;
            bArr[i10] = bArr2[i11];
        }
        return i8;
    }
}
