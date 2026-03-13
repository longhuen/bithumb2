package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class X extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final List<a> f93550A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f93551c = "com.google.android.datatransport.events";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93552d = "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f93553e = "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f93554f = "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f93555g = "CREATE INDEX events_backend_id on events(context_id)";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f93556h = "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f93557i = "DROP TABLE events";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93558j = "DROP TABLE event_metadata";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f93559k = "DROP TABLE transport_contexts";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f93560l = "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f93561m = "DROP TABLE IF EXISTS event_payloads";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f93562n = "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f93563o = "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f93565q = "DROP TABLE IF EXISTS log_event_dropped";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f93566r = "DROP TABLE IF EXISTS global_log_event_state";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f93568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f93569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final a f93570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final a f93571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final a f93572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final a f93573y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final a f93574z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f93575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93576b;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f93564p = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static int f93567s = 7;

    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.P
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                X.k(sQLiteDatabase);
            }
        };
        f93568t = aVar;
        a aVar2 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.Q
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                X.l(sQLiteDatabase);
            }
        };
        f93569u = aVar2;
        a aVar3 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.S
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f93570v = aVar3;
        a aVar4 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.T
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                X.n(sQLiteDatabase);
            }
        };
        f93571w = aVar4;
        a aVar5 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.U
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                X.p(sQLiteDatabase);
            }
        };
        f93572x = aVar5;
        a aVar6 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.V
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f93573y = aVar6;
        a aVar7 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.W
            @Override // com.google.android.datatransport.runtime.scheduling.persistence.X.a
            public final void a(SQLiteDatabase sQLiteDatabase) {
                X.r(sQLiteDatabase);
            }
        };
        f93574z = aVar7;
        f93550A = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    @B5.a
    X(Context context, @B5.b("SQLITE_DB_NAME") String str, @B5.b("SCHEMA_VERSION") int i7) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i7);
        this.f93576b = false;
        this.f93575a = i7;
    }

    private void j(SQLiteDatabase sQLiteDatabase) {
        if (this.f93576b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f93552d);
        sQLiteDatabase.execSQL(f93553e);
        sQLiteDatabase.execSQL(f93554f);
        sQLiteDatabase.execSQL(f93555g);
        sQLiteDatabase.execSQL(f93556h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL(f93561m);
        sQLiteDatabase.execSQL(f93560l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f93565q);
        sQLiteDatabase.execSQL(f93566r);
        sQLiteDatabase.execSQL(f93562n);
        sQLiteDatabase.execSQL(f93563o);
        sQLiteDatabase.execSQL(f93564p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    private void s(SQLiteDatabase sQLiteDatabase, int i7) {
        j(sQLiteDatabase);
        t(sQLiteDatabase, 0, i7);
    }

    private void t(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        List<a> list = f93550A;
        if (i8 <= list.size()) {
            while (i7 < i8) {
                f93550A.get(i7).a(sQLiteDatabase);
                i7++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i7 + " to " + i8 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f93576b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        s(sQLiteDatabase, this.f93575a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        sQLiteDatabase.execSQL(f93557i);
        sQLiteDatabase.execSQL(f93558j);
        sQLiteDatabase.execSQL(f93559k);
        sQLiteDatabase.execSQL(f93561m);
        sQLiteDatabase.execSQL(f93565q);
        sQLiteDatabase.execSQL(f93566r);
        s(sQLiteDatabase, i8);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        j(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i8) {
        j(sQLiteDatabase);
        t(sQLiteDatabase, i7, i8);
    }
}
