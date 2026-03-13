package com.google.android.play.core.splitinstall.testing;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class u {
    u() {
    }

    abstract u a(@T3.a int i7);

    abstract u b(Map map);

    abstract v c();

    abstract Map d();

    final v e() {
        b(Collections.unmodifiableMap(d()));
        return c();
    }
}
