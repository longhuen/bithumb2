package com.raonsecure.common.history;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteTransactionListener;
import com.raonsecure.common.context.struct.CertInfo;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.common.pat_t;
import com.raonsecure.common.util.OPByteUtils;
import com.raonsecure.oms.asm.ASMConst;

/* JADX INFO: loaded from: classes4.dex */
public class OPHistoryDBHelper extends SQLiteOpenHelper {
    public static int ERR_INVALID_PARAM = -2;
    public static int ERR_NIDCN_ENCODE_FAIL = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f122094f = "HistoryDBHelper";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f122095n = "oms_history.db";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f122096u = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f122097e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f122098h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f122099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f122100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f122101r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f122102t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f122103v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f122104x;

    public OPHistoryDBHelper(Context context) {
        super(context, f122095n, (SQLiteDatabase.CursorFactory) null, 2);
        this.f122098h = "t_history";
        this.f122102t = "time";
        this.f122101r = "aaid";
        this.f122099p = "siteid";
        this.f122103v = "svcid";
        this.f122100q = ASMConst.ADDINFO_KEY_USERID;
        this.f122097e = "passcode";
        this.f122104x = "reserve";
    }

    private /* synthetic */ long m() {
        return System.currentTimeMillis();
    }

    public void beginTransaction(SQLiteDatabase sQLiteDatabase) {
        OnePassLogger.d(f122094f, pat_t.m("_1Z=S\u0000O5S'\\7I=R:"), CertInfo.m("\u0007\u0005\u0015\u0003\u0000"));
        if (sQLiteDatabase == null) {
            OnePassLogger.e(f122094f, pat_t.m("_1Z=S\u0000O5S'\\7I=R:"), CertInfo.m("\u0015\u0016Q\u001d\u0002T\u001f\u0001\u001d\u0018"));
            return;
        }
        String strM = pat_t.m("_1Z=S\u0000O5S'\\7I=R:");
        StringBuilder sbInsert = new StringBuilder().insert(0, CertInfo.m("\u001c+\u0015\u0016_\u001d\u001f \u0003\u0015\u001f\u0007\u0010\u0017\u0005\u001d\u001e\u001aY]Q\u001d\u0002TKT"));
        sbInsert.append(sQLiteDatabase.inTransaction());
        OnePassLogger.i(f122094f, strM, sbInsert.toString());
        if (!sQLiteDatabase.inTransaction()) {
            sQLiteDatabase.beginTransactionWithListenerNonExclusive(new SQLiteTransactionListener() { // from class: com.raonsecure.common.history.OPHistoryDBHelper.1
                @Override // android.database.sqlite.SQLiteTransactionListener
                public void onBegin() {
                }

                @Override // android.database.sqlite.SQLiteTransactionListener
                public void onCommit() {
                }

                @Override // android.database.sqlite.SQLiteTransactionListener
                public void onRollback() {
                }
            });
        }
        OnePassLogger.d(f122094f, pat_t.m("_1Z=S\u0000O5S'\\7I=R:"), CertInfo.m("\u0011\u001f\u0010"));
    }

    public void endTransaction(SQLiteDatabase sQLiteDatabase) {
        OnePassLogger.d(f122094f, CertInfo.m("\u0014\u001a\u0015 \u0003\u0015\u001f\u0007\u0010\u0017\u0005\u001d\u001e\u001a"), pat_t.m("'I5O "));
        if (sQLiteDatabase == null) {
            OnePassLogger.e(f122094f, CertInfo.m("\u0014\u001a\u0015 \u0003\u0015\u001f\u0007\u0010\u0017\u0005\u001d\u001e\u001a"), pat_t.m("Y6\u001d=NtS!Q8"));
            return;
        }
        String strM = CertInfo.m("\u0014\u001a\u0015 \u0003\u0015\u001f\u0007\u0010\u0017\u0005\u001d\u001e\u001a");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m("=S\u0000O5S'\\7I=R:\u001d=Nt"));
        sbInsert.append(sQLiteDatabase.inTransaction());
        OnePassLogger.i(f122094f, strM, sbInsert.toString());
        if (sQLiteDatabase.inTransaction()) {
            sQLiteDatabase.endTransaction();
        }
        OnePassLogger.d(f122094f, CertInfo.m("\u0014\u001a\u0015 \u0003\u0015\u001f\u0007\u0010\u0017\u0005\u001d\u001e\u001a"), pat_t.m("1S0"));
    }

    public long insert(String str, String str2, String str3, String str4, String str5) {
        int i7;
        OnePassLogger.d(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("'I5O "));
        if (OPByteUtils.isEmptyString(str2) || OPByteUtils.isEmptyString(str3) || OPByteUtils.isEmptyString(str4) || OPByteUtils.isEmptyString(str)) {
            OnePassLogger.e(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("=S\"\\8T0\u001d$\\&\\9Nt"));
            OnePassLogger.d(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("1S0"));
            i7 = ERR_INVALID_PARAM;
        } else {
            if (!OPByteUtils.isEmptyString(str5)) {
                m(false);
                SQLiteDatabase writableDatabase = getWritableDatabase();
                long jInsert = 0;
                try {
                    try {
                        ContentValues contentValues = new ContentValues();
                        long jM = m();
                        String strM = CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000");
                        StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m(" T9Xt\u0007t"));
                        sbInsert.append(jM);
                        OnePassLogger.i(f122094f, strM, sbInsert.toString());
                        contentValues.put(this.f122102t, Long.valueOf(jM));
                        contentValues.put(this.f122099p, str2);
                        contentValues.put(this.f122103v, str3);
                        contentValues.put(this.f122100q, str4);
                        contentValues.put(this.f122101r, str);
                        contentValues.put(this.f122097e, str5);
                        beginTransaction(writableDatabase);
                        jInsert = writableDatabase.insert(this.f122098h, null, contentValues);
                        String strM2 = CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000");
                        StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_t.m("=S'X&It\u0007t"));
                        sbInsert2.append(jInsert);
                        OnePassLogger.i(f122094f, strM2, sbInsert2.toString());
                        setTransactionSuccessful(writableDatabase);
                        contentValues.clear();
                    } catch (Exception e7) {
                        String strM3 = CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000");
                        StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_t.m("1E7X$I=R:\u001d=Nt"));
                        sbInsert3.append(e7.getMessage());
                        OnePassLogger.e(f122094f, strM3, sbInsert3.toString());
                    }
                    m(true);
                    OnePassLogger.d(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("1S0"));
                    return jInsert;
                } finally {
                    endTransaction(writableDatabase);
                    writableDatabase.close();
                }
            }
            OnePassLogger.e(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("M5N'^;Y1\u001d=NtS!Q8"));
            OnePassLogger.d(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("1S0"));
            i7 = ERR_INVALID_PARAM;
        }
        return i7;
    }

    public boolean isEnableSelect(String str, String str2, String str3, String str4, String str5) {
        OnePassLogger.d(f122094f, CertInfo.m("\u0002\u0011\u001d\u0011\u0012\u0000"), pat_t.m("'I5O "));
        boolean z7 = false;
        if (OPByteUtils.isEmptyString(str2) || OPByteUtils.isEmptyString(str3) || OPByteUtils.isEmptyString(str4) || OPByteUtils.isEmptyString(str)) {
            OnePassLogger.e(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("=S\"\\8T0\u001d$\\&\\9Nt"));
            OnePassLogger.d(f122094f, CertInfo.m("\u0018\u001a\u0002\u0011\u0003\u0000"), pat_t.m("1S0"));
            return false;
        }
        m(false);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        StringBuilder sbInsert = new StringBuilder().insert(0, CertInfo.m("\u0007\u0014\u0018\u0014\u0017\u0005T"));
        sbInsert.append(this.f122097e);
        sbInsert.append(pat_t.m("\u001d2O;Pt"));
        sbInsert.append(this.f122098h);
        sbInsert.append(CertInfo.m("T\u0006\u001c\u0014\u0006\u0014T"));
        sbInsert.append(this.f122101r);
        sbInsert.append(pat_t.m("\u001di\u001ds"));
        sbInsert.append(str);
        sbInsert.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert.append(this.f122099p);
        sbInsert.append(pat_t.m("\u001di\u001ds"));
        sbInsert.append(str2);
        sbInsert.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert.append(this.f122103v);
        sbInsert.append(pat_t.m("\u001di\u001ds"));
        sbInsert.append(str3);
        sbInsert.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert.append(this.f122100q);
        sbInsert.append(pat_t.m("\u001di\u001ds"));
        sbInsert.append(str4);
        sbInsert.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert.append(this.f122097e);
        sbInsert.append(pat_t.m("\u001di\u001ds"));
        sbInsert.append(str5);
        sbInsert.append(CertInfo.m("S"));
        Cursor cursorRawQuery = readableDatabase.rawQuery(sbInsert.toString(), null);
        if (cursorRawQuery != null && cursorRawQuery.getCount() > 0) {
            z7 = true;
        }
        readableDatabase.close();
        m(true);
        OnePassLogger.d(f122094f, pat_t.m("N1Q1^ "), CertInfo.m("\u0011\u001f\u0010"));
        return z7;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        OnePassLogger.d(f122094f, pat_t.m("R:~&X5I1"), CertInfo.m("\u0007\u0005\u0015\u0003\u0000"));
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m("7O1\\ XtI5_8Xt"));
        sbInsert.append(this.f122098h);
        sbInsert.append(CertInfo.m("\\"));
        sbInsert.append(this.f122102t);
        sbInsert.append(pat_t.m("tt\u001ai\u0011z\u0011otM&T9\\&DtV1DtS;ItS!Q8\u0011t"));
        sbInsert.append(this.f122101r);
        sbInsert.append(CertInfo.m("Q\u0000\u0014\f\u0005T\u001f\u001b\u0005T\u001f\u0001\u001d\u0018]T"));
        sbInsert.append(this.f122099p);
        sbInsert.append(pat_t.m("\u001d X,ItS;ItS!Q8\u0011t"));
        sbInsert.append(this.f122103v);
        sbInsert.append(CertInfo.m("Q\u0000\u0014\f\u0005T\u001f\u001b\u0005T\u001f\u0001\u001d\u0018]T"));
        sbInsert.append(this.f122100q);
        sbInsert.append(pat_t.m("tI1E \u0011t"));
        sbInsert.append(this.f122097e);
        sbInsert.append(CertInfo.m("Q\u0000\u0014\f\u0005T\u001f\u001b\u0005T\u001f\u0001\u001d\u0018]T"));
        sbInsert.append(this.f122104x);
        sbInsert.append(pat_t.m("tI1E \u0014o"));
        sQLiteDatabase.execSQL(sbInsert.toString());
        OnePassLogger.d(f122094f, CertInfo.m("\u001e\u001a2\u0006\u0014\u0015\u0005\u0011"), pat_t.m("1S0"));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        OnePassLogger.d(f122094f, CertInfo.m("\u001b\u001f!\u0001\u0013\u0003\u0015\u0015\u0011"), pat_t.m("'I5O "));
        String strM = CertInfo.m("\u001b\u001f!\u0001\u0013\u0003\u0015\u0015\u0011");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m(";Q0k1O'T;St\u0007t"));
        sbInsert.append(i7);
        sbInsert.append(CertInfo.m("XQ\u001a\u0014\u0003'\u0011\u0003\u0007\u0018\u001b\u001fTKT"));
        sbInsert.append(i8);
        OnePassLogger.i(f122094f, strM, sbInsert.toString());
        OnePassLogger.d(f122094f, pat_t.m(";S\u0001M3O5Y1"), CertInfo.m("\u0011\u001f\u0010"));
    }

    public void setTransactionSuccessful(SQLiteDatabase sQLiteDatabase) {
        OnePassLogger.d(f122094f, pat_t.m("N1I\u0000O5S'\\7I=R:n!^7X'N2H8"), CertInfo.m("\u0007\u0005\u0015\u0003\u0000"));
        if (sQLiteDatabase == null) {
            OnePassLogger.e(f122094f, pat_t.m("N1I\u0000O5S'\\7I=R:n!^7X'N2H8"), CertInfo.m("\u0015\u0016Q\u001d\u0002T\u001f\u0001\u001d\u0018"));
            return;
        }
        String strM = pat_t.m("N1I\u0000O5S'\\7I=R:n!^7X'N2H8");
        StringBuilder sbInsert = new StringBuilder().insert(0, CertInfo.m("\u001c+\u0015\u0016_\u001d\u001f \u0003\u0015\u001f\u0007\u0010\u0017\u0005\u001d\u001e\u001aY]Q\u001d\u0002T"));
        sbInsert.append(sQLiteDatabase.inTransaction());
        OnePassLogger.i(f122094f, strM, sbInsert.toString());
        if (sQLiteDatabase.inTransaction()) {
            sQLiteDatabase.setTransactionSuccessful();
        }
        OnePassLogger.d(f122094f, pat_t.m("N1I\u0000O5S'\\7I=R:n!^7X'N2H8"), CertInfo.m("\u0011\u001f\u0010"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v3 */
    public void udpateInfo(String str, String str2, String str3, String str4, int i7) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        String str5;
        String str6;
        String str7;
        String str8;
        OnePassLogger.d(f122094f, pat_t.m("H0M5I1t:[;"), CertInfo.m("\u0007\u0005\u0015\u0003\u0000"));
        String strM = pat_t.m("H0M5I1t:[;");
        StringBuilder sbInsert = new StringBuilder().insert(0, CertInfo.m("\u0012\u001c\u0014\u0017\u001aT\u0012\u001b\u0004\u001a\u0005TKT"));
        sbInsert.append(i7);
        OnePassLogger.i(f122094f, strM, sbInsert.toString());
        if (OPByteUtils.isEmptyString(str2) || OPByteUtils.isEmptyString(str3) || OPByteUtils.isEmptyString(str4) || OPByteUtils.isEmptyString(str)) {
            OnePassLogger.e(f122094f, pat_t.m("H0M5I1t:[;"), CertInfo.m("\u001d\u001f\u0002\u0010\u0018\u0018\u0010Q\u0004\u0010\u0006\u0010\u0019\u0002T"));
            OnePassLogger.d(f122094f, pat_t.m("H0M5I1t:[;"), CertInfo.m("\u0011\u001f\u0010"));
            return;
        }
        m(false);
        StringBuilder sbInsert2 = new StringBuilder().insert(0, this.f122101r);
        sbInsert2.append(pat_t.m("\u001di\u001ds"));
        sbInsert2.append(str);
        sbInsert2.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert2.append(this.f122099p);
        sbInsert2.append(pat_t.m("\u001di\u001ds"));
        sbInsert2.append(str2);
        sbInsert2.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert2.append(this.f122103v);
        sbInsert2.append(pat_t.m("\u001di\u001ds"));
        sbInsert2.append(str3);
        sbInsert2.append(CertInfo.m("VT\u0010\u001a\u0015T"));
        sbInsert2.append(this.f122100q);
        sbInsert2.append(pat_t.m("\u001di\u001ds"));
        sbInsert2.append(str4);
        sbInsert2.append(CertInfo.m("S"));
        String string = sbInsert2.toString();
        StringBuilder sbInsert3 = new StringBuilder().insert(0, this.f122102t);
        sbInsert3.append(pat_t.m("ty\u0011n\u0017"));
        String string2 = sbInsert3.toString();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursorQuery = readableDatabase.query(this.f122098h, null, string, null, null, null, string2);
        String str9 = "1S0";
        String str10 = "\u0004\u0010\u0001\u0015\u0005\u00118\u001a\u0017\u001b";
        if (cursorQuery == null) {
            OnePassLogger.w(f122094f, CertInfo.m("\u0004\u0010\u0001\u0015\u0005\u00118\u001a\u0017\u001b"), pat_t.m("^!O'R&\u001d=NtS!Q8"));
            OnePassLogger.d(f122094f, CertInfo.m("\u0004\u0010\u0001\u0015\u0005\u00118\u001a\u0017\u001b"), pat_t.m("1S0"));
            return;
        }
        SQLiteDatabase count = cursorQuery.getCount();
        if (count <= i7) {
            return;
        }
        cursorQuery.getCount();
        try {
            try {
                try {
                    beginTransaction(readableDatabase);
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(this.f122102t);
                    int i8 = 1;
                    while (cursorQuery.moveToNext()) {
                        String strM2 = CertInfo.m(str10);
                        str5 = str9;
                        try {
                            str6 = str10;
                            try {
                                SQLiteDatabase sQLiteDatabase2 = readableDatabase;
                                try {
                                    StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_t.m(" T9Xt\u0007t"));
                                    sbInsert4.append(cursorQuery.getLong(columnIndexOrThrow));
                                    OnePassLogger.i(f122094f, strM2, sbInsert4.toString());
                                    int i9 = i8 + 1;
                                    if (i8 > i7) {
                                        long j7 = cursorQuery.getLong(columnIndexOrThrow);
                                        StringBuilder sbInsert5 = new StringBuilder().insert(0, this.f122101r);
                                        sbInsert5.append(CertInfo.m("QIQS"));
                                        sbInsert5.append(str);
                                        sbInsert5.append(pat_t.m("\u001at\\:Yt"));
                                        sbInsert5.append(this.f122099p);
                                        sbInsert5.append(CertInfo.m("QIQS"));
                                        sbInsert5.append(str2);
                                        sbInsert5.append(pat_t.m("\u001at\\:Yt"));
                                        sbInsert5.append(this.f122103v);
                                        sbInsert5.append(CertInfo.m("QIQS"));
                                        str7 = str3;
                                        sbInsert5.append(str7);
                                        sbInsert5.append(pat_t.m("\u001at\\:Yt"));
                                        sbInsert5.append(this.f122100q);
                                        sbInsert5.append(CertInfo.m("QIQS"));
                                        str8 = str4;
                                        sbInsert5.append(str8);
                                        sbInsert5.append(pat_t.m("\u001at\\:Yt"));
                                        sbInsert5.append(this.f122102t);
                                        sbInsert5.append(CertInfo.m("QIQS"));
                                        sbInsert5.append(j7);
                                        sbInsert5.append(pat_t.m("s"));
                                        sQLiteDatabase = sQLiteDatabase2;
                                        try {
                                            sQLiteDatabase.delete(this.f122098h, sbInsert5.toString(), null);
                                        } catch (Exception e7) {
                                            e = e7;
                                            String strM3 = CertInfo.m(str6);
                                            StringBuilder sbInsert6 = new StringBuilder().insert(0, pat_t.m("1E7X$I=Rt\u0007t"));
                                            sbInsert6.append(e.toString());
                                            OnePassLogger.e(f122094f, strM3, sbInsert6.toString());
                                            cursorQuery.close();
                                            setTransactionSuccessful(sQLiteDatabase);
                                            endTransaction(sQLiteDatabase);
                                            sQLiteDatabase.close();
                                            m(true);
                                            OnePassLogger.d(f122094f, CertInfo.m(str6), pat_t.m(str5));
                                        }
                                    } else {
                                        str7 = str3;
                                        str8 = str4;
                                        sQLiteDatabase = sQLiteDatabase2;
                                    }
                                    str9 = str5;
                                    str10 = str6;
                                    SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase;
                                    i8 = i9;
                                    readableDatabase = sQLiteDatabase3;
                                } catch (Exception e8) {
                                    e = e8;
                                    sQLiteDatabase = sQLiteDatabase2;
                                } catch (Throwable th) {
                                    th = th;
                                    count = sQLiteDatabase2;
                                    cursorQuery.close();
                                    setTransactionSuccessful(count);
                                    endTransaction(count);
                                    count.close();
                                    throw th;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteDatabase = readableDatabase;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            sQLiteDatabase = readableDatabase;
                            str6 = str10;
                            String strM32 = CertInfo.m(str6);
                            StringBuilder sbInsert62 = new StringBuilder().insert(0, pat_t.m("1E7X$I=Rt\u0007t"));
                            sbInsert62.append(e.toString());
                            OnePassLogger.e(f122094f, strM32, sbInsert62.toString());
                            cursorQuery.close();
                            setTransactionSuccessful(sQLiteDatabase);
                            endTransaction(sQLiteDatabase);
                            sQLiteDatabase.close();
                            m(true);
                            OnePassLogger.d(f122094f, CertInfo.m(str6), pat_t.m(str5));
                        }
                    }
                    sQLiteDatabase = readableDatabase;
                    str5 = str9;
                    str6 = str10;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                count = readableDatabase;
            }
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase = readableDatabase;
            str5 = str9;
        }
        cursorQuery.close();
        setTransactionSuccessful(sQLiteDatabase);
        endTransaction(sQLiteDatabase);
        sQLiteDatabase.close();
        m(true);
        OnePassLogger.d(f122094f, CertInfo.m(str6), pat_t.m(str5));
    }

    private synchronized /* synthetic */ void m(boolean z7) {
        OnePassLogger.d(f122094f, pat_t.m("H$Y5I1u1\\0X&"), CertInfo.m("\u0007\u0005\u0015\u0003\u0000"));
        OnePassLogger.d(f122094f, pat_t.m("H$Y5I1u1\\0X&"), CertInfo.m("\u0011\u001f\u0010"));
    }
}
