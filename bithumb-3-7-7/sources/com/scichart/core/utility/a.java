package com.scichart.core.utility;

import com.scichart.core.framework.InterfaceC6829b;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static void a(F4.c cVar, InterfaceC6829b interfaceC6829b) {
        if (interfaceC6829b == null || interfaceC6829b.D3()) {
            return;
        }
        interfaceC6829b.Z4(cVar);
    }

    public static <T extends F4.d & InterfaceC6829b> void b(T t7, InterfaceC6829b interfaceC6829b) {
        if (!t7.D3() || interfaceC6829b == null || interfaceC6829b.D3()) {
            return;
        }
        interfaceC6829b.Z4(t7.getServices());
    }

    public static void c(InterfaceC6829b interfaceC6829b) {
        if (interfaceC6829b == null || !interfaceC6829b.D3()) {
            return;
        }
        interfaceC6829b.y7();
    }

    public static void d(InterfaceC6829b interfaceC6829b, InterfaceC6829b interfaceC6829b2) {
        if (interfaceC6829b.D3() && interfaceC6829b2 != null && interfaceC6829b2.D3()) {
            interfaceC6829b2.y7();
        }
    }
}
