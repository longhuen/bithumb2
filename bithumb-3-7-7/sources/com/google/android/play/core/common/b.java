package com.google.android.play.core.common;

import android.os.Bundle;
import com.btckorea.bithumb.native_.network.config.ApiValueConstants;
import com.google.android.play.core.internal.C6421h;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f100939a = new HashSet(Arrays.asList("app_update", "review"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f100940b = new HashSet(Arrays.asList(ApiValueConstants.CHANNEL_ID_V, "unity"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f100941c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C6421h f100942d = new C6421h("PlayCoreVersion");

    private b() {
    }

    public static synchronized void a(String str, String str2, int i7) {
        if (!f100939a.contains(str)) {
            f100942d.e("Illegal module name: %s", str);
        } else if (f100940b.contains(str2)) {
            c(str).put(str2, Integer.valueOf(i7));
        } else {
            f100942d.e("Illegal platform name: %s", str2);
        }
    }

    public static Bundle b(String str) {
        Bundle bundle = new Bundle();
        Map mapC = c(str);
        bundle.putInt("playcore_version_code", ((Integer) mapC.get("java")).intValue());
        if (mapC.containsKey(ApiValueConstants.CHANNEL_ID_V)) {
            bundle.putInt("playcore_native_version", ((Integer) mapC.get(ApiValueConstants.CHANNEL_ID_V)).intValue());
        }
        if (mapC.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) mapC.get("unity")).intValue());
        }
        return bundle;
    }

    public static synchronized Map c(String str) {
        Map map;
        try {
            map = f100941c;
            if (!map.containsKey(str)) {
                HashMap map2 = new HashMap();
                map2.put("java", 11003);
                map.put(str, map2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) map.get(str);
    }
}
