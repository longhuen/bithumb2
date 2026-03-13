package com.raon.fido.o.n;

import com.raonsecure.oms.asm.oms_rk;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class oms_gm {
    public static String L(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        String[] strArr = {dc.m991(-622200666), "1", oms_rk.L(dc.m998(2051198367)), oms_rk.L(dc.m992(-876467525)), oms_rk.L(dc.m997(-719729899)), dc.m997(-720954603), oms_rk.L(dc.m990(1111891681)), oms_rk.L(dc.m996(-61814518)), oms_rk.L(dc.m992(-874592733)), oms_rk.L(dc.m990(1111885025)), oms_rk.L("\u001c"), oms_rk.L("\u001f"), oms_rk.L("\u001e"), oms_rk.L("\u0019"), oms_rk.L("\u0018"), oms_rk.L("\u001b")};
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        int i7 = 0;
        while (i7 < bArr.length) {
            stringBuffer.append(strArr[(byte) (((byte) (((byte) (bArr[i7] & 240)) >>> 4)) & 15)]);
            byte b7 = (byte) (bArr[i7] & 15);
            i7++;
            stringBuffer.append(strArr[b7]);
        }
        return new String(stringBuffer);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m189L(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static byte[] L(byte[] bArr, int i7, int i8) {
        if (bArr == null || bArr.length < i7 + i8) {
            return null;
        }
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        return bArr2;
    }

    public static byte[] L(long j7) {
        return new byte[]{(byte) ((4278190080L & j7) >> 24), (byte) ((16711680 & j7) >> 16), (byte) ((65280 & j7) >> 8), (byte) (j7 & 255)};
    }

    public static byte[] L(byte[]... bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 1) {
            byte[] bArr2 = bArr[0];
            byte[] bArr3 = new byte[bArr2.length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            return bArr3;
        }
        byte[] bArr4 = bArr[0];
        byte[] bArrL = new byte[bArr4.length];
        System.arraycopy(bArr4, 0, bArrL, 0, bArr4.length);
        for (int i7 = 1; i7 < bArr.length; i7++) {
            bArrL = L(bArrL, bArr[i7]);
        }
        return bArrL;
    }

    public static byte[] L(byte[] bArr, byte[] bArr2) {
        if (bArr == null && bArr2 == null) {
            return null;
        }
        if (bArr == null) {
            byte[] bArr3 = new byte[bArr2.length];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            return bArr3;
        }
        if (bArr2 == null) {
            byte[] bArr4 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
            return bArr4;
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr5, bArr.length, bArr2.length);
        return bArr5;
    }
}
