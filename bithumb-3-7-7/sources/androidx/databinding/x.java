package androidx.databinding;

import androidx.annotation.P;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class x<T> extends AbstractC1870b implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f20236c = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f20237b;

    public x(T t7) {
        this.f20237b = t7;
    }

    @P
    public T s() {
        return this.f20237b;
    }

    public void t(T t7) {
        if (t7 != this.f20237b) {
            this.f20237b = t7;
            q();
        }
    }

    public x() {
    }

    public x(u... uVarArr) {
        super(uVarArr);
    }
}
