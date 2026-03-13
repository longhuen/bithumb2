package com.ahnlab.v3mobileplus.interfaces;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class AuthManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AuthManager f33277a;

    static {
        try {
            System.loadLibrary("authmanager");
        } catch (Throwable unused) {
        }
    }

    private AuthManager() {
    }

    public static AuthManager c(Context context) {
        if (f33277a == null) {
            synchronized (AuthManager.class) {
                if (f33277a == null) {
                    AuthManager authManager = new AuthManager();
                    f33277a = authManager;
                    try {
                        authManager.initAuth(context.getPackageName());
                    } catch (Exception unused) {
                        f33277a = null;
                    }
                }
            }
        }
        return f33277a;
    }

    private native String createAuthKey();

    private native int initAuth(String str);

    public String a() {
        return createAuthKey();
    }

    public String b(Context context) {
        initAuth(context.getPackageName());
        return createAuthKey();
    }
}
