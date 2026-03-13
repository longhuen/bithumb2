package com.softsecurity.transkey.i;

import com.softsecurity.transkey.pattern.zhanghai.g;
import java.io.PrintStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.Security;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f126637a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f126638b = "I2P";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f126639c = "I2P Security Provider v0.1, implementingseveral algorithms used by I2P.";

    class a implements PrivilegedAction<Void> {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void run() {
            c.this.c();
            return null;
        }
    }

    public c() {
        super(f126638b, 0.1d, f126639c);
        AccessController.doPrivileged(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        put(g.a("u\u000eK\u0018Y\f]/Q\f]\u0018LEk#yF\t"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^\u000b8\u0019A"));
        put(g.a(" ]\u0012~\n[\u001fW\u0019AE}\u000f|8y"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u0014<\u00039^\u0013\u0015!69\u0013,\u001f*\t"));
        put(g.a(" ]\u0012h\nQ\u0019\u007f\u000eV\u000eJ\nL\u0004JE}\u000f|8y"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u0014<\u00039^\u0013\u0015! 9\u0019*7=\u001e=\u00029\u00047\u0002"));
        put(g.a("k\u0002_\u0005Y\u001fM\u0019]Ek#y^\tYO\u0002L\u0003}\u000f|8y"), com.softsecurity.transkey.sha.b.a("6\u0015,^1B(^;\u0002!\u0000,\u001fv\u0015<\u0014+\u0011v5<4\u000b1\u001d\u001e?\u00196\u0015"));
        put(g.a("*T\f\u0016*T\u0002Y\u0018\u0016 ]\u0012~\n[\u001fW\u0019AE\tE\u000bE\t[\tE\t[\b"), com.softsecurity.transkey.sha.b.a("5<4\u000b1"));
        put(g.a("*T\f\u0016*T\u0002Y\u0018\u0016 ]\u0012~\n[\u001fW\u0019AEw\"|E\tE\u000bE\t[\tE\t[\b"), com.softsecurity.transkey.sha.b.a("5<4\u000b1"));
        put(g.a("*T\f\u0016*T\u0002Y\u0018\u0016 ]\u0012h\nQ\u0019\u007f\u000eV\u000eJ\nL\u0004JE\tE\u000bE\t[\tE\t[\b"), com.softsecurity.transkey.sha.b.a("5<4\u000b1"));
        put(g.a("*T\f\u0016*T\u0002Y\u0018\u0016 ]\u0012h\nQ\u0019\u007f\u000eV\u000eJ\nL\u0004JEw\"|E\tE\u000bE\t[\tE\t[\b"), com.softsecurity.transkey.sha.b.a("5<4\u000b1"));
        put(g.a("y\u0007_Ey\u0007Q\nKEk\u0002_\u0005Y\u001fM\u0019]E\tE\u000bE\t[\tE\t[\t"), com.softsecurity.transkey.sha.b.a("#\u00101mAj\u00071\u000405<4\u000b1"));
        put(g.a("y\u0007_Ey\u0007Q\nKEk\u0002_\u0005Y\u001fM\u0019]Ew\"|E\tE\u000bE\t[\tE\t[\t"), com.softsecurity.transkey.sha.b.a("#\u00101mAj\u00071\u000405<4\u000b1"));
        put(g.a("s\u000eA-Y\bL\u0004J\u0012\u0016/p"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u0013\u0015!69\u0013,\u001f*\t"));
        put(g.a(" ]\u0012~\n[\u001fW\u0019AE|\u0002^\rQ\u000ep\u000eT\u0007U\nV"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u0013\u0015!69\u0013,\u001f*\t"));
        put(g.a(" ]\u0012~\n[\u001fW\u0019AE}\u0007\u007f\nU\nT"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u0013\u0015!69\u0013,\u001f*\t"));
        put(g.a("s\u000eA;Y\u0002J,]\u0005]\u0019Y\u001fW\u0019\u0016/p"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u0013\u0015! 9\u0019*7=\u001e=\u00029\u00047\u0002"));
        put(g.a(" ]\u0012h\nQ\u0019\u007f\u000eV\u000eJ\nL\u0004JE|\u0002^\rQ\u000ep\u000eT\u0007U\nV"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u0013\u0015! 9\u0019*7=\u001e=\u00029\u00047\u0002"));
        put(g.a(" ]\u0012h\nQ\u0019\u007f\u000eV\u000eJ\nL\u0004JE}\u0007\u007f\nU\nT"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u0013\u0015! 9\u0019*7=\u001e=\u00029\u00047\u0002"));
        put(g.a("k\u0002_\u0005Y\u001fM\u0019]Ek#yY\r]O\u0002L\u0003}\u0007\u007f\nU\nT"), com.softsecurity.transkey.sha.b.a("\u001e=\u0004v\u0019j\u0000v\u0013*\t(\u00047^=\u001c?\u00115\u00114^\u001d\u001c\u001f\u00115\u00114#1\u0017\u001d\u001e?\u00196\u0015"));
        put(g.a("y\u0007_Ey\u0007Q\nKEs\u000eA-Y\bL\u0004J\u0012\u0016Z\u0016X\u0016Z\fE\u000fE\nE\tE\t"), com.softsecurity.transkey.sha.b.a("5479\u001d9\u001c"));
        put(g.a("y\u0007_Ey\u0007Q\nKEs\u000eA-Y\bL\u0004J\u0012\u0016$q/\u0016Z\u0016X\u0016Z\fE\u000fE\nE\tE\t"), com.softsecurity.transkey.sha.b.a("5479\u001d9\u001c"));
        put(g.a("y\u0007_Ey\u0007Q\nKEs\u000eA;Y\u0002J,]\u0005]\u0019Y\u001fW\u0019\u0016Z\u0016X\u0016Z\fE\u000fE\nE\tE\t"), com.softsecurity.transkey.sha.b.a("5479\u001d9\u001c"));
        put(g.a("y\u0007_Ey\u0007Q\nKEs\u000eA;Y\u0002J,]\u0005]\u0019Y\u001fW\u0019\u0016$q/\u0016Z\u0016X\u0016Z\fE\u000fE\nE\tE\t"), com.softsecurity.transkey.sha.b.a("5479\u001d9\u001c"));
        put(g.a("*T\f\u0016*T\u0002Y\u0018\u00168Q\fV\nL\u001eJ\u000e\u0016Z\u0016X\u0016Z\fE\u000fE\nE\tE\t"), com.softsecurity.transkey.sha.b.a("#\u00101jEn\u00071\u000405479\u001d9\u001c"));
        put(g.a("*T\f\u0016*T\u0002Y\u0018\u00168Q\fV\nL\u001eJ\u000e\u0016$q/\u0016Z\u0016X\u0016Z\fE\u000fE\nE\tE\t"), com.softsecurity.transkey.sha.b.a("#\u00101jEn\u00071\u000405479\u001d9\u001c"));
    }

    public static void d() {
        synchronized (c.class) {
            if (!f126637a) {
                try {
                    c cVar = new c();
                    Provider[] providers = Security.getProviders();
                    for (int i7 = 0; i7 < providers.length; i7++) {
                        if (providers[i7].getName().equals(g.a("){"))) {
                            Security.insertProviderAt(cVar, i7);
                            f126637a = true;
                            return;
                        }
                    }
                    Security.addProvider(cVar);
                    f126637a = true;
                } catch (SecurityException e7) {
                    PrintStream printStream = System.out;
                    StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.sha.b.a("\u000f1\n>bP\u001b\u001f-\u001c<P6\u001f,P1\u001e+\u00049\u001c4P\u0011B\bP(\u00027\u00061\u0014=\u0002bP"));
                    sbInsert.append(e7);
                    printStream.println(sbInsert.toString());
                }
            }
        }
    }
}
