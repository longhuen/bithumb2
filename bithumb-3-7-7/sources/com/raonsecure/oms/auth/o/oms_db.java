package com.raonsecure.oms.auth.o;

import android.database.Cursor;
import com.raonsecure.oms.asm.context.FailAuthContext;

/* JADX INFO: loaded from: classes5.dex */
public class oms_db {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122479f = "pallettetbl";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f122480o = "g";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f122481s = "aaid";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f122482u = "r";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f122483v = "b";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f122484x = "seq";

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m668L(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex("aaid"));
    }

    public static short j(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex(f122480o));
    }

    public static short m(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex(f122483v));
    }

    public static String L() {
        return oms_pb.L("\u0018\n\u0013\b|\f\u001d\u001a\u0010\u001d|\u0011\u001ax\u0019\u0000\u0015\u000b\b\u000b|(=40=(,9,>4");
    }

    public static String m() {
        return FailAuthContext.L("\u0005I\u0003Z\u0012^fO\u0007Y\n^fk'w*~2o#o$wf3fz'r\";\u0004W\tYn\"o;\bT\u0012;\bN\nWj;5~7;\u000fU\u0012^\u0001^\u0014;\bT\u0012;\bN\nWj;4;\u0015S\tI\u0012;\bT\u0012;\bN\nWj;!;\u0015S\tI\u0012;\bT\u0012;\bN\nWj;$;\u0015S\tI\u0012;\bT\u0012;\bN\nWj;\u0005T\bH\u0012I\u0007R\bOfz'r\"D5~7D t4~/|(p#bf]\tI\u0003R\u0001UfP\u0003Bnz'r\"7fh#jo;\u0014^\u0000^\u0014^\bX\u0003Hfk(|2y*3'z/\u007fj;5~72fT\b;\u0002^\n^\u0012^fX\u0007H\u0005Z\u0002^o ");
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static short m667L(Cursor cursor) {
        return cursor.getShort(cursor.getColumnIndex(f122482u));
    }

    public static int L(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndex("seq"));
    }
}
