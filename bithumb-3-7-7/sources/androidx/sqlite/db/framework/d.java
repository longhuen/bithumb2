package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
class d implements androidx.sqlite.db.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f27374a;

    d(SQLiteProgram sQLiteProgram) {
        this.f27374a = sQLiteProgram;
    }

    @Override // androidx.sqlite.db.e
    public void C2(int i7, double d7) {
        this.f27374a.bindDouble(i7, d7);
    }

    @Override // androidx.sqlite.db.e
    public void J9(int i7, long j7) {
        this.f27374a.bindLong(i7, j7);
    }

    @Override // androidx.sqlite.db.e
    public void Jb(int i7) {
        this.f27374a.bindNull(i7);
    }

    @Override // androidx.sqlite.db.e
    public void U7(int i7, String str) {
        this.f27374a.bindString(i7, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27374a.close();
    }

    @Override // androidx.sqlite.db.e
    public void gd() {
        this.f27374a.clearBindings();
    }

    @Override // androidx.sqlite.db.e
    public void ma(int i7, byte[] bArr) {
        this.f27374a.bindBlob(i7, bArr);
    }
}
