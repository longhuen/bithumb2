package androidx.appcompat.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8349a = "ActionBarDrawerToggleHC";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f8350b = {R.attr.homeAsUpIndicator};

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Method f8351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f8352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f8353c;

        a(Activity activity) {
            try {
                this.f8351a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f8352b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View viewFindViewById = activity.findViewById(R.id.home);
                if (viewFindViewById == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                if (viewGroup.getChildCount() != 2) {
                    return;
                }
                View childAt = viewGroup.getChildAt(0);
                childAt = childAt.getId() == 16908332 ? viewGroup.getChildAt(1) : childAt;
                if (childAt instanceof ImageView) {
                    this.f8353c = (ImageView) childAt;
                }
            }
        }
    }

    private c() {
    }

    public static Drawable a(Activity activity) {
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(f8350b);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable;
    }

    public static a b(a aVar, Activity activity, int i7) {
        if (aVar == null) {
            aVar = new a(activity);
        }
        if (aVar.f8351a != null) {
            try {
                aVar.f8352b.invoke(activity.getActionBar(), Integer.valueOf(i7));
            } catch (Exception e7) {
                Log.w(f8349a, "Couldn't set content description via JB-MR2 API", e7);
            }
        }
        return aVar;
    }

    public static a c(Activity activity, Drawable drawable, int i7) {
        a aVar = new a(activity);
        if (aVar.f8351a != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                aVar.f8351a.invoke(actionBar, drawable);
                aVar.f8352b.invoke(actionBar, Integer.valueOf(i7));
            } catch (Exception e7) {
                Log.w(f8349a, "Couldn't set home-as-up indicator via JB-MR2 API", e7);
            }
        } else {
            ImageView imageView = aVar.f8353c;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            } else {
                Log.w(f8349a, "Couldn't set home-as-up indicator");
            }
        }
        return aVar;
    }
}
