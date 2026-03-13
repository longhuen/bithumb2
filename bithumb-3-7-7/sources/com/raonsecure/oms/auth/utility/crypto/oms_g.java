package com.raonsecure.oms.auth.utility.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class oms_g {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f122700v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short f122701f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f122702s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f122703u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public byte[] f122704x;

    public oms_g() {
        this.f122703u = 20;
        this.f122702s = new byte[]{65, 8, 34, 118, -65, 58, 39, 37, 31, -122, -58, -95, 29, oms_ab.f122597c, oms_ab.f122600i, -23};
        this.f122704x = new byte[20];
        this.f122701f = (short) 0;
    }

    public byte[] L(int i7) {
        int i8;
        if (f122700v) {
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
            if (i8 <= this.f122703u) {
                break;
            }
            L();
            System.arraycopy(this.f122704x, 0, bArr2, i10, this.f122703u);
            i10 += this.f122703u;
        }
        if (i8 > 0) {
            L();
            System.arraycopy(this.f122704x, 0, bArr2, i10, i8);
        }
        return bArr2;
    }

    public oms_g(short s7) {
        this.f122703u = 20;
        this.f122702s = new byte[]{65, 8, 34, 118, -65, 58, 39, 37, 31, -122, -58, -95, 29, oms_ab.f122597c, oms_ab.f122600i, -23};
        this.f122704x = new byte[20];
        this.f122701f = s7;
    }

    void L() {
        byte[] bArr = new byte[10];
        short s7 = this.f122701f;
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
        oms_l oms_lVar = new oms_l();
        oms_lVar.L(bArr, 0, 10);
        byte[] bArr2 = this.f122702s;
        oms_lVar.L(bArr2, 0, bArr2.length);
        oms_lVar.L(this.f122704x, 0);
    }
}
