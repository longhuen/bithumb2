package com.raonsecure.oms.auth.utility.crypto;

import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.oms.asm.context.LockStatusContext;
import com.raonsecure.oms.asm.n.oms_el;
import java.io.UnsupportedEncodingException;
import org.spongycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes5.dex */
public class oms_a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f122591s = "KSSavePrivate";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    byte[] f122593u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    byte[] f122594v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f122595x = "jgkkadjqwiejbgk";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f122592f = "jgkkadjqwiek21jbgk";

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 21);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ Matrix.MATRIX_TYPE_RANDOM_UT);
        }
        return new String(cArr);
    }

    public String L() {
        try {
            this.f122594v = new oms_b().m(this.f122593u, this.f122595x.getBytes(), this.f122592f.getBytes());
        } catch (oms_ya e7) {
            OnePassLogger.e(f122591s, LockStatusContext.L("i2z\u0013o#o"), e7.getMessage());
        }
        try {
            return new String(this.f122594v, "UTF-8");
        } catch (UnsupportedEncodingException e8) {
            OnePassLogger.e(f122591s, oms_el.m550L("\u001f\"\f\u0003\u00193\u0019"), e8.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public void m743L(String str) {
        byte[] bytes = str.getBytes();
        oms_b oms_bVar = new oms_b();
        try {
            this.f122593u = oms_bVar.L(bytes, this.f122595x.getBytes(), this.f122592f.getBytes());
            oms_bVar.L(bytes, this.f122595x.getBytes(), this.f122592f.getBytes());
            this.f122594v = oms_bVar.m(this.f122593u, this.f122595x.getBytes(), this.f122592f.getBytes());
        } catch (oms_ya e7) {
            OnePassLogger.e(f122591s, oms_el.m550L("\u000b\"\f\u0003\u00193\u0019"), e7.getMessage());
        }
    }
}
