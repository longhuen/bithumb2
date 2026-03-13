package androidx.databinding;

import androidx.annotation.NonNull;
import androidx.databinding.u;

/* JADX INFO: renamed from: androidx.databinding.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1852a implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient C f19980a;

    @Override // androidx.databinding.u
    public void b(@NonNull u.a aVar) {
        synchronized (this) {
            try {
                if (this.f19980a == null) {
                    this.f19980a = new C();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19980a.a(aVar);
    }

    @Override // androidx.databinding.u
    public void p(@NonNull u.a aVar) {
        synchronized (this) {
            try {
                C c7 = this.f19980a;
                if (c7 == null) {
                    return;
                }
                c7.m(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q() {
        synchronized (this) {
            try {
                C c7 = this.f19980a;
                if (c7 == null) {
                    return;
                }
                c7.h(this, 0, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r(int i7) {
        synchronized (this) {
            try {
                C c7 = this.f19980a;
                if (c7 == null) {
                    return;
                }
                c7.h(this, i7, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
