package androidx.legacy.app;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class e extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f22295j = "FragStatePagerAdapter";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f22296k = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FragmentManager f22297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FragmentTransaction f22298f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<Fragment.SavedState> f22299g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<Fragment> f22300h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Fragment f22301i = null;

    @Deprecated
    public e(FragmentManager fragmentManager) {
        this.f22297e = fragmentManager;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void b(ViewGroup viewGroup, int i7, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f22298f == null) {
            this.f22298f = this.f22297e.beginTransaction();
        }
        while (this.f22299g.size() <= i7) {
            this.f22299g.add(null);
        }
        this.f22299g.set(i7, fragment.isAdded() ? this.f22297e.saveFragmentInstanceState(fragment) : null);
        this.f22300h.set(i7, null);
        this.f22298f.remove(fragment);
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void d(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f22298f;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitAllowingStateLoss();
            this.f22298f = null;
            this.f22297e.executePendingTransactions();
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public Object j(ViewGroup viewGroup, int i7) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f22300h.size() > i7 && (fragment = this.f22300h.get(i7)) != null) {
            return fragment;
        }
        if (this.f22298f == null) {
            this.f22298f = this.f22297e.beginTransaction();
        }
        Fragment fragmentV = v(i7);
        if (this.f22299g.size() > i7 && (savedState = this.f22299g.get(i7)) != null) {
            fragmentV.setInitialSavedState(savedState);
        }
        while (this.f22300h.size() <= i7) {
            this.f22300h.add(null);
        }
        fragmentV.setMenuVisibility(false);
        c.e(fragmentV, false);
        this.f22300h.set(i7, fragmentV);
        this.f22298f.add(viewGroup.getId(), fragmentV);
        return fragmentV;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public boolean k(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void n(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f22299g.clear();
            this.f22300h.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f22299g.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i7 = Integer.parseInt(str.substring(1));
                    Fragment fragment = this.f22297e.getFragment(bundle, str);
                    if (fragment != null) {
                        while (this.f22300h.size() <= i7) {
                            this.f22300h.add(null);
                        }
                        c.c(fragment, false);
                        this.f22300h.set(i7, fragment);
                    } else {
                        Log.w(f22295j, "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public Parcelable o() {
        Bundle bundle;
        if (this.f22299g.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f22299g.size()];
            this.f22299g.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i7 = 0; i7 < this.f22300h.size(); i7++) {
            Fragment fragment = this.f22300h.get(i7);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f22297e.putFragment(bundle, "f" + i7, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.a
    @Deprecated
    public void q(ViewGroup viewGroup, int i7, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f22301i;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                c.e(this.f22301i, false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                c.e(fragment, true);
            }
            this.f22301i = fragment;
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
}
