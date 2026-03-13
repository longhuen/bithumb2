package androidx.transition;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
class v0 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f29468a;

    v0(IBinder iBinder) {
        this.f29468a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof v0) && ((v0) obj).f29468a.equals(this.f29468a);
    }

    public int hashCode() {
        return this.f29468a.hashCode();
    }
}
