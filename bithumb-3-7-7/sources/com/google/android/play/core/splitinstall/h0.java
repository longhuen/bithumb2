package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.play.core.internal.C6421h;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C6421h f101270c = new C6421h("SplitInstallInfoProvider");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f101271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f101272b;

    public h0(Context context, String str) {
        this.f101271a = context;
        this.f101272b = str;
    }

    public static String b(String str) {
        return str.startsWith("config.") ? "" : str.split("\\.config\\.", 2)[0];
    }

    public static boolean e(String str) {
        return str.startsWith("config.");
    }

    public static boolean f(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }

    @androidx.annotation.P
    private final Bundle g() {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = this.f101271a.getPackageManager().getApplicationInfo(this.f101272b, 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
            f101270c.a("App has no applicationInfo or metaData", new Object[0]);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            f101270c.e("App is not found in PackageManager", new Object[0]);
            return null;
        }
    }

    private final Set h() {
        HashSet hashSet = new HashSet();
        Bundle bundleG = g();
        if (bundleG != null) {
            String string = bundleG.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                f101270c.a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet, string.split(",", -1));
                hashSet.remove("");
                hashSet.remove("base");
            }
        }
        String[] strArr = null;
        try {
            PackageInfo packageInfo = this.f101271a.getPackageManager().getPackageInfo(this.f101272b, 0);
            if (packageInfo != null) {
                strArr = packageInfo.splitNames;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            f101270c.e("App is not found in PackageManager", new Object[0]);
        }
        if (strArr != null) {
            f101270c.a("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet, strArr);
        } else {
            f101270c.a("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        f0 f0VarA = g0.a();
        if (f0VarA != null) {
            hashSet.addAll(f0VarA.zza());
        }
        return hashSet;
    }

    @androidx.annotation.P
    public final Z a() {
        Bundle bundleG = g();
        if (bundleG == null) {
            f101270c.e("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i7 = bundleG.getInt("com.android.vending.splits");
        if (i7 == 0) {
            f101270c.e("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            Z zA = P.a(this.f101271a.getResources().getXml(i7), new X());
            if (zA == null) {
                f101270c.e("Can't parse languages metadata.", new Object[0]);
            }
            return zA;
        } catch (Resources.NotFoundException unused) {
            f101270c.e("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }

    public final Set c() {
        HashSet hashSet = new HashSet();
        for (String str : h()) {
            if (!f(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    @androidx.annotation.P
    public final Set d() {
        Z zA = a();
        if (zA == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Set setH = h();
        setH.add("");
        Set setC = c();
        setC.add("");
        for (Map.Entry entry : zA.a(setC).entrySet()) {
            if (setH.containsAll((Collection) entry.getValue())) {
                hashSet.add((String) entry.getKey());
            }
        }
        return hashSet;
    }

    h0(Context context) {
        this.f101271a = context;
        this.f101272b = context.getPackageName();
    }
}
