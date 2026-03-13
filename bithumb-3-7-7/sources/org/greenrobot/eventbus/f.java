package org.greenrobot.eventbus;

import android.util.Log;
import com.scichart.core.utility.r;
import com.xshield.dc;
import java.io.PrintStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public interface f {

    public static class a implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final boolean f151465b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f151466a;

        static {
            boolean z7;
            try {
                Class.forName("android.util.Log");
                z7 = true;
            } catch (ClassNotFoundException unused) {
                z7 = false;
            }
            f151465b = z7;
        }

        public a(String str) {
            this.f151466a = str;
        }

        public static boolean c() {
            return f151465b;
        }

        @Override // org.greenrobot.eventbus.f
        public void a(Level level, String str, Throwable th) {
            if (level != Level.OFF) {
                Log.println(d(level), this.f151466a, str + r.f125598a + Log.getStackTraceString(th));
            }
        }

        @Override // org.greenrobot.eventbus.f
        public void b(Level level, String str) {
            if (level != Level.OFF) {
                Log.println(d(level), this.f151466a, str);
            }
        }

        protected int d(Level level) {
            int iIntValue = level.intValue();
            if (iIntValue < 800) {
                return iIntValue < 500 ? 2 : 3;
            }
            if (iIntValue < 900) {
                return 4;
            }
            return iIntValue < 1000 ? 5 : 6;
        }
    }

    public static class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Logger f151467a;

        public b(String str) {
            this.f151467a = Logger.getLogger(str);
        }

        @Override // org.greenrobot.eventbus.f
        public void a(Level level, String str, Throwable th) {
            this.f151467a.log(level, str, th);
        }

        @Override // org.greenrobot.eventbus.f
        public void b(Level level, String str) {
            this.f151467a.log(level, str);
        }
    }

    public static class c implements f {
        @Override // org.greenrobot.eventbus.f
        public void a(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println(dc.m990(1113150625) + level + "] " + str);
            th.printStackTrace(printStream);
        }

        @Override // org.greenrobot.eventbus.f
        public void b(Level level, String str) {
            System.out.println(dc.m990(1113150625) + level + "] " + str);
        }
    }

    void a(Level level, String str, Throwable th);

    void b(Level level, String str);
}
