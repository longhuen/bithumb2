package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;
import y5.InterfaceC8296a;

/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public final class D extends B {
    public static boolean a(@InterfaceC8296a Object obj, @InterfaceC8296a Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
