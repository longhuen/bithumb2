package com.softsecurity.transkey;

import android.content.Context;
import android.os.Debug;
import android.util.Log;

/* JADX INFO: renamed from: com.softsecurity.transkey.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6897a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f126414a = !C6913q.f127079a.split(b0.y("\u001b\u0004"))[2].equals(com.softsecurity.transkey.util.f.a("I")) ? 1 : 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f126415b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f126416c;

    public static void a(Context context) {
        if (f126416c) {
            String strY = b0.y("~5K)Y\fO>g\"G");
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a("/\u000bY\u0000\u000b#\u001c\u000b\u001c+C"));
            sbInsert.append(Runtime.getRuntime().freeMemory());
            Log.d(strY, sbInsert.toString());
            String strY2 = b0.y("~5K)Y\fO>g\"G");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a("\u00104f4'\u0001\u000b\u001c+C"));
            sbInsert2.append(Runtime.getRuntime().maxMemory());
            Log.d(strY2, sbInsert2.toString());
            String strY3 = b0.y("~5K)Y\fO>g\"G");
            StringBuilder sbInsert3 = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a("\u00104f-)\r'\u0015\u000b\u001c+C"));
            sbInsert3.append(Runtime.getRuntime().totalMemory());
            Log.d(strY3, sbInsert3.toString());
            String strY4 = b0.y("~5K)Y\fO>g\"G");
            StringBuilder sbInsert4 = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a("\b\u00182\u00100\u001c\u000e\u001c'\tf?4\u001c#C"));
            sbInsert4.append(Debug.getNativeHeapFreeSize());
            Log.d(strY4, sbInsert4.toString());
            String strY5 = b0.y("~5K)Y\fO>g\"G");
            StringBuilder sbInsert5 = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a("7'\r/\u000f#1#\u00186Y\u0007\u0015*\u0016%C"));
            sbInsert5.append(Debug.getNativeHeapAllocatedSize() / 1048576);
            Log.d(strY5, sbInsert5.toString());
            String strY6 = b0.y("~5K)Y\fO>g\"G");
            StringBuilder sbInsert6 = new StringBuilder().insert(0, com.softsecurity.transkey.util.f.a("\b\u00182\u00100\u001c\u000e\u001c'\tfC"));
            sbInsert6.append(Debug.getNativeHeapSize() / 1048576);
            Log.d(strY6, sbInsert6.toString());
            Debug.getNativeHeapAllocatedSize();
            long j7 = Runtime.getRuntime().totalMemory();
            long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
            String strA = com.softsecurity.transkey.util.f.a("-4\u0018(\n\r\u001c?4#\u0014");
            StringBuilder sbInsert7 = new StringBuilder().insert(0, b0.y("K+F(IgG\"G(X>\n}\n"));
            sbInsert7.append(jFreeMemory);
            sbInsert7.append(com.softsecurity.transkey.util.f.a("fY+\u0018>4#\u0014)\u000b?Y|Y"));
            sbInsert7.append(j7);
            Log.d(strA, sbInsert7.toString());
            Log.d(b0.y("~5K)Y\fO>g\"G"), com.softsecurity.transkey.util.f.a("kTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkTkT"));
        }
    }
}
