package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.play.core.internal.C6428k0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f101195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f101196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f101197c;

    public g(Context context) throws PackageManager.NameNotFoundException {
        this.f101196b = context;
        this.f101195a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    public static void l(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                l(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            throw new IOException(String.format("Failed to delete '%s'", file.getAbsolutePath()));
        }
    }

    public static void m(File file) {
        file.setWritable(false, true);
        file.setWritable(false, false);
    }

    public static boolean p(File file) {
        return !file.canWrite();
    }

    private static File q(File file, String str) throws IOException {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    private final File r() throws IOException {
        File file = new File(w(), "native-libraries");
        u(file);
        return file;
    }

    private final File s(String str) throws IOException {
        File fileQ = q(r(), str);
        u(fileQ);
        return fileQ;
    }

    private final File t() throws IOException {
        File file = new File(w(), "verified-splits");
        u(file);
        return file;
    }

    private static File u(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return file;
            }
            throw new IllegalArgumentException("File input must be directory when it exists.");
        }
        file.mkdirs();
        if (file.isDirectory()) {
            return file;
        }
        String strValueOf = String.valueOf(file.getAbsolutePath());
        throw new IOException(strValueOf.length() != 0 ? "Unable to create directory: ".concat(strValueOf) : new String("Unable to create directory: "));
    }

    private final File v() throws IOException {
        if (this.f101197c == null) {
            Context context = this.f101196b;
            if (context == null) {
                throw new IllegalStateException("context must be non-null to populate null filesDir");
            }
            this.f101197c = context.getFilesDir();
        }
        File file = new File(this.f101197c, "splitcompat");
        u(file);
        return file;
    }

    private final File w() throws IOException {
        File file = new File(v(), Long.toString(this.f101195a));
        u(file);
        return file;
    }

    private static String x(String str) {
        return String.valueOf(str).concat(".apk");
    }

    public final File a(String str) throws IOException {
        File file = new File(w(), "dex");
        u(file);
        File fileQ = q(file, str);
        u(fileQ);
        return fileQ;
    }

    public final File b() throws IOException {
        File file = new File(w(), "unverified-splits");
        u(file);
        return file;
    }

    public final File c(String str, String str2) throws IOException {
        return q(s(str), str2);
    }

    public final File d() throws IOException {
        return new File(w(), "lock.tmp");
    }

    public final File e(String str) throws IOException {
        return q(b(), x(str));
    }

    public final File f(File file) throws IOException {
        return q(t(), file.getName());
    }

    public final File g(String str) throws IOException {
        return q(t(), x(str));
    }

    final List h() throws IOException {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = r().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        return arrayList;
    }

    final Set i(String str) throws IOException {
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = s(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    hashSet.add(file);
                }
            }
        }
        return hashSet;
    }

    final Set j() throws IOException {
        File fileT = t();
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = fileT.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().endsWith(".apk") && p(file)) {
                    hashSet.add(new d(file, file.getName().substring(0, r6.length() - 4)));
                }
            }
        }
        return hashSet;
    }

    public final void k() throws IOException {
        File fileV = v();
        String[] list = fileV.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals(Long.toString(this.f101195a))) {
                    File file = new File(fileV, str);
                    String string = file.toString();
                    long j7 = this.f101195a;
                    StringBuilder sb = new StringBuilder(string.length() + 118);
                    sb.append("FileStorage: removing directory for different version code (directory = ");
                    sb.append(string);
                    sb.append(", current version code = ");
                    sb.append(j7);
                    sb.append(")");
                    Log.d("SplitCompat", sb.toString());
                    l(file);
                }
            }
        }
    }

    final void n(String str) throws IOException {
        l(s(str));
    }

    final void o(File file) throws IOException {
        C6428k0.b(file.getParentFile().getParentFile().equals(r()), "File to remove is not a native library");
        l(file);
    }
}
