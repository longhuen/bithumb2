package com.raonsecure.oms.asm.o;

import android.database.Cursor;
import com.raon.fido.o.w.oms_dn;
import com.raonsecure.oms.auth.utility.crypto.oms_a;

/* JADX INFO: loaded from: classes5.dex */
public class oms_ug {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f122320b = "personaid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f122321c = "callerid";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122322f = "keyid";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f122323o = "registerinfotbl";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f122324s = "appid";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f122325u = "currenttimestamp";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f122326v = "keyhandle";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f122327x = "aaid";

    public static String C(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122326v));
    }

    public static String F(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("appid"));
    }

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'y');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'D');
        }
        return new String(cArr);
    }

    public static String M(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("keyid"));
    }

    public static String j(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("aaid"));
    }

    public static String m() {
        return oms_a.L("\u0016G\u0010T\u0001Pu\\\u001bQ\u0010MuN4e%|1J<q-HuZ\u001b5\u000eg0r<f!p'|;s:a7y\b5}N4e%|1H|.");
    }

    public static String F() {
        return oms_a.L("V\u0007P\u0014A\u00105\u0001T\u0017Y\u00105'p2|&a0g<{3z!w95}54t<quA\u0010M\u00015\u001bZ\u00015\u001b@\u0019YuV\u001a[\u0006A\u0007T\u001c[\u000154t<q\ns:g0|2{>p,5\u0007P\u0013P\u0007P\u001bV\u0010Fut a=p;a<v4a:g\u001c{3z!w9=4t<q|5\u001a[uQ\u0010Y\u0010A\u00105\u0016T\u0006V\u0014Q\u00109uv4y9p'|15\u0001P\rAu[\u001aAu[\u0000Y\u00199ue0g&z;t<quA\u0010M\u00015\u001bZ\u00015\u001b@\u0019Yy54e%|15\u0001P\rAu[\u001aAu[\u0000Y\u00199u~0l=t;q9puA\u0010M\u00019u~0l<quA\u0010M\u00019uv g'p;a!|8p&a4x%5\u001c[\u0001P\u0012P\u00075\u001bZ\u00015\u001b@\u0019Y|.");
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static String m578L(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122321c));
    }

    public static String j() {
        return oms_dn.L("{A}RlV\u0018ZvW}K\u0018HYrQwgz\\ke3w]\u0018HJv_zKg]aQ}^|LqTN\u0018;crYz\\N\u0011(");
    }

    public static String m(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex(f122320b));
    }

    public static long L(Cursor cursor) {
        return cursor.getLong(cursor.getColumnIndex(f122325u));
    }

    public static String L() {
        return oms_dn.L("|AwC\u0018GyQtV\u0018Z~3}Kq@l@\u0018a]tQ`LvJzVuWgZ\u007f");
    }
}
