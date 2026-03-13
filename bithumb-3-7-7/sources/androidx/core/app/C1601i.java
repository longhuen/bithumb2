package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.core.content.C1624g;

/* JADX INFO: renamed from: androidx.core.app.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C1601i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17878a = "android.support.AppLaunchChecker";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17879b = "startedFromLauncher";

    @Deprecated
    public C1601i() {
    }

    public static boolean a(@NonNull Context context) {
        return context.getSharedPreferences(f17878a, 0).getBoolean(f17879b, false);
    }

    public static void b(@NonNull Activity activity) {
        Intent intent;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(f17878a, 0);
        if (sharedPreferences.getBoolean(f17879b, false) || (intent = activity.getIntent()) == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return;
        }
        if (intent.hasCategory("android.intent.category.LAUNCHER") || intent.hasCategory(C1624g.f18026e)) {
            sharedPreferences.edit().putBoolean(f17879b, true).apply();
        }
    }
}
