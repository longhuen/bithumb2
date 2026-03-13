package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6016n5 {
    C6016n5() {
    }

    public static final int a(int i7, Object obj, Object obj2) {
        C6007m5 c6007m5 = (C6007m5) obj;
        if (c6007m5.isEmpty()) {
            return 0;
        }
        Iterator it = c6007m5.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        C6007m5 c6007m5D = (C6007m5) obj;
        C6007m5 c6007m5 = (C6007m5) obj2;
        if (!c6007m5.isEmpty()) {
            if (!c6007m5D.g()) {
                c6007m5D = c6007m5D.d();
            }
            c6007m5D.f(c6007m5);
        }
        return c6007m5D;
    }
}
