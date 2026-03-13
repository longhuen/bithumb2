package com.ahnlab.v3mobileplus.interfaces;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33387d = 2031;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33388e = 2391;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33389f = 2429;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f33390g = 2487;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f33391h = 2487;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f33392i = 2487;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f33393j = 2597;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f33394k = 2612;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f33395l = 2612;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33396a = 1964;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33397b = f33387d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33398c = 2236;

    public PackageInfo a(Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo("com.ahnlab.v3mobileplus", 128);
    }

    public boolean b(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) != 0;
    }

    public boolean c(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.hardware.usb.action.USB_STATE"));
        return (intentRegisterReceiver == null || intentRegisterReceiver.getExtras() == null || !intentRegisterReceiver.getExtras().getBoolean("connected")) ? false : true;
    }

    public boolean d(Context context) {
        try {
            PackageInfo packageInfoA = a(context);
            if (packageInfoA != null) {
                return packageInfoA.versionCode <= 1964;
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public boolean e(Context context, int i7) {
        try {
            PackageInfo packageInfoA = a(context);
            return (packageInfoA != null ? packageInfoA.versionCode : 0) <= i7;
        } catch (Exception unused) {
            return true;
        }
    }

    public boolean f(Context context) {
        try {
            PackageInfo packageInfoA = a(context);
            if (packageInfoA != null) {
                return packageInfoA.versionCode <= 2236;
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public boolean g(Context context) {
        try {
            PackageInfo packageInfoA = a(context);
            if (packageInfoA != null) {
                return packageInfoA.versionCode <= 2031;
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }
}
