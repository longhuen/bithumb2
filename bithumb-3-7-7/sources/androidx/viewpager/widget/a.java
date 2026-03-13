package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f29770c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29771d = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSetObservable f29772a = new DataSetObservable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSetObserver f29773b;

    @Deprecated
    public void a(@NonNull View view, int i7, @NonNull Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void b(@NonNull ViewGroup viewGroup, int i7, @NonNull Object obj) {
        a(viewGroup, i7, obj);
    }

    @Deprecated
    public void c(@NonNull View view) {
    }

    public void d(@NonNull ViewGroup viewGroup) {
        c(viewGroup);
    }

    public abstract int e();

    public int f(@NonNull Object obj) {
        return -1;
    }

    @P
    public CharSequence g(int i7) {
        return null;
    }

    public float h(int i7) {
        return 1.0f;
    }

    @NonNull
    @Deprecated
    public Object i(@NonNull View view, int i7) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @NonNull
    public Object j(@NonNull ViewGroup viewGroup, int i7) {
        return i(viewGroup, i7);
    }

    public abstract boolean k(@NonNull View view, @NonNull Object obj);

    public void l() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f29773b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f29772a.notifyChanged();
    }

    public void m(@NonNull DataSetObserver dataSetObserver) {
        this.f29772a.registerObserver(dataSetObserver);
    }

    public void n(@P Parcelable parcelable, @P ClassLoader classLoader) {
    }

    @P
    public Parcelable o() {
        return null;
    }

    @Deprecated
    public void p(@NonNull View view, int i7, @NonNull Object obj) {
    }

    public void q(@NonNull ViewGroup viewGroup, int i7, @NonNull Object obj) {
        p(viewGroup, i7, obj);
    }

    void r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f29773b = dataSetObserver;
        }
    }

    @Deprecated
    public void s(@NonNull View view) {
    }

    public void t(@NonNull ViewGroup viewGroup) {
        s(viewGroup);
    }

    public void u(@NonNull DataSetObserver dataSetObserver) {
        this.f29772a.unregisterObserver(dataSetObserver);
    }
}
