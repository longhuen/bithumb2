package org.jsoup.helper;

import com.xshield.dc;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    private f() {
    }

    public static void a(String str) {
        throw new IllegalArgumentException(str);
    }

    public static void b(boolean z7) {
        if (z7) {
            throw new IllegalArgumentException(dc.m998(2054412127));
        }
    }

    public static void c(boolean z7, String str) {
        if (z7) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void d(boolean z7) {
        if (!z7) {
            throw new IllegalArgumentException(dc.m997(-718877915));
        }
    }

    public static void e(boolean z7, String str) {
        if (!z7) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void f(Object[] objArr) {
        g(objArr, dc.m997(-718878027));
    }

    public static void g(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    public static void h(@y5.h String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(dc.m986(1248847328));
        }
    }

    public static void i(@y5.h String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void j(@y5.h Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(dc.m985(-86061164));
        }
    }

    public static void k(@y5.h Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void l(String str) {
        throw new IllegalStateException(str);
    }
}
