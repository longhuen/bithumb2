package com.raonsecure.touchen.onepass.sdk.common;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;

/* JADX INFO: loaded from: classes5.dex */
public class op_za {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f123178q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f123179d;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public byte[] f123180w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public short f123181x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f123182y;

    public op_za() {
        this.f123182y = 20;
        this.f123180w = new byte[]{65, 8, 34, 118, -65, 58, 39, 37, 31, -122, -58, -95, 29, oms_ab.f122597c, oms_ab.f122600i, -23};
        this.f123179d = new byte[20];
        this.f123181x = (short) 0;
    }

    public byte[] c(int i7) {
        int i8;
        if (f123178q) {
            byte[] bArr = new byte[i7];
            for (int i9 = 0; i9 < i7; i9++) {
                bArr[i9] = oms_ab.f122604t;
            }
            return bArr;
        }
        byte[] bArr2 = new byte[i7];
        int i10 = 0;
        while (true) {
            i8 = i7 - i10;
            if (i8 <= this.f123182y) {
                break;
            }
            c();
            System.arraycopy(this.f123179d, 0, bArr2, i10, this.f123182y);
            i10 += this.f123182y;
        }
        if (i8 > 0) {
            c();
            System.arraycopy(this.f123179d, 0, bArr2, i10, i8);
        }
        return bArr2;
    }

    public op_za(short s7) {
        this.f123182y = 20;
        this.f123180w = new byte[]{65, 8, 34, 118, -65, 58, 39, 37, 31, -122, -58, -95, 29, oms_ab.f122597c, oms_ab.f122600i, -23};
        this.f123179d = new byte[20];
        this.f123181x = s7;
    }

    void c() {
        byte[] bArr = new byte[10];
        short s7 = this.f123181x;
        byte b7 = (byte) ((s7 >> 12) & 15);
        bArr[0] = b7;
        byte b8 = (byte) ((s7 >> 8) & 15);
        bArr[1] = b8;
        byte b9 = (byte) ((s7 >> 4) & 15);
        bArr[2] = b9;
        byte b10 = (byte) (s7 & 15);
        bArr[3] = b10;
        bArr[0] = (byte) (b7 + (b7 < 10 ? oms_ab.f122604t : (byte) 55));
        bArr[1] = (byte) (b8 + (b8 < 10 ? oms_ab.f122604t : (byte) 55));
        bArr[2] = (byte) (b9 + (b9 < 10 ? oms_ab.f122604t : (byte) 55));
        bArr[3] = (byte) (b10 + (b10 < 10 ? oms_ab.f122604t : (byte) 55));
        bArr[4] = 14;
        bArr[5] = 2;
        bArr[6] = 5;
        bArr[7] = 10;
        bArr[8] = oms_ab.f122597c;
        bArr[9] = 13;
        op_l op_lVar = new op_l();
        op_lVar.c(bArr, 0, 10);
        byte[] bArr2 = this.f123180w;
        op_lVar.c(bArr2, 0, bArr2.length);
        op_lVar.c(this.f123179d, 0);
    }
}
