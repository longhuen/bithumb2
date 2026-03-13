package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f8599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8600b;

    public interface a {
        void a(b bVar);

        boolean b(b bVar, Menu menu);

        boolean c(b bVar, MenuItem menuItem);

        boolean d(b bVar, Menu menu);
    }

    public abstract void c();

    public abstract View d();

    public abstract Menu e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public Object h() {
        return this.f8599a;
    }

    public abstract CharSequence i();

    public boolean j() {
        return this.f8600b;
    }

    public abstract void k();

    public boolean l() {
        return false;
    }

    @b0({b0.a.LIBRARY_GROUP_PREFIX})
    public boolean m() {
        return true;
    }

    public abstract void n(View view);

    public abstract void o(int i7);

    public abstract void p(CharSequence charSequence);

    public void q(Object obj) {
        this.f8599a = obj;
    }

    public abstract void r(int i7);

    public abstract void s(CharSequence charSequence);

    public void t(boolean z7) {
        this.f8600b = z7;
    }
}
