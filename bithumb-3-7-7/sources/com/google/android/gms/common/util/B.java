package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.P;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f95251a = Pattern.compile("\\$\\{(.*?)\\}");

    private B() {
    }

    @P
    @InterfaceC7851a
    public static String a(@P String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = false)
    @InterfaceC7851a
    public static boolean b(@P String str) {
        return str == null || str.trim().isEmpty();
    }
}
