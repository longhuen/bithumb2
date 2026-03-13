package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6104x4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f96340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile C6104x4 f96341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C6104x4 f96342d = new C6104x4(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f96343e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f96344a;

    C6104x4() {
        this.f96344a = new HashMap();
    }

    public static C6104x4 a() {
        C6104x4 c6104x4 = f96341c;
        if (c6104x4 != null) {
            return c6104x4;
        }
        synchronized (C6104x4.class) {
            try {
                C6104x4 c6104x42 = f96341c;
                if (c6104x42 != null) {
                    return c6104x42;
                }
                C6104x4 c6104x4B = F4.b(C6104x4.class);
                f96341c = c6104x4B;
                return c6104x4B;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final J4 b(InterfaceC6060s5 interfaceC6060s5, int i7) {
        return (J4) this.f96344a.get(new C6095w4(interfaceC6060s5, i7));
    }

    C6104x4(boolean z7) {
        this.f96344a = Collections.emptyMap();
    }
}
