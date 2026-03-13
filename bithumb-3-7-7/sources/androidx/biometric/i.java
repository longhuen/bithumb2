package androidx.biometric;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.biometric.n;

/* JADX INFO: loaded from: classes.dex */
class i {
    private i() {
    }

    static boolean a(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return b(context, str, n.b.f10195a);
    }

    private static boolean b(@NonNull Context context, String str, int i7) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i7)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean c(@NonNull Context context, String str, int i7) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i7)) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean d(@NonNull Context context, String str, int i7) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i7)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    static boolean e(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return b(context, str, n.b.f10198d);
    }

    static boolean f(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return c(context, str, n.b.f10199e);
    }

    static boolean g(@NonNull Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return d(context, str, n.b.f10197c) || c(context, str2, n.b.f10196b);
    }
}
