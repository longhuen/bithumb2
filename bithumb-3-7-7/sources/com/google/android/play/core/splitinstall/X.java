package com.google.android.play.core.splitinstall;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f101244a = new HashMap();

    public final X a(String str, String str2, String str3) {
        if (!this.f101244a.containsKey(str2)) {
            this.f101244a.put(str2, new HashMap());
        }
        ((Map) this.f101244a.get(str2)).put(str, str3);
        return this;
    }

    public final Z b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f101244a.entrySet()) {
            map.put((String) entry.getKey(), Collections.unmodifiableMap(new HashMap((Map) entry.getValue())));
        }
        return new Z(Collections.unmodifiableMap(map), null);
    }
}
