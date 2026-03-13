package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
final class d implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f23188g = "MultiDex";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f23189h = "classes";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f23190i = ".dex";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f23191j = ".classes";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f23192k = ".zip";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f23193l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f23194m = "multidex.version";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f23195n = "timestamp";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f23196o = "crc";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f23197p = "dex.number";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f23198q = "dex.crc.";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f23199r = "dex.time.";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f23200s = 16384;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f23201t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f23202u = "MultiDex.lock";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f23203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f23205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RandomAccessFile f23206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FileChannel f23207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileLock f23208f;

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals(d.f23202u);
        }
    }

    private static class b extends File {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f23210a;

        public b(File file, String str) {
            super(file, str);
            this.f23210a = -1L;
        }
    }

    d(File file, File file2) throws Throwable {
        Log.i(f23188g, "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f23203a = file;
        this.f23205c = file2;
        this.f23204b = g(file);
        File file3 = new File(file2, f23202u);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f23206d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f23207e = channel;
            try {
                Log.i(f23188g, "Blocking on lock " + file3.getPath());
                this.f23208f = channel.lock();
                Log.i(f23188g, file3.getPath() + " locked");
            } catch (IOException e7) {
                e = e7;
                b(this.f23207e);
                throw e;
            } catch (Error e8) {
                e = e8;
                b(this.f23207e);
                throw e;
            } catch (RuntimeException e9) {
                e = e9;
                b(this.f23207e);
                throw e;
            }
        } catch (IOException e10) {
            e = e10;
            b(this.f23206d);
            throw e;
        } catch (Error e11) {
            e = e11;
            b(this.f23206d);
            throw e;
        } catch (RuntimeException e12) {
            e = e12;
            b(this.f23206d);
            throw e;
        }
    }

    private void a() {
        File[] fileArrListFiles = this.f23205c.listFiles(new a());
        if (fileArrListFiles == null) {
            Log.w(f23188g, "Failed to list secondary dex dir content (" + this.f23205c.getPath() + ").");
            return;
        }
        for (File file : fileArrListFiles) {
            Log.i(f23188g, "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i(f23188g, "Deleted old file " + file.getPath());
            } else {
                Log.w(f23188g, "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e7) {
            Log.w(f23188g, "Failed to close resource", e7);
        }
    }

    private static void c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, f23192k, file.getParentFile());
        Log.i(f23188g, "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i7 = inputStream.read(bArr); i7 != -1; i7 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i7);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i(f23188g, "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    b(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences d(Context context) {
        return context.getSharedPreferences(f23194m, 4);
    }

    private static long f(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long g(File file) throws IOException {
        long jC = f.c(file);
        return jC == -1 ? jC - 1 : jC;
    }

    private static boolean i(Context context, File file, long j7, String str) {
        SharedPreferences sharedPreferencesD = d(context);
        if (sharedPreferencesD.getLong(str + "timestamp", -1L) == f(file)) {
            if (sharedPreferencesD.getLong(str + f23196o, -1L) == j7) {
                return false;
            }
        }
        return true;
    }

    private List<b> k(Context context, String str) throws IOException {
        Log.i(f23188g, "loading existing secondary dex files");
        String str2 = this.f23203a.getName() + f23191j;
        SharedPreferences sharedPreferencesD = d(context);
        int i7 = sharedPreferencesD.getInt(str + f23197p, 1);
        ArrayList arrayList = new ArrayList(i7 + (-1));
        int i8 = 2;
        while (i8 <= i7) {
            b bVar = new b(this.f23205c, str2 + i8 + f23192k);
            if (!bVar.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + bVar.getPath() + "'");
            }
            bVar.f23210a = g(bVar);
            long j7 = sharedPreferencesD.getLong(str + f23198q + i8, -1L);
            long j8 = sharedPreferencesD.getLong(str + f23199r + i8, -1L);
            long jLastModified = bVar.lastModified();
            if (j8 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesD;
                if (j7 == bVar.f23210a) {
                    arrayList.add(bVar);
                    i8++;
                    sharedPreferencesD = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + bVar + " (key \"" + str + "\"), expected modification time: " + j8 + ", modification time: " + jLastModified + ", expected crc: " + j7 + ", file crc: " + bVar.f23210a);
        }
        return arrayList;
    }

    private List<b> l() throws IOException {
        boolean z7;
        String str = this.f23203a.getName() + f23191j;
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f23203a);
        try {
            ZipEntry entry = zipFile.getEntry(f23189h + 2 + f23190i);
            int i7 = 2;
            while (entry != null) {
                b bVar = new b(this.f23205c, str + i7 + f23192k);
                arrayList.add(bVar);
                Log.i(f23188g, "Extraction is needed for file " + bVar);
                int i8 = 0;
                boolean z8 = false;
                while (i8 < 3 && !z8) {
                    int i9 = i8 + 1;
                    c(zipFile, entry, bVar, str);
                    try {
                        bVar.f23210a = g(bVar);
                        z7 = true;
                    } catch (IOException e7) {
                        Log.w(f23188g, "Failed to read crc from " + bVar.getAbsolutePath(), e7);
                        z7 = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z7 ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(bVar.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(bVar.length());
                    sb.append(" - crc: ");
                    sb.append(bVar.f23210a);
                    Log.i(f23188g, sb.toString());
                    if (!z7) {
                        bVar.delete();
                        if (bVar.exists()) {
                            Log.w(f23188g, "Failed to delete corrupted secondary dex '" + bVar.getPath() + "'");
                        }
                    }
                    z8 = z7;
                    i8 = i9;
                }
                if (!z8) {
                    throw new IOException("Could not create zip file " + bVar.getAbsolutePath() + " for secondary dex (" + i7 + ")");
                }
                i7++;
                entry = zipFile.getEntry(f23189h + i7 + f23190i);
            }
            try {
                zipFile.close();
            } catch (IOException e8) {
                Log.w(f23188g, "Failed to close resource", e8);
            }
            return arrayList;
        } finally {
        }
    }

    private static void m(Context context, String str, long j7, long j8, List<b> list) {
        SharedPreferences.Editor editorEdit = d(context).edit();
        editorEdit.putLong(str + "timestamp", j7);
        editorEdit.putLong(str + f23196o, j8);
        editorEdit.putInt(str + f23197p, list.size() + 1);
        int i7 = 2;
        for (b bVar : list) {
            editorEdit.putLong(str + f23198q + i7, bVar.f23210a);
            editorEdit.putLong(str + f23199r + i7, bVar.lastModified());
            i7++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23208f.release();
        this.f23207e.close();
        this.f23206d.close();
    }

    List<? extends File> j(Context context, String str, boolean z7) throws IOException {
        List<b> listL;
        List<b> listK;
        Log.i(f23188g, "MultiDexExtractor.load(" + this.f23203a.getPath() + ", " + z7 + ", " + str + ")");
        if (!this.f23208f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z7 && !i(context, this.f23203a, this.f23204b, str)) {
            try {
                listK = k(context, str);
            } catch (IOException e7) {
                Log.w(f23188g, "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e7);
                listL = l();
                m(context, str, f(this.f23203a), this.f23204b, listL);
                listK = listL;
            }
            Log.i(f23188g, "load found " + listK.size() + " secondary dex files");
            return listK;
        }
        if (z7) {
            Log.i(f23188g, "Forced extraction must be performed.");
        } else {
            Log.i(f23188g, "Detected that extraction must be performed.");
        }
        listL = l();
        m(context, str, f(this.f23203a), this.f23204b, listL);
        listK = listL;
        Log.i(f23188g, "load found " + listK.size() + " secondary dex files");
        return listK;
    }
}
