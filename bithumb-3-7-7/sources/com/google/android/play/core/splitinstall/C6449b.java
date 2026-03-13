package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.play.core.internal.C6421h;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.android.play.core.splitinstall.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C6449b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C6421h f101249a = new C6421h("SplitInstallHelper");

    private C6449b() {
    }

    public static void a(@NonNull Context context, @NonNull String str) throws UnsatisfiedLinkError {
        synchronized (c0.class) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e7) {
                String str2 = context.getApplicationInfo().nativeLibraryDir;
                String strMapLibraryName = System.mapLibraryName(str);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(strMapLibraryName).length());
                sb.append(str2);
                sb.append(RemoteSettings.FORWARD_SLASH_STRING);
                sb.append(strMapLibraryName);
                String string = sb.toString();
                if (!new File(string).exists()) {
                    throw e7;
                }
                System.load(string);
            }
        }
    }

    public static void b(@NonNull Context context) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 <= 25 || i7 >= 28) {
            return;
        }
        C6421h c6421h = f101249a;
        c6421h.d("Calling dispatchPackageBroadcast", new Object[0]);
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method method = cls.getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mAppThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objInvoke);
            obj.getClass().getMethod("dispatchPackageBroadcast", Integer.TYPE, String[].class).invoke(obj, 3, new String[]{context.getPackageName()});
            c6421h.d("Called dispatchPackageBroadcast", new Object[0]);
        } catch (Exception e7) {
            f101249a.c(e7, "Update app info with dispatchPackageBroadcast failed!", new Object[0]);
        }
    }
}
