package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;
import y5.InterfaceC8296a;

/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public final class C {
    static final CharSequence a(@InterfaceC8296a Object obj, String str) {
        obj.getClass();
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}
