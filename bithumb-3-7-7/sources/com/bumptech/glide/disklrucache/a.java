package com.bumptech.glide.disklrucache;

import com.scichart.core.utility.r;
import com.xshield.dc;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f91301o = "journal";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f91302p = "journal.tmp";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f91303q = "journal.bkp";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f91304r = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f91305s = "1";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final long f91306t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f91307u = "CLEAN";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f91308v = "DIRTY";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f91309w = "REMOVE";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f91310x = "READ";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f91311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f91312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f91313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f91314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f91315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f91316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f91317g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f91319i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f91321k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f91318h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap<String, d> f91320j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f91322l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f91323m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable<Void> f91324n = new CallableC0817a();

    /* JADX INFO: renamed from: com.bumptech.glide.disklrucache.a$a, reason: collision with other inner class name */
    class CallableC0817a implements Callable<Void> {
        CallableC0817a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.f91319i == null) {
                        return null;
                    }
                    a.this.L();
                    if (a.this.x()) {
                        a.this.G();
                        a.this.f91321k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0817a callableC0817a) {
            this();
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f91326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f91327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f91328c;

        /* synthetic */ c(a aVar, d dVar, CallableC0817a callableC0817a) {
            this(dVar);
        }

        private InputStream h(int i7) throws IOException {
            synchronized (a.this) {
                if (this.f91326a.f91335f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f91326a.f91334e) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f91326a.j(i7));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public void a() throws IOException {
            a.this.n(this, false);
        }

        public void b() {
            if (this.f91328c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            a.this.n(this, true);
            this.f91328c = true;
        }

        public File f(int i7) throws IOException {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f91326a.f91335f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f91326a.f91334e) {
                        this.f91327b[i7] = true;
                    }
                    fileK = this.f91326a.k(i7);
                    if (!a.this.f91311a.exists()) {
                        a.this.f91311a.mkdirs();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        public String g(int i7) throws IOException {
            InputStream inputStreamH = h(i7);
            if (inputStreamH != null) {
                return a.w(inputStreamH);
            }
            return null;
        }

        public void i(int i7, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(f(i7)), com.bumptech.glide.disklrucache.c.f91352b);
                try {
                    outputStreamWriter2.write(str);
                    com.bumptech.glide.disklrucache.c.a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    com.bumptech.glide.disklrucache.c.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private c(d dVar) {
            this.f91326a = dVar;
            this.f91327b = dVar.f91334e ? null : new boolean[a.this.f91317g];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f91331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f91332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f91333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f91334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f91335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f91336g;

        /* synthetic */ d(a aVar, String str, CallableC0817a callableC0817a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException(dc.m992(-874685141) + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f91317g) {
                throw m(strArr);
            }
            for (int i7 = 0; i7 < strArr.length; i7++) {
                try {
                    this.f91331b[i7] = Long.parseLong(strArr[i7]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i7) {
            return this.f91332c[i7];
        }

        public File k(int i7) {
            return this.f91333d[i7];
        }

        public String l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j7 : this.f91331b) {
                sb.append(' ');
                sb.append(j7);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f91330a = str;
            this.f91331b = new long[a.this.f91317g];
            this.f91332c = new File[a.this.f91317g];
            this.f91333d = new File[a.this.f91317g];
            StringBuilder sb = new StringBuilder(str);
            sb.append(k.f151057a);
            int length = sb.length();
            for (int i7 = 0; i7 < a.this.f91317g; i7++) {
                sb.append(i7);
                this.f91332c[i7] = new File(a.this.f91311a, sb.toString());
                sb.append(dc.m986(1246729632));
                this.f91333d[i7] = new File(a.this.f91311a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f91339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f91340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f91341d;

        /* synthetic */ e(a aVar, String str, long j7, File[] fileArr, long[] jArr, CallableC0817a callableC0817a) {
            this(str, j7, fileArr, jArr);
        }

        public c a() throws IOException {
            return a.this.s(this.f91338a, this.f91339b);
        }

        public File b(int i7) {
            return this.f91341d[i7];
        }

        public long c(int i7) {
            return this.f91340c[i7];
        }

        public String d(int i7) throws IOException {
            return a.w(new FileInputStream(this.f91341d[i7]));
        }

        private e(String str, long j7, File[] fileArr, long[] jArr) {
            this.f91338a = str;
            this.f91339b = j7;
            this.f91341d = fileArr;
            this.f91340c = jArr;
        }
    }

    private a(File file, int i7, int i8, long j7) {
        this.f91311a = file;
        this.f91315e = i7;
        this.f91312b = new File(file, dc.m990(1113156089));
        this.f91313c = new File(file, dc.m998(2052301727));
        this.f91314d = new File(file, dc.m990(1113156265));
        this.f91317g = i8;
        this.f91316f = j7;
    }

    private void D() throws IOException {
        q(this.f91313c);
        Iterator<d> it = this.f91320j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i7 = 0;
            if (next.f91335f == null) {
                while (i7 < this.f91317g) {
                    this.f91318h += next.f91331b[i7];
                    i7++;
                }
            } else {
                next.f91335f = null;
                while (i7 < this.f91317g) {
                    q(next.j(i7));
                    q(next.k(i7));
                    i7++;
                }
                it.remove();
            }
        }
    }

    private void E() throws IOException {
        String strM991 = dc.m991(-622136802);
        com.bumptech.glide.disklrucache.b bVar = new com.bumptech.glide.disklrucache.b(new FileInputStream(this.f91312b), com.bumptech.glide.disklrucache.c.f91351a);
        try {
            String strD = bVar.d();
            String strD2 = bVar.d();
            String strD3 = bVar.d();
            String strD4 = bVar.d();
            String strD5 = bVar.d();
            if (!f91304r.equals(strD) || !"1".equals(strD2) || !Integer.toString(this.f91315e).equals(strD3) || !Integer.toString(this.f91317g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + strM991 + strD2 + strM991 + strD4 + strM991 + strD5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    F(bVar.d());
                    i7++;
                } catch (EOFException unused) {
                    this.f91321k = i7 - this.f91320j.size();
                    if (bVar.c()) {
                        G();
                    } else {
                        this.f91319i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91312b, true), com.bumptech.glide.disklrucache.c.f91351a));
                    }
                    com.bumptech.glide.disklrucache.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.disklrucache.c.a(bVar);
            throw th;
        }
    }

    private void F(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        String strM992 = dc.m992(-874685141);
        if (iIndexOf == -1) {
            throw new IOException(strM992 + str);
        }
        int i7 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i7);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i7);
            if (iIndexOf == 6 && str.startsWith(f91309w)) {
                this.f91320j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        d dVar = this.f91320j.get(strSubstring);
        CallableC0817a callableC0817a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0817a);
            this.f91320j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(f91307u)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(dc.m986(1246556128));
            dVar.f91334e = true;
            dVar.f91335f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(f91308v)) {
            dVar.f91335f = new c(this, dVar, callableC0817a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(f91310x)) {
            return;
        }
        throw new IOException(strM992 + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void G() throws IOException {
        try {
            Writer writer = this.f91319i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91313c), com.bumptech.glide.disklrucache.c.f91351a));
            try {
                bufferedWriter.write(f91304r);
                bufferedWriter.write(r.f125598a);
                bufferedWriter.write("1");
                bufferedWriter.write(r.f125598a);
                bufferedWriter.write(Integer.toString(this.f91315e));
                bufferedWriter.write(r.f125598a);
                bufferedWriter.write(Integer.toString(this.f91317g));
                bufferedWriter.write(r.f125598a);
                bufferedWriter.write(r.f125598a);
                for (d dVar : this.f91320j.values()) {
                    if (dVar.f91335f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f91330a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f91330a + dVar.l() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f91312b.exists()) {
                    I(this.f91312b, this.f91314d, true);
                }
                I(this.f91313c, this.f91312b, false);
                this.f91314d.delete();
                this.f91319i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91312b, true), com.bumptech.glide.disklrucache.c.f91351a));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void I(File file, File file2, boolean z7) throws IOException {
        if (z7) {
            q(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() throws IOException {
        while (this.f91318h > this.f91316f) {
            H(this.f91320j.entrySet().iterator().next().getKey());
        }
    }

    private void m() {
        if (this.f91319i == null) {
            throw new IllegalStateException(dc.m992(-874684613));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n(c cVar, boolean z7) throws IOException {
        d dVar = cVar.f91326a;
        if (dVar.f91335f != cVar) {
            throw new IllegalStateException();
        }
        if (z7 && !dVar.f91334e) {
            for (int i7 = 0; i7 < this.f91317g; i7++) {
                if (!cVar.f91327b[i7]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                }
                if (!dVar.k(i7).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i8 = 0; i8 < this.f91317g; i8++) {
            File fileK = dVar.k(i8);
            if (!z7) {
                q(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i8);
                fileK.renameTo(fileJ);
                long j7 = dVar.f91331b[i8];
                long length = fileJ.length();
                dVar.f91331b[i8] = length;
                this.f91318h = (this.f91318h - j7) + length;
            }
        }
        this.f91321k++;
        dVar.f91335f = null;
        if (dVar.f91334e || z7) {
            dVar.f91334e = true;
            this.f91319i.append((CharSequence) f91307u);
            this.f91319i.append(' ');
            this.f91319i.append((CharSequence) dVar.f91330a);
            this.f91319i.append((CharSequence) dVar.l());
            this.f91319i.append('\n');
            if (z7) {
                long j8 = this.f91322l;
                this.f91322l = 1 + j8;
                dVar.f91336g = j8;
            }
        } else {
            this.f91320j.remove(dVar.f91330a);
            this.f91319i.append((CharSequence) f91309w);
            this.f91319i.append(' ');
            this.f91319i.append((CharSequence) dVar.f91330a);
            this.f91319i.append('\n');
        }
        this.f91319i.flush();
        if (this.f91318h > this.f91316f || x()) {
            this.f91323m.submit(this.f91324n);
        }
    }

    private static void q(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized c s(String str, long j7) throws IOException {
        m();
        d dVar = this.f91320j.get(str);
        CallableC0817a callableC0817a = null;
        if (j7 != -1 && (dVar == null || dVar.f91336g != j7)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0817a);
            this.f91320j.put(str, dVar);
        } else if (dVar.f91335f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0817a);
        dVar.f91335f = cVar;
        this.f91319i.append((CharSequence) f91308v);
        this.f91319i.append(' ');
        this.f91319i.append((CharSequence) str);
        this.f91319i.append('\n');
        this.f91319i.flush();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String w(InputStream inputStream) throws IOException {
        return com.bumptech.glide.disklrucache.c.c(new InputStreamReader(inputStream, com.bumptech.glide.disklrucache.c.f91352b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean x() {
        int i7 = this.f91321k;
        return i7 >= 2000 && i7 >= this.f91320j.size();
    }

    public static a y(File file, int i7, int i8, long j7) throws IOException {
        if (j7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i8 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, f91303q);
        if (file2.exists()) {
            File file3 = new File(file, f91301o);
            if (file3.exists()) {
                file2.delete();
            } else {
                I(file2, file3, false);
            }
        }
        a aVar = new a(file, i7, i8, j7);
        if (aVar.f91312b.exists()) {
            try {
                aVar.E();
                aVar.D();
                return aVar;
            } catch (IOException e7) {
                System.out.println(dc.m985(-83968596) + file + dc.m996(-61889598) + e7.getMessage() + dc.m985(-83975492));
                aVar.p();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i7, i8, j7);
        aVar2.G();
        return aVar2;
    }

    public synchronized boolean H(String str) throws IOException {
        try {
            m();
            d dVar = this.f91320j.get(str);
            if (dVar != null && dVar.f91335f == null) {
                for (int i7 = 0; i7 < this.f91317g; i7++) {
                    File fileJ = dVar.j(i7);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f91318h -= dVar.f91331b[i7];
                    dVar.f91331b[i7] = 0;
                }
                this.f91321k++;
                this.f91319i.append((CharSequence) f91309w);
                this.f91319i.append(' ');
                this.f91319i.append((CharSequence) str);
                this.f91319i.append('\n');
                this.f91320j.remove(str);
                if (x()) {
                    this.f91323m.submit(this.f91324n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void J(long j7) {
        this.f91316f = j7;
        this.f91323m.submit(this.f91324n);
    }

    public synchronized long K() {
        return this.f91318h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f91319i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f91320j.values())) {
                if (dVar.f91335f != null) {
                    dVar.f91335f.a();
                }
            }
            L();
            this.f91319i.close();
            this.f91319i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        m();
        L();
        this.f91319i.flush();
    }

    public synchronized boolean isClosed() {
        return this.f91319i == null;
    }

    public void p() throws IOException {
        close();
        com.bumptech.glide.disklrucache.c.b(this.f91311a);
    }

    public c r(String str) throws IOException {
        return s(str, -1L);
    }

    public synchronized e t(String str) throws IOException {
        m();
        d dVar = this.f91320j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f91334e) {
            return null;
        }
        for (File file : dVar.f91332c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f91321k++;
        this.f91319i.append((CharSequence) f91310x);
        this.f91319i.append(' ');
        this.f91319i.append((CharSequence) str);
        this.f91319i.append('\n');
        if (x()) {
            this.f91323m.submit(this.f91324n);
        }
        return new e(this, str, dVar.f91336g, dVar.f91332c, dVar.f91331b, null);
    }

    public File u() {
        return this.f91311a;
    }

    public synchronized long v() {
        return this.f91316f;
    }
}
