package com.bumptech.glide.load.engine.executor;

import android.os.StrictMode;
import android.util.Log;
import com.xshield.dc;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91904a = "GlideRuntimeCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f91905b = "cpu[0-9]+";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f91906c = "/sys/devices/system/cpu/";

    class a implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Pattern f91907a;

        a(Pattern pattern) {
            this.f91907a = pattern;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f91907a.matcher(str).matches();
        }
    }

    private b() {
    }

    static int a() {
        return Runtime.getRuntime().availableProcessors();
    }

    private static int b() {
        File[] fileArrListFiles;
        String strM992 = dc.m992(-874707573);
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            fileArrListFiles = new File(f91906c).listFiles(new a(Pattern.compile(f91905b)));
        } catch (Throwable th) {
            try {
                if (Log.isLoggable(strM992, 6)) {
                    Log.e(strM992, "Failed to calculate accurate cpu count", th);
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                fileArrListFiles = null;
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
        return Math.max(1, fileArrListFiles != null ? fileArrListFiles.length : 0);
    }
}
