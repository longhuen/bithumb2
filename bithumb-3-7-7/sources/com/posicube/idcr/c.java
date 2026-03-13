package com.posicube.idcr;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    class a implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f118338a;

        a(String[] strArr) {
            this.f118338a = strArr;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (this.f118338a.length == 0) {
                return true;
            }
            String lowerCase = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
            for (String str2 : this.f118338a) {
                if (lowerCase.equals(str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean a(String str) {
        File parentFile;
        if (str == null || str.isEmpty() || (parentFile = new File(str).getParentFile()) == null) {
            return false;
        }
        if (parentFile.isDirectory()) {
            return true;
        }
        return parentFile.mkdirs();
    }

    public static String[] b(String str, String[] strArr) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Empty directory path");
        }
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("Invalid directory path");
        }
        File[] fileArrListFiles = file.listFiles(c(strArr));
        for (File file2 : fileArrListFiles) {
            try {
                arrayList.add(file2.getCanonicalPath());
            } catch (IOException unused) {
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static FilenameFilter c(String[] strArr) {
        return new a(strArr);
    }

    public static byte[] d(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile() && file.canRead()) {
            try {
                return Files.readAllBytes(file.toPath());
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static boolean e(String str, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        if (str != null && !str.equalsIgnoreCase("") && bArr != null && bArr.length != 0) {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!parentFile.isDirectory()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(bArr);
                    try {
                        fileOutputStream.close();
                        return true;
                    } catch (Exception unused) {
                        return true;
                    }
                } catch (FileNotFoundException unused2) {
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return false;
                } catch (IOException unused4) {
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception unused5) {
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused6) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused7) {
            } catch (IOException unused8) {
            } catch (Throwable th3) {
                fileOutputStream = null;
                th = th3;
            }
        }
        return false;
    }
}
