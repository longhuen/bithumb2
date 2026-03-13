package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP})
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f31279a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f31280b = "WM-";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f31281c = 23;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f31282d = 20;

    public static class a extends s {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f31283e;

        public a(int loggingLevel) {
            super(loggingLevel);
            this.f31283e = loggingLevel;
        }

        @Override // androidx.work.s
        public void a(String tag, String message, Throwable... throwables) {
            if (this.f31283e <= 3) {
                if (throwables == null || throwables.length < 1) {
                    Log.d(tag, message);
                } else {
                    Log.d(tag, message, throwables[0]);
                }
            }
        }

        @Override // androidx.work.s
        public void b(String tag, String message, Throwable... throwables) {
            if (this.f31283e <= 6) {
                if (throwables == null || throwables.length < 1) {
                    Log.e(tag, message);
                } else {
                    Log.e(tag, message, throwables[0]);
                }
            }
        }

        @Override // androidx.work.s
        public void d(String tag, String message, Throwable... throwables) {
            if (this.f31283e <= 4) {
                if (throwables == null || throwables.length < 1) {
                    Log.i(tag, message);
                } else {
                    Log.i(tag, message, throwables[0]);
                }
            }
        }

        @Override // androidx.work.s
        public void g(String tag, String message, Throwable... throwables) {
            if (this.f31283e <= 2) {
                if (throwables == null || throwables.length < 1) {
                    Log.v(tag, message);
                } else {
                    Log.v(tag, message, throwables[0]);
                }
            }
        }

        @Override // androidx.work.s
        public void h(String tag, String message, Throwable... throwables) {
            if (this.f31283e <= 5) {
                if (throwables == null || throwables.length < 1) {
                    Log.w(tag, message);
                } else {
                    Log.w(tag, message, throwables[0]);
                }
            }
        }
    }

    public s(int loggingLevel) {
    }

    public static synchronized s c() {
        try {
            if (f31279a == null) {
                f31279a = new a(3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f31279a;
    }

    public static synchronized void e(s logger) {
        f31279a = logger;
    }

    public static String f(@NonNull String tag) {
        int length = tag.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(f31280b);
        int i7 = f31282d;
        if (length >= i7) {
            sb.append(tag.substring(0, i7));
        } else {
            sb.append(tag);
        }
        return sb.toString();
    }

    public abstract void a(String tag, String message, Throwable... throwables);

    public abstract void b(String tag, String message, Throwable... throwables);

    public abstract void d(String tag, String message, Throwable... throwables);

    public abstract void g(String tag, String message, Throwable... throwables);

    public abstract void h(String tag, String message, Throwable... throwables);
}
