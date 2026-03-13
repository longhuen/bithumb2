package com.raonsecure.oms.auth.o;

import android.database.Cursor;
import com.raonsecure.oms.asm.oms_rk;
import com.raonsecure.oms.auth.n.oms_fb;

/* JADX INFO: loaded from: classes5.dex */
public class oms_ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f122527a = "authenticatortype";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f122528b = "wrapkey";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f122529c = "userverification";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f122530e = "keyprotection";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122531f = "authenticatortbl";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f122532i = "attestprivkey";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f122533l = "authenticationalg";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f122534o = "attestsurrogate";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f122535q = "maxkeyhandles";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f122536r = "matcherprotection";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f122537s = "attestfull";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f122538t = "regcounter";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f122539u = "contenttype";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f122540v = "tcdisplay";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f122541w = "publickeyalg";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f122542x = "authenticatorversion";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f122543y = "aaid";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f122544z = "authenticatorindex";

    public static short C(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("matcherprotection"));
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public static byte[] m709F(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(f122532i));
    }

    public static short I(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("tcdisplay"));
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static int m710L(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122534o));
    }

    public static short M(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("keyprotection"));
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public static byte[] m714j(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex("aaid"));
    }

    public static byte m(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex("authenticatorindex"))[0];
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public static short m708F(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("authenticatortype"));
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static short m711L(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex("authenticationalg"));
    }

    public static int j(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122537s));
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static short m716m(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex(f122542x));
    }

    public static int F(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex(f122538t));
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m712L(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(f122539u));
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public static short m713j(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex(f122541w));
    }

    public static String m() {
        return oms_fb.L("\u0000*\u00069\u0017=c,\u0002:\u000f=c\u00196\f+\u001d-\f*\u001b\"\f,\n7\u001a/XkX\"\u0019*\u001cc:\u000f7\u0001PzQc6\f,c6\u00164\u000fTc\u00197\f&\u000b7\b1\u00115\u0013&\u0001c:\u000f7\u0001Tc\u000f1\u00193\u0013&\u0001c:\u000f7\u0001X\r7\u0017X\r-\u000f4oX1\u001d$\u001b,\r-\f&\nc1\r,\u0006?\u0006*c6\f,c6\u00164\u000fTc\u00196\f+\u001d-\f*\u001b\"\f,\n*\u0016'\u001d;X\u00014\f:kIjTc\u00196\f+\u001d-\f*\u001b\"\f,\n5\u001d1\u000b*\u0017-X\u00100\f*\u0017X\r7\u0017X\r-\u000f4oX\"\r7\u0010&\u00167\u0011 \u00197\u00171\f:\b&X\u00100\f*\u0017X\r7\u0017X\r-\u000f4oX.\u0019;\u0013&\u0001+\u0019-\u001c/\u001d0X\u00014\f:kIjX\r7\u0017X\r-\u000f4oX6\u000b&\n5\u001d1\u0011%\u0011 \u00197\u0011,\u0016c1\r,\u0006?\u0006*c6\f,c6\u00164\u000fTc\u0013&\u00013\n,\f&\u001b7\u0011,\u0016c+\u000b7\u0011,c6\f,c6\u00164\u000fTc\u0015\"\f \u0010&\n3\n,\f&\u001b7\u0011,\u0016c+\u000b7\u0011,c6\f,c6\u00164\u000fTc\f \u001c*\u000b3\u0014\"\u0001c+\u000b7\u0011,c6\f,c6\u00164\u000fTc\u00196\f+\u001d-\f*\u001b\"\f*\u0017-\u0019/\u001fc+\u000b7\u0011,c6\f,c6\u00164\u000fTc\b6\u001a/\u0011 \u0013&\u0001\"\u0014$X\u00100\f*\u0017X\r7\u0017X\r-\u000f4oX \u0017-\f&\u00167\f:\b&X\u00014\f:c6\f,c6\u00164\u000fTc\u00197\f&\u000b7\u001e6\u0014/X\n6\u0017=\u0004=\u0011X\r7\u0017X\r-\u000f4c<\u0006>\u0002-\u000f,cHoX\"\f7\u001d0\f0\r1\n,\u001f\"\f&X\n6\u0017=\u0004=\u0011X\r7\u0017X\r-\u000f4c<\u0006>\u0002-\u000f,cHoX\u00007\r+\u0017*\u00021\r,c\u000b2\u0014*\f&'\"\r7\u0017*\u0016'\u001d;'\"\r7\u0010&\u00167\u0011 \u00197\u00171\f!\u0014\u001cIc(\u00111\u000e9\u0011!c3\u0006!cP\"\u0019*\u001cjQx");
    }

    public static String L() {
        return oms_rk.L("\u0019\u0011\u0012\u0013}\u0017\u001c\u0001\u0011\u0006}\n\u001bc\u0018\u001b\u0014\u0010\t\u0010}\"(75&374 <721)!1");
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static int m715m(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex("userverification"));
    }

    public static byte L(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(f122535q))[0];
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static byte[] m717m(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(f122528b));
    }
}
