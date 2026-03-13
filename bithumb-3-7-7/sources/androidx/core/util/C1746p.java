package androidx.core.util;

import android.util.Log;
import androidx.annotation.b0;
import java.io.Writer;

/* JADX INFO: renamed from: androidx.core.util.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP_PREFIX})
@Deprecated
public class C1746p extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f18926b = new StringBuilder(128);

    public C1746p(String str) {
        this.f18925a = str;
    }

    private void a() {
        if (this.f18926b.length() > 0) {
            Log.d(this.f18925a, this.f18926b.toString());
            StringBuilder sb = this.f18926b;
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
                this.f18926b.append(c7);
            }
        }
    }
}
