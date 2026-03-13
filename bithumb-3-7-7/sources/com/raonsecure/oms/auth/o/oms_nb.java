package com.raonsecure.oms.auth.o;

import android.database.Cursor;
import com.raonsecure.oms.asm.o.oms_ug;

/* JADX INFO: loaded from: classes5.dex */
public class oms_nb {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122523f = "cert";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f122524s = "seq";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f122525u = "certtble";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f122526x = "aaid";

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m707L(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex("aaid"));
    }

    public static byte[] m(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(f122523f));
    }

    public static String L() {
        return oms_ug.L("\u0007+\u00018\u0010<d-\u0005;\b<d\u001a!\u000b0\r&\u0015!YlY%\u0018-\u001dd;\b6\u0006Q}Pd7\u000b-d7\u00115\bY\u00076\n*\u0010+\u00050\n-d\u0018%\u0010 &\"\u00166\u001c-\u001e*\u0012!\u0000d+\u0001?\u0001+\u00017\u0007<\u0017Y%\f0\u0011!\u00170\u0010'\u00180\u00166\r&\u0015l\u0018%\u0010 Pd6\nY\u0000<\b<\u0010<d:\u0005*\u00078\u0000<h\n!\bd0\n-\u0001>\u0001+d7\u000b-d7\u00115\bUd\u001a!\u000b0Y\u00065\u000b;d7\u000b-d7\u00115\bUd:\u000b7\u0017-\u00168\r7\u0010Y7\b(\u00100\u001c\u001b\u00181\r+\u0010*\u001d!\u0001\u001b\u001a!\u000b0\r&\u0015\u001bHd)\u00160\t8\u0016 d2\u0001 dQ%\u0018-\u001dhY7\u001c5PmB");
    }

    public static String m() {
        return oms_ug.L("=\u00166\u0014Y\u00108\u00065\u0001Y\r?d<\u001c0\u0017-\u0017Y'\u001c6\r0\u001b(\u001c");
    }

    public static int L(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex("seq"));
    }
}
