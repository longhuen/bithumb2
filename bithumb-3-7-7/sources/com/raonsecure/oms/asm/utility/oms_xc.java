package com.raonsecure.oms.asm.utility;

import com.raonsecure.oms.asm.o.oms_bn;
import com.raonsecure.oms.auth.utility.crypto.oms_za;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
class oms_xc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f122368c = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f122369f = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f122370o = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f122371s = 16;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f122372u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f122373v = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final /* synthetic */ boolean f122374x = true;

    private /* synthetic */ oms_xc() {
    }

    public static byte[] L(String str, int i7) {
        return m(str.getBytes(), i7);
    }

    public static byte[] m(byte[] bArr, int i7) {
        return m(bArr, 0, bArr.length, i7);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m605L(byte[] bArr, int i7) {
        return m606L(bArr, 0, bArr.length, i7);
    }

    public static byte[] m(byte[] bArr, int i7, int i8, int i9) {
        oms_cc oms_ccVar = new oms_cc(i9, new byte[(i8 * 3) / 4]);
        if (!oms_ccVar.L(bArr, i7, i8, true)) {
            throw new IllegalArgumentException(oms_za.L("*7,v*7;3e`|"));
        }
        int i10 = oms_ccVar.f122355x;
        byte[] bArr2 = ((oms_oc) oms_ccVar).f122354u;
        if (i10 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        return bArr3;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m606L(byte[] bArr, int i7, int i8, int i9) {
        oms_vc oms_vcVar = new oms_vc(i9, null);
        int i10 = (i8 / 3) * 4;
        if (oms_vcVar.f122367u) {
            if (i8 % 3 > 0) {
                i10 += 4;
            }
        } else {
            int i11 = i8 % 3;
            if (i11 == 1) {
                i10 += 2;
            } else if (i11 == 2) {
                i10 += 3;
            }
        }
        if (oms_vcVar.f122363i && i8 > 0) {
            i10 += (((i8 - 1) / 57) + 1) * (oms_vcVar.f122364o ? 2 : 1);
        }
        ((oms_oc) oms_vcVar).f122354u = new byte[i10];
        oms_vcVar.L(bArr, i7, i8, true);
        if (f122374x || oms_vcVar.f122355x == i10) {
            return ((oms_oc) oms_vcVar).f122354u;
        }
        throw new AssertionError();
    }

    public static String L(byte[] bArr, int i7) {
        try {
            return new String(m605L(bArr, i7), oms_bn.L("9\u0019A\u000b?\t%\u0003"));
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static String L(byte[] bArr, int i7, int i8, int i9) {
        try {
            return new String(m606L(bArr, i7, i8, i9), oms_za.L("\u0003\u001b{\t\u0005\u000b\u001f\u0001"));
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }
}
