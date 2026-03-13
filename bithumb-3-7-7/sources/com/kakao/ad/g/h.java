package com.kakao.ad.g;

import android.content.Context;
import com.raonsecure.oms.auth.o.oms_db;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f106569a;

    public static synchronized String a(Context context) {
        try {
            if (f106569a == null) {
                File file = new File(context.getFilesDir(), "MOBILE_REPORT_LIBRARY_INSTALLATION");
                try {
                    if (!file.exists()) {
                        b(file);
                    }
                    f106569a = a(file);
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f106569a;
    }

    private static void b(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(UUID.randomUUID().toString().getBytes());
        } finally {
            fileOutputStream.close();
        }
    }

    private static String a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, oms_db.f122482u);
        byte[] bArr = new byte[(int) randomAccessFile.length()];
        try {
            randomAccessFile.readFully(bArr);
            randomAccessFile.close();
            return new String(bArr);
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }
}
