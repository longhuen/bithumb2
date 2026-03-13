package androidx.legacy.app;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class d extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f22290h = "FragmentPagerAdapter";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f22291i = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FragmentManager f22292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FragmentTransaction f22293f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Fragment f22294g = null;

    @Deprecated
    public d(FragmentManager fragmentManager) {
        this.f22292e = fragmentManager;
    }

    private static String x(int i7, long j7) {
        return "android:switcher:" + i7 + ":" + j7;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void b(ViewGroup viewGroup, int i7, Object obj) {
        if (this.f22293f == null) {
            this.f22293f = this.f22292e.beginTransaction();
        }
        this.f22293f.detach((Fragment) obj);
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void d(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f22293f;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitAllowingStateLoss();
            this.f22293f = null;
            this.f22292e.executePendingTransactions();
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public Object j(ViewGroup viewGroup, int i7) {
        if (this.f22293f == null) {
            this.f22293f = this.f22292e.beginTransaction();
        }
        long jW = w(i7);
        Fragment fragmentFindFragmentByTag = this.f22292e.findFragmentByTag(x(viewGroup.getId(), jW));
        if (fragmentFindFragmentByTag != null) {
            this.f22293f.attach(fragmentFindFragmentByTag);
        } else {
            fragmentFindFragmentByTag = v(i7);
            this.f22293f.add(viewGroup.getId(), fragmentFindFragmentByTag, x(viewGroup.getId(), jW));
        }
        if (fragmentFindFragmentByTag != this.f22294g) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            c.e(fragmentFindFragmentByTag, false);
        }
        return fragmentFindFragmentByTag;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public boolean k(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void n(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public Parcelable o() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void q(ViewGroup viewGroup, int i7, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f22294g;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                c.e(this.f22294g, false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                c.e(fragment, true);
            }
            this.f22294g = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void t(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Deprecated
    public abstract Fragment v(int i7);

    @Deprecated
    public long w(int i7) {
        return i7;
    }
}
