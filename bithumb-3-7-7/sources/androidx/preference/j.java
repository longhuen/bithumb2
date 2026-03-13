package androidx.preference;

import androidx.annotation.P;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public boolean a(String str, boolean z7) {
        return z7;
    }

    public float b(String str, float f7) {
        return f7;
    }

    public int c(String str, int i7) {
        return i7;
    }

    public long d(String str, long j7) {
        return j7;
    }

    @P
    public String e(String str, @P String str2) {
        return str2;
    }

    @P
    public Set<String> f(String str, @P Set<String> set) {
        return set;
    }

    public void g(String str, boolean z7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void h(String str, float f7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void i(String str, int i7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void j(String str, long j7) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void k(String str, @P String str2) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }

    public void l(String str, @P Set<String> set) {
        throw new UnsupportedOperationException("Not implemented on this data store");
    }
}
