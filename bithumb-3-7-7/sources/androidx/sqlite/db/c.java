package androidx.sqlite.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.W;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {
    Cursor Ba(String str);

    void C4(SQLiteTransactionListener sQLiteTransactionListener);

    @W(api = 16)
    void C9(boolean z7);

    void E5(Locale locale);

    boolean G4();

    boolean G7(long j7);

    @W(api = 16)
    boolean Gc();

    List<Pair<String, String>> H1();

    long Ja(String str, int i7, ContentValues contentValues) throws SQLException;

    boolean L3();

    Cursor M7(String str, Object[] objArr);

    long N0();

    void Qc(int i7);

    @W(api = 16)
    void R1();

    void R7(int i7);

    void S1(String str) throws SQLException;

    @W(api = 16)
    Cursor S2(f fVar, CancellationSignal cancellationSignal);

    void U3(String str, Object[] objArr) throws SQLException;

    long V9();

    int X9(String str, int i7, ContentValues contentValues, String str2, Object[] objArr);

    void Zb(SQLiteTransactionListener sQLiteTransactionListener);

    void a4();

    void ad(long j7);

    long b4(long j7);

    void beginTransaction();

    boolean c5(int i7);

    boolean c9();

    boolean cc();

    void endTransaction();

    boolean f2();

    String getPath();

    int getVersion();

    boolean isOpen();

    h j8(String str);

    int o1(String str, String str2, Object[] objArr);

    void setTransactionSuccessful();

    Cursor y5(f fVar);

    boolean za();
}
