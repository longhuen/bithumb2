package androidx.room.util;

import android.database.Cursor;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP_PREFIX})
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27231b;

    public i(String str, String str2) {
        this.f27230a = str;
        this.f27231b = str2;
    }

    public static i a(androidx.sqlite.db.c cVar, String str) {
        Cursor cursorBa = cVar.Ba("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + "'");
        try {
            return cursorBa.moveToFirst() ? new i(cursorBa.getString(0), cursorBa.getString(1)) : new i(str, null);
        } finally {
            cursorBa.close();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        String str = this.f27230a;
        if (str == null ? iVar.f27230a == null : str.equals(iVar.f27230a)) {
            String str2 = this.f27231b;
            if (str2 != null) {
                if (str2.equals(iVar.f27231b)) {
                    return true;
                }
            } else if (iVar.f27231b == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f27230a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f27231b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ViewInfo{name='" + this.f27230a + "', sql='" + this.f27231b + "'}";
    }
}
