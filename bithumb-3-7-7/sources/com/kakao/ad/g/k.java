package com.kakao.ad.g;

import android.app.ActivityManager;
import android.content.Context;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public static double a() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            double dIntValue = Integer.valueOf(bufferedReader.readLine().split("\\s+")[1]).intValue() * 1024;
            bufferedReader.close();
            return (dIntValue / 1024.0d) / 1024.0d;
        } catch (IOException unused) {
            return -1.0d;
        }
    }

    public static double b(Context context) {
        try {
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
            return (r0.availMem / 1024.0d) / 1024.0d;
        } catch (Throwable unused) {
            return -1.0d;
        }
    }

    public static double a(Context context) {
        return (b(context) / a()) * 100.0d;
    }
}
