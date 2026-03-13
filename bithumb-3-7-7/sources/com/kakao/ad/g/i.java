package com.kakao.ad.g;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static double a() {
        return (b() / c()) * 100.0d;
    }

    public static double b() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return (((((double) statFs.getAvailableBlocks()) * ((double) statFs.getBlockSize())) / 1024.0d) / 1024.0d) / 1024.0d;
    }

    public static double c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return (((((double) statFs.getBlockCount()) * ((double) statFs.getBlockSize())) / 1024.0d) / 1024.0d) / 1024.0d;
    }
}
