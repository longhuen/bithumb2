package com.raon.fido.n;

import com.raonsecure.oms.asm.o.oms_ug;
import com.raonsecure.oms.auth.utility.crypto.oms_la;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes4.dex */
class oms_pg {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f121709c = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f121710f = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f121711o = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f121712s = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final /* synthetic */ boolean f121713u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f121714v = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f121715x = 8;

    private /* synthetic */ oms_pg() {
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m185L(byte[] bArr, int i7) {
        return m(bArr, 0, bArr.length, i7);
    }

    public static byte[] m(byte[] bArr, int i7, int i8, int i9) {
        oms_mo oms_moVar = new oms_mo(i9, new byte[(i8 * 3) / 4]);
        if (!oms_moVar.L(bArr, i7, i8, true)) {
            throw new IllegalArgumentException(oms_ug.L("\u001b%\u001dd\u001b%\n!TrM"));
        }
        int i10 = oms_moVar.f121716u;
        byte[] bArr2 = oms_moVar.f121717x;
        if (i10 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        return bArr3;
    }

    public static byte[] L(String str, int i7) {
        return m185L(str.getBytes(), i7);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m186L(byte[] bArr, int i7, int i8, int i9) {
        oms_kk oms_kkVar = new oms_kk(i9, null);
        int i10 = (i8 / 3) * 4;
        if (oms_kkVar.f121698r) {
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
        if (oms_kkVar.f121699s && i8 > 0) {
            i10 += (((i8 - 1) / 57) + 1) * (oms_kkVar.f121697i ? 2 : 1);
        }
        oms_kkVar.f121717x = new byte[i10];
        oms_kkVar.L(bArr, i7, i8, true);
        if (f121713u || oms_kkVar.f121716u == i10) {
            return oms_kkVar.f121717x;
        }
        throw new AssertionError();
    }

    public static byte[] m(byte[] bArr, int i7) {
        return m186L(bArr, 0, bArr.length, i7);
    }

    public static String L(byte[] bArr, int i7) {
        try {
            return new String(m(bArr, i7), oms_la.L("R6*$T&N,"));
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static String L(byte[] bArr, int i7, int i8, int i9) {
        try {
            return new String(m186L(bArr, i7, i8, i9), oms_la.L("R6*$T&N,"));
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }
}
