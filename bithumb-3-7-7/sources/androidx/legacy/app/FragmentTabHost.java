package androidx.legacy.app;

import android.R;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f22246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameLayout f22247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f22248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentManager f22249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TabHost.OnTabChangeListener f22251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f22252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22253h;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f22254a;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f22254a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f22254a);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f22254a = parcel.readString();
        }
    }

    static class a implements TabHost.TabContentFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f22255a;

        public a(Context context) {
            this.f22255a = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f22255a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f22256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<?> f22257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Bundle f22258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Fragment f22259d;

        b(String str, Class<?> cls, Bundle bundle) {
            this.f22256a = str;
            this.f22257b = cls;
            this.f22258c = bundle;
        }
    }

    @Deprecated
    public FragmentTabHost(Context context) {
        super(context, null);
        this.f22246a = new ArrayList<>();
        e(context, null);
    }

    private FragmentTransaction b(String str, FragmentTransaction fragmentTransaction) {
        Fragment fragment;
        b bVar = null;
        for (int i7 = 0; i7 < this.f22246a.size(); i7++) {
            b bVar2 = this.f22246a.get(i7);
            if (bVar2.f22256a.equals(str)) {
                bVar = bVar2;
            }
        }
        if (bVar == null) {
            throw new IllegalStateException("No tab known for tag " + str);
        }
        if (this.f22252g != bVar) {
            if (fragmentTransaction == null) {
                fragmentTransaction = this.f22249d.beginTransaction();
            }
            b bVar3 = this.f22252g;
            if (bVar3 != null && (fragment = bVar3.f22259d) != null) {
                fragmentTransaction.detach(fragment);
            }
            Fragment fragment2 = bVar.f22259d;
            if (fragment2 == null) {
                Fragment fragmentInstantiate = Fragment.instantiate(this.f22248c, bVar.f22257b.getName(), bVar.f22258c);
                bVar.f22259d = fragmentInstantiate;
                fragmentTransaction.add(this.f22250e, fragmentInstantiate, bVar.f22256a);
            } else {
                fragmentTransaction.attach(fragment2);
            }
            this.f22252g = bVar;
        }
        return fragmentTransaction;
    }

    private void c() {
        if (this.f22247b == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.f22250e);
            this.f22247b = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.f22250e);
        }
    }

    private void d(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.f22247b = frameLayout2;
            frameLayout2.setId(this.f22250e);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.f22250e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Deprecated
    public void a(TabHost.TabSpec tabSpec, Class<?> cls, Bundle bundle) {
        tabSpec.setContent(new a(this.f22248c));
        String tag = tabSpec.getTag();
        b bVar = new b(tag, cls, bundle);
        if (this.f22253h) {
            Fragment fragmentFindFragmentByTag = this.f22249d.findFragmentByTag(tag);
            bVar.f22259d = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag != null && !fragmentFindFragmentByTag.isDetached()) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.f22249d.beginTransaction();
                fragmentTransactionBeginTransaction.detach(bVar.f22259d);
                fragmentTransactionBeginTransaction.commit();
            }
        }
        this.f22246a.add(bVar);
        addTab(tabSpec);
    }

    @Deprecated
    public void f(Context context, FragmentManager fragmentManager) {
        d(context);
        super.setup();
        this.f22248c = context;
        this.f22249d = fragmentManager;
        c();
    }

    @Deprecated
    public void g(Context context, FragmentManager fragmentManager, int i7) {
        d(context);
        super.setup();
        this.f22248c = context;
        this.f22249d = fragmentManager;
        this.f22250e = i7;
        c();
        this.f22247b.setId(i7);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        FragmentTransaction fragmentTransactionBeginTransaction = null;
        for (int i7 = 0; i7 < this.f22246a.size(); i7++) {
            b bVar = this.f22246a.get(i7);
            Fragment fragmentFindFragmentByTag = this.f22249d.findFragmentByTag(bVar.f22256a);
            bVar.f22259d = fragmentFindFragmentByTag;
            if (fragmentFindFragmentByTag != null && !fragmentFindFragmentByTag.isDetached()) {
                if (bVar.f22256a.equals(currentTabTag)) {
                    this.f22252g = bVar;
                } else {
                    if (fragmentTransactionBeginTransaction == null) {
                        fragmentTransactionBeginTransaction = this.f22249d.beginTransaction();
                    }
                    fragmentTransactionBeginTransaction.detach(bVar.f22259d);
                }
            }
        }
        this.f22253h = true;
        FragmentTransaction fragmentTransactionB = b(currentTabTag, fragmentTransactionBeginTransaction);
        if (fragmentTransactionB != null) {
            fragmentTransactionB.commit();
            this.f22249d.executePendingTransactions();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22253h = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f22254a);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22254a = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String str) {
        FragmentTransaction fragmentTransactionB;
        if (this.f22253h && (fragmentTransactionB = b(str, null)) != null) {
            fragmentTransactionB.commit();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f22251f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener onTabChangeListener) {
        this.f22251f = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public FragmentTabHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22246a = new ArrayList<>();
        e(context, attributeSet);
    }
}
