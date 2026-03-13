package q6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class b implements InterfaceC7836a<Boolean>, Serializable, Comparable<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155041b = -4830728138360036487L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f155042a;

    public b() {
    }

    public boolean a() {
        return this.f155042a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        boolean z7 = bVar.f155042a;
        boolean z8 = this.f155042a;
        if (z8 == z7) {
            return 0;
        }
        return z8 ? 1 : -1;
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean getValue() {
        return Boolean.valueOf(this.f155042a);
    }

    public boolean d() {
        return !this.f155042a;
    }

    public boolean e() {
        return this.f155042a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && this.f155042a == ((b) obj).a();
    }

    @Override // q6.InterfaceC7836a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void setValue(Boolean bool) {
        this.f155042a = bool.booleanValue();
    }

    public void g(boolean z7) {
        this.f155042a = z7;
    }

    public Boolean h() {
        return Boolean.valueOf(a());
    }

    public int hashCode() {
        return (this.f155042a ? Boolean.TRUE : Boolean.FALSE).hashCode();
    }

    public String toString() {
        return String.valueOf(this.f155042a);
    }

    public b(boolean z7) {
        this.f155042a = z7;
    }

    public b(Boolean bool) {
        this.f155042a = bool.booleanValue();
    }
}
