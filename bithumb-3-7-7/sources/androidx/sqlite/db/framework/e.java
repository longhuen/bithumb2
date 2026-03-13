package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;
import androidx.sqlite.db.h;

/* JADX INFO: loaded from: classes.dex */
class e extends d implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f27375b;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f27375b = sQLiteStatement;
    }

    @Override // androidx.sqlite.db.h
    public void C() {
        this.f27375b.execute();
    }

    @Override // androidx.sqlite.db.h
    public long K7() {
        return this.f27375b.simpleQueryForLong();
    }

    @Override // androidx.sqlite.db.h
    public int k2() {
        return this.f27375b.executeUpdateDelete();
    }

    @Override // androidx.sqlite.db.h
    public long k7() {
        return this.f27375b.executeInsert();
    }

    @Override // androidx.sqlite.db.h
    public String o4() {
        return this.f27375b.simpleQueryForString();
    }
}
