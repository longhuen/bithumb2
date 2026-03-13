package com.raon.lockmodule.core;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.raon.lockmodule.g.pat_ob;
import com.raonsecure.common.logger.OnePassLogger;
import com.xshield.dc;
import java.util.ArrayList;
import kotlin.text.S;

/* JADX INFO: loaded from: classes4.dex */
public class pat_sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f121886a = "PATTERN_INDEX";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f121887c = "PATTERN_SR";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f121888g = "PATTERN_TIME";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f121889i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f121890j = "PATTERN_HASH";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f121891l = "PATTERN_RESOLVE3";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f121892m = "PATTERN_RESOLVE2";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f121893o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f121894p = "PATTERN_WRONG";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f121895q = "PATTERN_ID";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f121896v = "DBManager";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f121897w = "PatternLockDB.db";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f121898y = "PATTERN_RESOLVE1";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f121899z = "PATTERN_LOCK";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SQLiteDatabase f121900h;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private pat_ba f121901n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f121902r;

    public pat_sa(Context context) {
        String strH = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strM996, strH);
        this.f121902r = context;
        OnePassLogger.d(strM996, strM996, pat_ob.H("\u0017$\u0016"));
    }

    private /* synthetic */ pat_sa H() throws SQLException {
        String strH = pat_ob.H("%\u0002/\u001c");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        try {
            pat_ba pat_baVar = new pat_ba(this.f121902r);
            this.f121901n = pat_baVar;
            this.f121900h = pat_baVar.getWritableDatabase();
            OnePassLogger.d(strM996, pat_ob.H("%\u0002/\u001c"), pat_ob.H("\u0017$\u0016"));
            return this;
        } catch (Exception e7) {
            String strH3 = pat_ob.H("%\u0002/\u001c");
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
            sbInsert.append(e7.getMessage());
            OnePassLogger.e(strM996, strH3, sbInsert.toString());
            OnePassLogger.e(strM996, pat_ob.H("%\u0002/\u001c"), dc.m990(1111846161));
            OnePassLogger.d(strM996, pat_ob.H("%\u0002/\u001c"), pat_ob.H("\u0017$\u0016"));
            return null;
        }
    }

    public void A() {
        String strH = pat_ob.H("(\u0017-\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001c");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        if (this.f121900h == null) {
            OnePassLogger.e(strM996, pat_ob.H("(\u0017-\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001c"), pat_ob.H("'-9\u0003\u0006\u001b>\u0017\u000e\u0010j\u001b9R$\u0007&\u001e"));
            return;
        }
        String strH3 = pat_ob.H("(\u0017-\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001c");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("'-.\u0010d\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001cb[j\u001b9RpR"));
        sbInsert.append(this.f121900h.inTransaction());
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        if (!this.f121900h.inTransaction()) {
            this.f121900h.beginTransactionWithListenerNonExclusive(new pat_ia(this));
        }
        OnePassLogger.d(strM996, pat_ob.H("(\u0017-\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001c"), pat_ob.H("\u0017$\u0016"));
    }

    public void D() {
        String strH = pat_ob.H("\u0000/\u001f%\u0004/3&\u001e\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        OnePassLogger.i(strM996, pat_ob.H("\u0000/\u001f%\u0004/3&\u001e\u000e\u0013>\u0013"), pat_ob.H("뒃렗둮j댂윾텂j쵺깺혦"));
        try {
            for (pat_ob pat_obVar : m461H()) {
                boolean zM463H = m463H(pat_obVar.m467H());
                String strH3 = pat_ob.H("\u0000/\u001f%\u0004/3&\u001e\u000e\u0013>\u0013");
                StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u0018\u0017'\u001d<\u0017j6+\u0006+Z"));
                sbInsert.append(pat_obVar.M());
                sbInsert.append(pat_ob.H("cRpR"));
                sbInsert.append(zM463H);
                OnePassLogger.i(strM996, strH3, sbInsert.toString());
            }
        } catch (Exception e7) {
            String strH4 = pat_ob.H("\u0000/\u001f%\u0004/3&\u001e\u000e\u0013>\u0013");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(strM996, strH4, sbInsert2.toString());
            OnePassLogger.e(strM996, pat_ob.H("\u0000/\u001f%\u0004/3&\u001e\u000e\u0013>\u0013"), dc.m990(1111846489));
        }
        OnePassLogger.d(strM996, pat_ob.H("\u0000/\u001f%\u0004/3&\u001e\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
    }

    public void F() {
        String strH = pat_ob.H("9\u0017>&8\u0013$\u0001+\u0011>\u001b%\u001c\u0019\u0007)\u0011/\u00019\u0014?\u001e");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        if (this.f121900h == null) {
            OnePassLogger.e(strM996, pat_ob.H("9\u0017>&8\u0013$\u0001+\u0011>\u001b%\u001c\u0019\u0007)\u0011/\u00019\u0014?\u001e"), pat_ob.H(".\u0010j\u001b9R$\u0007&\u001e"));
            return;
        }
        String strH3 = pat_ob.H("9\u0017>&8\u0013$\u0001+\u0011>\u001b%\u001c\u0019\u0007)\u0011/\u00019\u0014?\u001e");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("'-.\u0010d\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001cb[j\u001b9R"));
        sbInsert.append(this.f121900h.inTransaction());
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        if (this.f121900h.inTransaction()) {
            this.f121900h.setTransactionSuccessful();
        }
        OnePassLogger.d(strM996, pat_ob.H("9\u0017>&8\u0013$\u0001+\u0011>\u001b%\u001c\u0019\u0007)\u0011/\u00019\u0014?\u001e"), pat_ob.H("\u0017$\u0016"));
    }

    public boolean M(String str) {
        String strH = pat_ob.H("\u0016+\u0006+72\u001b9\u0006");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        String strM9962 = dc.m996(-61622046);
        try {
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        if (!m459H()) {
                            H();
                        }
                        SQLiteDatabase sQLiteDatabase = this.f121900h;
                        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("9\u0017&\u0017)\u0006j\"\u000b&\u001e7\u0018<\u0015&\u0003?\u000fR,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001R=\u001a/\u0000/R\u001a3\u001e&\u000f \u0004-\u00036wP"));
                        sbInsert.append(str);
                        sbInsert.append(S.f144673b);
                        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sbInsert.toString(), null);
                        cursorRawQuery.moveToFirst();
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_TIME"));
                        if (string == null || string.isEmpty()) {
                            m458H();
                            OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
                            return false;
                        }
                        OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
                        m458H();
                        return true;
                    }
                } catch (CursorIndexOutOfBoundsException e7) {
                    String strH3 = pat_ob.H("\u0016+\u0006+72\u001b9\u0006");
                    StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("1?\u00009\u001d8;$\u0016/\n\u0005\u0007>=,0%\u0007$\u0016972\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                    sbInsert2.append(e7.getMessage());
                    OnePassLogger.e(strM996, strH3, sbInsert2.toString());
                    OnePassLogger.e(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), strM9962);
                    OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
                    m458H();
                    return false;
                } catch (Exception e8) {
                    OnePassLogger.e(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), e8.getMessage());
                    OnePassLogger.e(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), strM9962);
                    OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
                    m458H();
                    return false;
                }
            }
            OnePassLogger.e(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("!\u00173R#\u0016j\u001b9R$\u0007&\u001e"));
            OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
            m458H();
            return false;
        } catch (Throwable th) {
            m458H();
            throw th;
        }
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    private /* synthetic */ void m458H() {
        String strH = pat_ob.H("\u0011&\u001d9\u0017");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        try {
            if (this.f121900h.isOpen()) {
                this.f121901n.close();
            }
        } catch (Exception e7) {
            String strH3 = pat_ob.H("\u0011&\u001d9\u0017");
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
            sbInsert.append(e7.getMessage());
            OnePassLogger.e(strM996, strH3, sbInsert.toString());
            OnePassLogger.e(strM996, pat_ob.H("\u0011&\u001d9\u0017"), dc.m996(-61621694));
        }
        OnePassLogger.d(strM996, pat_ob.H("\u0011&\u001d9\u0017"), pat_ob.H("\u0017$\u0016"));
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    private /* synthetic */ boolean m459H() {
        SQLiteDatabase sQLiteDatabase = this.f121900h;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public ArrayList<pat_ob> m461H() {
        String strH = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        ArrayList<pat_ob> arrayList = new ArrayList<>();
        try {
            try {
                if (!m459H()) {
                    H();
                }
                Cursor cursorRawQuery = this.f121900h.rawQuery(pat_ob.H("\u0001/\u001e/\u0011>R`R,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001I"), null);
                while (cursorRawQuery.moveToNext()) {
                    int i7 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("PATTERN_INDEX"));
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_HASH"));
                    String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_SR"));
                    int i8 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("PATTERN_WRONG"));
                    String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_TIME"));
                    String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE1"));
                    String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE2"));
                    String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE3"));
                    String string7 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_ID"));
                    Cursor cursor = cursorRawQuery;
                    arrayList.add(new pat_ob(i7, string7, string, string2, i8, string3, string4, string5, string6));
                    String strH3 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u000e0\u000e\u0013>\u0013j\u001b$\u0016/\nj\u001b9R"));
                    sbInsert.append(i7);
                    OnePassLogger.i(strM996, strH3, sbInsert.toString());
                    String strH4 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("!\u001736\b6+\u0006+R#\u0016j\u001b9R"));
                    sbInsert2.append(string7);
                    OnePassLogger.i(strM996, strH4, sbInsert2.toString());
                    String strH5 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u00023\u0019:j\u001b9R"));
                    sbInsert3.append(string);
                    OnePassLogger.i(strM996, strH5, sbInsert3.toString());
                    String strH6 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u0019 j\u001b9R"));
                    sbInsert4.append(string2);
                    OnePassLogger.i(strM996, strH6, sbInsert4.toString());
                    String strH7 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_ob.H("\u00058\u001d$\u0015j\u0011%\u0007$\u0006j\u001b9R"));
                    sbInsert5.append(i8);
                    OnePassLogger.i(strM996, strH7, sbInsert5.toString());
                    String strH8 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert6 = new StringBuilder().insert(0, pat_ob.H(">\u001b'\u0017j\u001b9R"));
                    sbInsert6.append(string3);
                    OnePassLogger.i(strM996, strH8, sbInsert6.toString());
                    String strH9 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert7 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fCj\u001b9R"));
                    sbInsert7.append(string4);
                    OnePassLogger.i(strM996, strH9, sbInsert7.toString());
                    String strH10 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert8 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000f@j\u001b9R"));
                    sbInsert8.append(string5);
                    OnePassLogger.i(strM996, strH10, sbInsert8.toString());
                    String strH11 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                    StringBuilder sbInsert9 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fAj\u001b9R"));
                    sbInsert9.append(string6);
                    OnePassLogger.i(strM996, strH11, sbInsert9.toString());
                    cursorRawQuery = cursor;
                }
                m458H();
                OnePassLogger.d(strM996, pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                return arrayList;
            } catch (Exception e7) {
                String strH12 = pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013");
                StringBuilder sbInsert10 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                sbInsert10.append(e7.getMessage());
                OnePassLogger.e(strM996, strH12, sbInsert10.toString());
                OnePassLogger.e(strM996, pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013"), pat_ja.f121858e);
                OnePassLogger.d(strM996, pat_ob.H("-\u0017>3&\u001e\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                m458H();
                return null;
            }
        } catch (Throwable th) {
            m458H();
            throw th;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    private /* synthetic */ boolean M(String str, String str2, String str3, int i7, String str4, String str5, String str6, String str7) throws Throwable {
        String str8;
        String str9;
        String str10;
        ContentValues contentValues;
        String strH = pat_ob.H("?\u0002.\u0013>\u0017");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        if (str != null && !str.isEmpty()) {
            if (!str2.equals("")) {
                if (str3.equals("")) {
                    OnePassLogger.w(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0017$\u0011\u0019 j\u001b9R$\u0007&\u001e"));
                    OnePassLogger.d(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0017$\u0016"));
                    return false;
                }
                if (i7 < 0) {
                    String strH3 = pat_ob.H("?\u0002.\u0013>\u0017");
                    StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("=\u0000%\u001c-1$\u0006j\u001b9R"));
                    sbInsert.append(i7);
                    OnePassLogger.w(strM996, strH3, sbInsert.toString());
                    OnePassLogger.d(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0017$\u0016"));
                    return false;
                }
                String strH4 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u000e0\u000e\u0013>\u0013j\u0019/\u000b#\u0016j\u001b9R"));
                sbInsert2.append(str);
                OnePassLogger.i(strM996, strH4, sbInsert2.toString());
                String strH5 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u00023\u0019:j\u001b9R"));
                sbInsert3.append(str2);
                OnePassLogger.i(strM996, strH5, sbInsert3.toString());
                String strH6 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u0019 j\u001b9R"));
                sbInsert4.append(str3);
                OnePassLogger.i(strM996, strH6, sbInsert4.toString());
                String strH7 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_ob.H("\u00058\u001d$\u0015j\u0011%\u0007$\u0006j\u001b9R"));
                sbInsert5.append(i7);
                OnePassLogger.i(strM996, strH7, sbInsert5.toString());
                String strH8 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert6 = new StringBuilder().insert(0, pat_ob.H(">\u001b'\u0017j\u001b9R"));
                sbInsert6.append(str4);
                OnePassLogger.i(strM996, strH8, sbInsert6.toString());
                String strH9 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert7 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fCj\u001b9R"));
                sbInsert7.append(str5);
                OnePassLogger.i(strM996, strH9, sbInsert7.toString());
                String strH10 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert8 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000f@j\u001b9R"));
                sbInsert8.append(str6);
                OnePassLogger.i(strM996, strH10, sbInsert8.toString());
                String strH11 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert9 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fAj\u001b9R"));
                sbInsert9.append(str7);
                OnePassLogger.i(strM996, strH11, sbInsert9.toString());
                try {
                    try {
                        try {
                            if (!m459H()) {
                                H();
                            }
                            A();
                            contentValues = new ContentValues();
                            str9 = "\u0017$\u0016";
                            str8 = "?\u0002.\u0013>\u0017";
                            try {
                                contentValues.put("PATTERN_INDEX", (Integer) (-1));
                                contentValues.put("PATTERN_HASH", str2);
                                contentValues.put("PATTERN_SR", str3);
                                contentValues.put("PATTERN_WRONG", Integer.valueOf(i7));
                                contentValues.put("PATTERN_TIME", str4);
                                contentValues.put("PATTERN_RESOLVE1", str5);
                                contentValues.put("PATTERN_RESOLVE2", str6);
                                contentValues.put("PATTERN_RESOLVE3", str7);
                            } catch (Exception e7) {
                                e = e7;
                            }
                        } catch (Throwable th) {
                            th = th;
                            M();
                            m458H();
                            throw th;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        str8 = "?\u0002.\u0013>\u0017";
                        str9 = "\u0017$\u0016";
                        str10 = strM996;
                    }
                    try {
                        SQLiteDatabase sQLiteDatabase = this.f121900h;
                        StringBuilder sbInsert10 = new StringBuilder().insert(0, pat_ob.H("\"\u000b&\u001e7\u0018<\u0015;\u000eO"));
                        sbInsert10.append(str);
                        sQLiteDatabase.update(f121899z, contentValues, sbInsert10.toString(), null);
                        F();
                        M();
                        m458H();
                        OnePassLogger.d(strM996, pat_ob.H(str8), pat_ob.H(str9));
                        return true;
                    } catch (Exception e9) {
                        e = e9;
                        str10 = strM996;
                        String strH12 = pat_ob.H(str8);
                        StringBuilder sbInsert11 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                        sbInsert11.append(e.getMessage());
                        OnePassLogger.e(str10, strH12, sbInsert11.toString());
                        OnePassLogger.e(str10, pat_ob.H(str8), pat_ja.f121857c);
                        OnePassLogger.d(str10, pat_ob.H(str8), pat_ob.H(str9));
                        M();
                        m458H();
                        return false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    M();
                    m458H();
                    throw th;
                }
            }
            OnePassLogger.w(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0017$\u0011\u0002\u00139\u001aj\u001b9R$\u0007&\u001e"));
            OnePassLogger.d(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0017$\u0016"));
            return false;
        }
        OnePassLogger.w(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0019/\u000b#\u0016j\u001b9R$\u0007&\u001e"));
        OnePassLogger.d(strM996, pat_ob.H("?\u0002.\u0013>\u0017"), pat_ob.H("\u0017$\u0016"));
        return false;
    }

    public pat_ob H(int i7) {
        pat_ob pat_obVar;
        String string;
        String strH = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        String strH3 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u001b$\u0016/\nj\u001b9R"));
        sbInsert.append(i7);
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        String strM9962 = dc.m996(-61622046);
        try {
            try {
                if (i7 < 0) {
                    String strH4 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u001b$\u0016/\nj\u001b9R"));
                    sbInsert2.append(i7);
                    OnePassLogger.w(strM996, strH4, sbInsert2.toString());
                    OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    return null;
                }
                if (!m459H()) {
                    H();
                }
                SQLiteDatabase sQLiteDatabase = this.f121900h;
                StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u0001/\u001e/\u0011>R`R,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001R=\u001a/\u0000/R\u001a3\u001e&\u000f \u0004-\u0003<\u000e7\u0012O"));
                sbInsert3.append(i7);
                sbInsert3.append(pat_ob.H("I"));
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sbInsert3.toString(), null);
                if (!cursorRawQuery.moveToFirst()) {
                    OnePassLogger.i(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0011?\u00009\u001d8R#\u0001j\u0017'\u0002>\u000b"));
                    return null;
                }
                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_HASH"));
                String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_SR"));
                String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_TIME"));
                int i8 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("PATTERN_WRONG"));
                String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE1"));
                String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE2"));
                String string7 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE3"));
                try {
                    string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_ID"));
                    pat_obVar = null;
                } catch (CursorIndexOutOfBoundsException e7) {
                    e = e7;
                    pat_obVar = null;
                } catch (Exception e8) {
                    e = e8;
                    pat_obVar = null;
                }
                try {
                    pat_ob pat_obVar2 = new pat_ob(i7, string, string2, string3, i8, string4, string5, string6, string7);
                    String strH5 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u000e0\u000e\u0013>\u0013j\u001b$\u0016/\nj\u001b9R"));
                    sbInsert4.append(i7);
                    OnePassLogger.i(strM996, strH5, sbInsert4.toString());
                    String strH6 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_ob.H("!\u001736\b6+\u0006+R#\u0016j\u001b9R"));
                    sbInsert5.append(string);
                    OnePassLogger.i(strM996, strH6, sbInsert5.toString());
                    String strH7 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert6 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u00023\u0019:j\u001b9R"));
                    sbInsert6.append(string2);
                    OnePassLogger.i(strM996, strH7, sbInsert6.toString());
                    String strH8 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert7 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u0019 j\u001b9R"));
                    sbInsert7.append(string3);
                    OnePassLogger.i(strM996, strH8, sbInsert7.toString());
                    String strH9 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert8 = new StringBuilder().insert(0, pat_ob.H("\u00058\u001d$\u0015j\u0011%\u0007$\u0006j\u001b9R"));
                    sbInsert8.append(i8);
                    OnePassLogger.i(strM996, strH9, sbInsert8.toString());
                    String strH10 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert9 = new StringBuilder().insert(0, pat_ob.H(">\u001b'\u0017j\u001b9R"));
                    sbInsert9.append(string4);
                    OnePassLogger.i(strM996, strH10, sbInsert9.toString());
                    String strH11 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert10 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fCj\u001b9R"));
                    sbInsert10.append(string5);
                    OnePassLogger.i(strM996, strH11, sbInsert10.toString());
                    String strH12 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert11 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000f@j\u001b9R"));
                    sbInsert11.append(string6);
                    OnePassLogger.i(strM996, strH12, sbInsert11.toString());
                    String strH13 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert12 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fAj\u001b9R"));
                    sbInsert12.append(string7);
                    OnePassLogger.i(strM996, strH13, sbInsert12.toString());
                    m458H();
                    OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    return pat_obVar2;
                } catch (CursorIndexOutOfBoundsException e9) {
                    e = e9;
                    String strH14 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert13 = new StringBuilder().insert(0, pat_ob.H("1?\u00009\u001d8;$\u0016/\n\u0005\u0007>=,0%\u0007$\u0016972\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                    sbInsert13.append(e.getMessage());
                    OnePassLogger.e(strM996, strH14, sbInsert13.toString());
                    OnePassLogger.e(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), strM9962);
                    OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    return pat_obVar;
                } catch (Exception e10) {
                    e = e10;
                    String strH15 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert14 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                    sbInsert14.append(e.getMessage());
                    OnePassLogger.e(strM996, strH15, sbInsert14.toString());
                    OnePassLogger.e(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), strM9962);
                    OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    return pat_obVar;
                }
            } finally {
                m458H();
            }
        } catch (CursorIndexOutOfBoundsException e11) {
            e = e11;
            pat_obVar = null;
        } catch (Exception e12) {
            e = e12;
            pat_obVar = null;
        }
    }

    public boolean M(int i7) {
        String strH = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        String strH3 = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u001b$\u0016/\nj\u001b9R"));
        sbInsert.append(i7);
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        try {
            try {
            } catch (Exception e7) {
                String strH4 = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
                StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                sbInsert2.append(e7.getMessage());
                OnePassLogger.e(strM996, strH4, sbInsert2.toString());
                OnePassLogger.e(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ja.f121870r);
                OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
            }
            if (i7 < 0) {
                String strH5 = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
                StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u001b$\u0016/\nj\u001b9R"));
                sbInsert3.append(i7);
                OnePassLogger.w(strM996, strH5, sbInsert3.toString());
                OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                return false;
            }
            if (!m459H()) {
                H();
            }
            A();
            SQLiteDatabase sQLiteDatabase = this.f121900h;
            StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u0016/\u001e/\u0006/R,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001R=\u001a/\u0000/R\u001a3\u001e&\u000f \u0004-\u0003<\u000e7\u0012O"));
            sbInsert4.append(i7);
            sbInsert4.append(pat_ob.H("I"));
            sQLiteDatabase.execSQL(sbInsert4.toString());
            F();
            M();
            m458H();
            OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
            return true;
        } finally {
            M();
            m458H();
        }
    }

    public pat_ob H(String str) throws Throwable {
        String strH = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        String strH3 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u0003\u0016j\u001b9R"));
        sbInsert.append(str);
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        String strM9962 = dc.m996(-61622046);
        try {
            try {
                if (str != null) {
                    try {
                        if (!str.isEmpty()) {
                            if (!m459H()) {
                                H();
                            }
                            SQLiteDatabase sQLiteDatabase = this.f121900h;
                            StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u0001/\u001e/\u0011>R`R,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001R=\u001a/\u0000/R\u001a3\u001e&\u000f \u0004-\u00036wP"));
                            sbInsert2.append(str);
                            sbInsert2.append(S.f144673b);
                            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sbInsert2.toString(), null);
                            if (!cursorRawQuery.moveToFirst()) {
                                OnePassLogger.i(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0011?\u00009\u001d8R#\u0001j\u0017'\u0002>\u000b"));
                                m458H();
                                return null;
                            }
                            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_HASH"));
                            String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_SR"));
                            String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_TIME"));
                            int i7 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("PATTERN_WRONG"));
                            String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE1"));
                            String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE2"));
                            String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_RESOLVE3"));
                            String string7 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_ID"));
                            int i8 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("PATTERN_INDEX"));
                            pat_ob pat_obVar = new pat_ob(i8, string7, string, string2, i7, string3, string4, string5, string6);
                            String strH4 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u000e0\u000e\u0013>\u0013j\u001b$\u0016/\nj\u001b9R"));
                            sbInsert3.append(i8);
                            OnePassLogger.i(strM996, strH4, sbInsert3.toString());
                            String strH5 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("!\u001736\b6+\u0006+R#\u0016j\u001b9R"));
                            sbInsert4.append(string7);
                            OnePassLogger.i(strM996, strH5, sbInsert4.toString());
                            String strH6 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u00023\u0019:j\u001b9R"));
                            sbInsert5.append(string);
                            OnePassLogger.i(strM996, strH6, sbInsert5.toString());
                            String strH7 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert6 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u0019 j\u001b9R"));
                            sbInsert6.append(string2);
                            OnePassLogger.i(strM996, strH7, sbInsert6.toString());
                            String strH8 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert7 = new StringBuilder().insert(0, pat_ob.H("\u00058\u001d$\u0015j\u0011%\u0007$\u0006j\u001b9R"));
                            sbInsert7.append(i7);
                            OnePassLogger.i(strM996, strH8, sbInsert7.toString());
                            String strH9 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert8 = new StringBuilder().insert(0, pat_ob.H(">\u001b'\u0017j\u001b9R"));
                            sbInsert8.append(string3);
                            OnePassLogger.i(strM996, strH9, sbInsert8.toString());
                            String strH10 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert9 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fCj\u001b9R"));
                            sbInsert9.append(string4);
                            OnePassLogger.i(strM996, strH10, sbInsert9.toString());
                            String strH11 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert10 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000f@j\u001b9R"));
                            sbInsert10.append(string5);
                            OnePassLogger.i(strM996, strH11, sbInsert10.toString());
                            String strH12 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                            StringBuilder sbInsert11 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fAj\u001b9R"));
                            sbInsert11.append(string6);
                            OnePassLogger.i(strM996, strH12, sbInsert11.toString());
                            m458H();
                            OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                            return pat_obVar;
                        }
                    } catch (CursorIndexOutOfBoundsException e7) {
                        e = e7;
                        String strH13 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                        StringBuilder sbInsert12 = new StringBuilder().insert(0, pat_ob.H("1?\u00009\u001d8;$\u0016/\n\u0005\u0007>=,0%\u0007$\u0016972\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                        sbInsert12.append(e.getMessage());
                        OnePassLogger.e(strM996, strH13, sbInsert12.toString());
                        OnePassLogger.e(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), strM9962);
                        OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    } catch (Exception e8) {
                        e = e8;
                        String strH14 = pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013");
                        StringBuilder sbInsert13 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                        sbInsert13.append(e.getMessage());
                        OnePassLogger.e(strM996, strH14, sbInsert13.toString());
                        OnePassLogger.e(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), strM9962);
                        OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    } catch (Throwable th) {
                        th = th;
                        m458H();
                        throw th;
                    }
                }
                OnePassLogger.w(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("!\u00173R#\u0016j\u001b9R$\u0007&\u001e"));
                OnePassLogger.w(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ja.f121872t);
                OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (CursorIndexOutOfBoundsException e9) {
            e = e9;
        } catch (Exception e10) {
            e = e10;
        }
        m458H();
        return null;
    }

    public void M() {
        String strH = pat_ob.H("/\u001c.&8\u0013$\u0001+\u0011>\u001b%\u001c");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        if (this.f121900h == null) {
            OnePassLogger.e(strM996, pat_ob.H("/\u001c.&8\u0013$\u0001+\u0011>\u001b%\u001c"), pat_ob.H(".\u0010j\u001b9R$\u0007&\u001e"));
            return;
        }
        String strH3 = pat_ob.H("/\u001c.&8\u0013$\u0001+\u0011>\u001b%\u001c");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u001b$&8\u0013$\u0001+\u0011>\u001b%\u001cj\u001b9R"));
        sbInsert.append(this.f121900h.inTransaction());
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        if (this.f121900h.inTransaction()) {
            this.f121900h.endTransaction();
        }
        OnePassLogger.d(strM996, pat_ob.H("/\u001c.&8\u0013$\u0001+\u0011>\u001b%\u001c"), pat_ob.H("\u0017$\u0016"));
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public int m460H() {
        int size;
        String strH = pat_ob.H("\u0015/\u0006\u0019\u001b0\u0017");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        ArrayList<pat_ob> arrayListM461H = m461H();
        if (arrayListM461H == null) {
            OnePassLogger.e(strM996, pat_ob.H("\u0015/\u0006\u0019\u001b0\u0017"), dc.m996(-61622046));
            size = 0;
        } else {
            size = arrayListM461H.size();
        }
        OnePassLogger.d(strM996, pat_ob.H("\u0015/\u0006\u0019\u001b0\u0017"), pat_ob.H("\u0017$\u0016"));
        return size;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public boolean m462H(int i7) {
        String strH = pat_ob.H("\u0016+\u0006+72\u001b9\u0006");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        String strH3 = pat_ob.H("\u0016+\u0006+72\u001b9\u0006");
        StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u001b$\u0016/\nj\u001b9R"));
        sbInsert.append(i7);
        OnePassLogger.i(strM996, strH3, sbInsert.toString());
        String strM9962 = dc.m996(-61622046);
        try {
            if (i7 < 0) {
                OnePassLogger.w(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ja.f121872t);
                OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
                return false;
            }
            if (!m459H()) {
                H();
            }
            SQLiteDatabase sQLiteDatabase = this.f121900h;
            StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("9\u0017&\u0017)\u0006j\"\u000b&\u001e7\u0018<\u0015&\u0003?\u000fR,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001R=\u001a/\u0000/R\u001a3\u001e&\u000f \u0004-\u0003<\u000e7\u0012O"));
            sbInsert2.append(i7);
            sbInsert2.append(pat_ob.H("I"));
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sbInsert2.toString(), null);
            cursorRawQuery.moveToFirst();
            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("PATTERN_TIME"));
            if (string != null && !string.isEmpty()) {
                OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
                m458H();
                return true;
            }
            m458H();
            OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
            return false;
        } catch (CursorIndexOutOfBoundsException e7) {
            String strH4 = pat_ob.H("\u0016+\u0006+72\u001b9\u0006");
            StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("1?\u00009\u001d8;$\u0016/\n\u0005\u0007>=,0%\u0007$\u0016972\u0011/\u0002>\u001b%\u001cj\u001b9R"));
            sbInsert3.append(e7.getMessage());
            OnePassLogger.e(strM996, strH4, sbInsert3.toString());
            OnePassLogger.e(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), strM9962);
            OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
            return false;
        } catch (Exception e8) {
            String strH5 = pat_ob.H("\u0016+\u0006+72\u001b9\u0006");
            StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
            sbInsert4.append(e8.getMessage());
            OnePassLogger.e(strM996, strH5, sbInsert4.toString());
            OnePassLogger.e(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), strM9962);
            OnePassLogger.d(strM996, pat_ob.H("\u0016+\u0006+72\u001b9\u0006"), pat_ob.H("\u0017$\u0016"));
            return false;
        } finally {
            m458H();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    private /* synthetic */ boolean H(String str, String str2, String str3, int i7, String str4, String str5, String str6, String str7) throws Throwable {
        String str8;
        String str9;
        String str10;
        ContentValues contentValues;
        String strH = pat_ob.H("#\u001c9\u00178\u0006");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        if (str != null && !str.isEmpty()) {
            if (!str2.equals("")) {
                if (str3.equals("")) {
                    OnePassLogger.w(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("\u0017$\u0011\u0019 j\u001b9R$\u0007&\u001e"));
                    OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("\u0017$\u0016"));
                    return false;
                }
                if (i7 < 0) {
                    String strH3 = pat_ob.H("#\u001c9\u00178\u0006");
                    StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("=\u0000%\u001c-1$\u0006j\u001b9R"));
                    sbInsert.append(i7);
                    OnePassLogger.w(strM996, strH3, sbInsert.toString());
                    OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("\u0017$\u0016"));
                    return false;
                }
                String strH4 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u000e0\u000e\u0013>\u0013j\u0019/\u000b#\u0016j\u001b9R"));
                sbInsert2.append(str);
                OnePassLogger.i(strM996, strH4, sbInsert2.toString());
                String strH5 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u00023\u0019:j\u001b9R"));
                sbInsert3.append(str2);
                OnePassLogger.i(strM996, strH5, sbInsert3.toString());
                String strH6 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u000f<\tR\u0019 j\u001b9R"));
                sbInsert4.append(str3);
                OnePassLogger.i(strM996, strH6, sbInsert4.toString());
                String strH7 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert5 = new StringBuilder().insert(0, pat_ob.H("\u00058\u001d$\u0015j\u0011%\u0007$\u0006j\u001b9R"));
                sbInsert5.append(i7);
                OnePassLogger.i(strM996, strH7, sbInsert5.toString());
                String strH8 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert6 = new StringBuilder().insert(0, pat_ob.H(">\u001b'\u0017j\u001b9R"));
                sbInsert6.append(str4);
                OnePassLogger.i(strM996, strH8, sbInsert6.toString());
                String strH9 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert7 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fCj\u001b9R"));
                sbInsert7.append(str5);
                OnePassLogger.i(strM996, strH9, sbInsert7.toString());
                String strH10 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert8 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000f@j\u001b9R"));
                sbInsert8.append(str6);
                OnePassLogger.i(strM996, strH10, sbInsert8.toString());
                String strH11 = pat_ob.H("#\u001c9\u00178\u0006");
                StringBuilder sbInsert9 = new StringBuilder().insert(0, pat_ob.H("\u00187\u0019=\u0006$\u000fAj\u001b9R"));
                sbInsert9.append(str7);
                OnePassLogger.i(strM996, strH11, sbInsert9.toString());
                try {
                    try {
                        try {
                            if (!m459H()) {
                                H();
                            }
                            A();
                            contentValues = new ContentValues();
                            str9 = "\u0017$\u0016";
                            str8 = "#\u001c9\u00178\u0006";
                            try {
                                contentValues.put("PATTERN_INDEX", (Integer) (-1));
                                contentValues.put("PATTERN_ID", str);
                                contentValues.put("PATTERN_HASH", str2);
                                contentValues.put("PATTERN_SR", str3);
                                contentValues.put("PATTERN_WRONG", Integer.valueOf(i7));
                                contentValues.put("PATTERN_TIME", str4);
                                contentValues.put("PATTERN_RESOLVE1", str5);
                                contentValues.put("PATTERN_RESOLVE2", str6);
                                contentValues.put("PATTERN_RESOLVE3", str7);
                            } catch (Exception e7) {
                                e = e7;
                            }
                        } catch (Throwable th) {
                            th = th;
                            M();
                            m458H();
                            throw th;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        str8 = "#\u001c9\u00178\u0006";
                        str9 = "\u0017$\u0016";
                        str10 = strM996;
                    }
                    try {
                        this.f121900h.insert(f121899z, null, contentValues);
                        F();
                        M();
                        m458H();
                        OnePassLogger.d(strM996, pat_ob.H(str8), pat_ob.H(str9));
                        return true;
                    } catch (Exception e9) {
                        e = e9;
                        str10 = strM996;
                        String strH12 = pat_ob.H(str8);
                        StringBuilder sbInsert10 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                        sbInsert10.append(e.getMessage());
                        OnePassLogger.e(str10, strH12, sbInsert10.toString());
                        OnePassLogger.e(str10, pat_ob.H(str8), pat_ja.f121857c);
                        OnePassLogger.d(str10, pat_ob.H(str8), pat_ob.H(str9));
                        M();
                        m458H();
                        return false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    M();
                    m458H();
                    throw th;
                }
            }
            OnePassLogger.w(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("\u0017$\u0011\u0002\u00139\u001aj\u001b9R$\u0007&\u001e"));
            OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("\u0017$\u0016"));
            return false;
        }
        OnePassLogger.w(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("!\u00173R#\u0016j\u001b9R$\u0007&\u001e"));
        OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006"), pat_ob.H("\u0017$\u0016"));
        return false;
    }

    public boolean H(pat_ob pat_obVar) throws Throwable {
        boolean zM;
        String strH = pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        String strM992 = dc.m992(-876520517);
        try {
            if (pat_obVar == null) {
                OnePassLogger.w(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H(".\u0013>\u0013j\u001b9R$\u0007&\u001e"));
                OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                return false;
            }
            if (H(pat_obVar.m467H()) == null) {
                zM = H(pat_obVar.m467H(), pat_obVar.e(), pat_obVar.F(), pat_obVar.H(), pat_obVar.g(), pat_obVar.m471M(), pat_obVar.A(), pat_obVar.D());
                if (!zM) {
                    OnePassLogger.e(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u000e0j\u001b$\u0001/\u0000>R,\u0013#\u001e/\u0016"));
                    OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    return false;
                }
            } else {
                try {
                    zM = M(pat_obVar.m467H(), pat_obVar.e(), pat_obVar.F(), pat_obVar.H(), pat_obVar.g(), pat_obVar.m471M(), pat_obVar.A(), pat_obVar.D());
                    if (!zM) {
                        OnePassLogger.e(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), strM992);
                        OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                        return false;
                    }
                } catch (Exception e7) {
                    String strH3 = pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013");
                    StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                    sbInsert.append(e7.getMessage());
                    OnePassLogger.e(strM996, strH3, sbInsert.toString());
                    OnePassLogger.e(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), strM992);
                    OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                    return false;
                }
            }
            OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
            return zM;
        } catch (Exception e8) {
            String strH4 = pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
            sbInsert2.append(e8.getMessage());
            OnePassLogger.e(strM996, strH4, sbInsert2.toString());
            OnePassLogger.e(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), strM992);
            OnePassLogger.d(strM996, pat_ob.H("#\u001c9\u00178\u0006\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
            return false;
        }
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public boolean m463H(String str) {
        String strH = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
        String strH2 = pat_ob.H("\u0001>\u00138\u0006");
        String strM996 = dc.m996(-61622926);
        OnePassLogger.d(strM996, strH, strH2);
        try {
            if (str == null) {
                String strH3 = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
                StringBuilder sbInsert = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u0003\u0016j\u001b9R"));
                sbInsert.append(str);
                OnePassLogger.w(strM996, strH3, sbInsert.toString());
                OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
            } else {
                try {
                    if (!str.isEmpty()) {
                        if (!m459H()) {
                            H();
                        }
                        A();
                        SQLiteDatabase sQLiteDatabase = this.f121900h;
                        StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_ob.H("\u0016/\u001e/\u0006/R,\u0000%\u001fj\"\u000b&\u001e7\u0018<\u0015>\u00051\u0001R=\u001a/\u0000/R\u001a3\u001e&\u000f \u0004-\u00036wP"));
                        sbInsert2.append(str);
                        sbInsert2.append(S.f144673b);
                        sQLiteDatabase.execSQL(sbInsert2.toString());
                        F();
                        M();
                        m458H();
                        OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                        return true;
                    }
                    String strH32 = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
                    StringBuilder sbInsert3 = new StringBuilder().insert(0, pat_ob.H("\u0019/\u000b\u0003\u0016j\u001b9R"));
                    sbInsert3.append(str);
                    OnePassLogger.w(strM996, strH32, sbInsert3.toString());
                    OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                } catch (Exception e7) {
                    String strH4 = pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013");
                    StringBuilder sbInsert4 = new StringBuilder().insert(0, pat_ob.H("\u00172\u0011/\u0002>\u001b%\u001cj\u001b9R"));
                    sbInsert4.append(e7.getMessage());
                    OnePassLogger.e(strM996, strH4, sbInsert4.toString());
                    OnePassLogger.e(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ja.f121870r);
                    OnePassLogger.d(strM996, pat_ob.H("8\u0017'\u001d<\u0017\u000e\u0013>\u0013"), pat_ob.H("\u0017$\u0016"));
                }
            }
            M();
            m458H();
            return false;
        } catch (Throwable th) {
            M();
            m458H();
            throw th;
        }
    }
}
