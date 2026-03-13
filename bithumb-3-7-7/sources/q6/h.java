package q6;

import com.raonsecure.touchen.onepass.sdk.tokenmanager.biotoken.OPBioAuthKeyManager;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class h<T> implements InterfaceC7836a<T>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f155053b = 86241875189L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f155054a;

    public h() {
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() == obj.getClass()) {
            return this.f155054a.equals(((h) obj).f155054a);
        }
        return false;
    }

    @Override // q6.InterfaceC7836a
    public T getValue() {
        return this.f155054a;
    }

    public int hashCode() {
        T t7 = this.f155054a;
        if (t7 == null) {
            return 0;
        }
        return t7.hashCode();
    }

    @Override // q6.InterfaceC7836a
    public void setValue(T t7) {
        this.f155054a = t7;
    }

    public String toString() {
        T t7 = this.f155054a;
        return t7 == null ? OPBioAuthKeyManager.f123414o : t7.toString();
    }

    public h(T t7) {
        this.f155054a = t7;
    }
}
