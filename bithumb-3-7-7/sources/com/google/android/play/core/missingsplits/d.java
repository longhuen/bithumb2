package com.google.android.play.core.missingsplits;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import com.google.android.play.core.internal.C6421h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C6421h f101161c = new C6421h("MissingSplitsAppComponentsHelper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f101162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PackageManager f101163b;

    d(Context context, PackageManager packageManager) {
        this.f101162a = context;
        this.f101163b = packageManager;
    }

    private final List d() {
        try {
            ArrayList arrayList = new ArrayList();
            PackageInfo packageInfo = this.f101163b.getPackageInfo(this.f101162a.getPackageName(), 526);
            ProviderInfo[] providerInfoArr = packageInfo.providers;
            if (providerInfoArr != null) {
                Collections.addAll(arrayList, providerInfoArr);
            }
            ActivityInfo[] activityInfoArr = packageInfo.receivers;
            if (activityInfoArr != null) {
                Collections.addAll(arrayList, activityInfoArr);
            }
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                Collections.addAll(arrayList, serviceInfoArr);
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e7) {
            f101161c.e("Failed to resolve own package : %s", e7);
            return Collections.emptyList();
        }
    }

    private final void e(List list, int i7) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentInfo componentInfo = (ComponentInfo) it.next();
            this.f101163b.setComponentEnabledSetting(new ComponentName(componentInfo.packageName, componentInfo.name), i7, 1);
        }
    }

    final void a() {
        f101161c.d("Disabling all non-activity components", new Object[0]);
        e(d(), 2);
    }

    final void b() {
        f101161c.d("Resetting enabled state of all non-activity components", new Object[0]);
        e(d(), 0);
    }

    final boolean c() {
        for (ComponentInfo componentInfo : d()) {
            if (this.f101163b.getComponentEnabledSetting(new ComponentName(componentInfo.packageName, componentInfo.name)) != 2) {
                f101161c.a("Not all non-activity components are disabled", new Object[0]);
                return false;
            }
        }
        f101161c.a("All non-activity components are disabled", new Object[0]);
        return true;
    }
}
