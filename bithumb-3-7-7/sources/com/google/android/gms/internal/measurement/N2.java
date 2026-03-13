package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import com.btckorea.bithumb.native_.utils.C5349k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class N2 implements S2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.B("ConfigurationContentLoader.class")
    private static final Map f95832h = new androidx.collection.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f95833i = {C5349k.f87630v, "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f95834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f95835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f95836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentObserver f95837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f95838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Map f95839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.B("this")
    private final List f95840g;

    private N2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        M2 m22 = new M2(this, null);
        this.f95837d = m22;
        this.f95838e = new Object();
        this.f95840g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f95834a = contentResolver;
        this.f95835b = uri;
        this.f95836c = runnable;
        contentResolver.registerContentObserver(uri, false, m22);
    }

    public static N2 a(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        N2 n22;
        synchronized (N2.class) {
            Map map = f95832h;
            n22 = (N2) map.get(uri);
            if (n22 == null) {
                try {
                    N2 n23 = new N2(contentResolver, uri, runnable);
                    try {
                        map.put(uri, n23);
                    } catch (SecurityException unused) {
                    }
                    n22 = n23;
                } catch (SecurityException unused2) {
                }
            }
        }
        return n22;
    }

    static synchronized void d() {
        try {
            for (N2 n22 : f95832h.values()) {
                n22.f95834a.unregisterContentObserver(n22.f95837d);
            }
            f95832h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map b() {
        Map map;
        ?? r02;
        Map map2 = this.f95839f;
        ?? r03 = map2;
        if (map2 == null) {
            synchronized (this.f95838e) {
                Map map3 = this.f95839f;
                if (map3 != null) {
                    r02 = map3;
                } else {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) Q2.a(new R2() { // from class: com.google.android.gms.internal.measurement.L2
                                @Override // com.google.android.gms.internal.measurement.R2
                                public final Object zza() {
                                    return this.f95740a.c();
                                }
                            });
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.f95839f = map;
                        AllowThreadDiskReads = map;
                        r02 = AllowThreadDiskReads;
                    } finally {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                    }
                }
            }
            r03 = r02;
        }
        return r03 != 0 ? r03 : Collections.emptyMap();
    }

    final /* synthetic */ Map c() {
        Cursor cursorQuery = this.f95834a.query(this.f95835b, f95833i, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new androidx.collection.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void e() {
        synchronized (this.f95838e) {
            this.f95839f = null;
            this.f95836c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f95840g.iterator();
                while (it.hasNext()) {
                    ((O2) it.next()).zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final /* bridge */ /* synthetic */ Object s(String str) {
        return (String) b().get(str);
    }
}
