package androidx.room;

import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP_PREFIX})
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f27017a = "room_master_table";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f27018b = "room_master_table";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f27019c = "id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f27020d = "identity_hash";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f27021e = "42";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f27022f = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f27023g = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";

    private F() {
    }

    public static String a(String str) {
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
