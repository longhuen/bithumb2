package com.raonsecure.oms.asm.o;

import com.raonsecure.oms.asm.oms_rk;
import java.util.Arrays;
import org.spongycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes5.dex */
public class oms_tl {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f122317f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f122318u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f122319x;

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 4);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ Matrix.MATRIX_TYPE_RANDOM_REGULAR);
        }
        return new String(cArr);
    }

    public byte[] m() {
        return this.f122318u;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_rk.L("\u001c\u0010\u0010\u00172(8-\u0014-;,}\u0018\u001c\u0002\u0014\u0007`"));
        sbInsert.append(this.f122319x);
        sbInsert.append(oms_bo.L("\u007f\u00102C>d<[6^n"));
        sbInsert.append(Arrays.toString(this.f122318u));
        sbInsert.append(oms_rk.L("o}6+\u00172(8-`"));
        sbInsert.append(Arrays.toString(this.f122317f));
        sbInsert.append(oms_bo.L("\u000e"));
        return sbInsert.toString();
    }

    public String L() {
        return this.f122319x;
    }

    public void m(byte[] bArr) {
        this.f122318u = bArr;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m577L() {
        return this.f122317f;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public void m576L(String str) {
        this.f122319x = str;
    }

    public void L(byte[] bArr) {
        this.f122317f = bArr;
    }
}
