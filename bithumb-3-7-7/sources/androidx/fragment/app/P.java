package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
final class P extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f22069b = new StringBuilder(128);

    P(String str) {
        this.f22068a = str;
    }

    private void a() {
        if (this.f22069b.length() > 0) {
            Log.d(this.f22068a, this.f22069b.toString());
            StringBuilder sb = this.f22069b;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            char c7 = cArr[i7 + i9];
            if (c7 == '\n') {
                a();
            } else {
                this.f22069b.append(c7);
            }
        }
    }
}
