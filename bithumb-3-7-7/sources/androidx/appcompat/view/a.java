package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.annotation.b0;
import e.C6934a;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY_GROUP_PREFIX})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f8598a;

    private a(Context context) {
        this.f8598a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f8598a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f8598a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f8598a.getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        int i8 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i7 > 600) {
            return 5;
        }
        if (i7 > 960 && i8 > 720) {
            return 5;
        }
        if (i7 > 720 && i8 > 960) {
            return 5;
        }
        if (i7 >= 500) {
            return 4;
        }
        if (i7 > 640 && i8 > 480) {
            return 4;
        }
        if (i7 <= 480 || i8 <= 640) {
            return i7 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int e() {
        return this.f8598a.getResources().getDimensionPixelSize(C6934a.e.f129385k);
    }

    public int f() {
        TypedArray typedArrayObtainStyledAttributes = this.f8598a.obtainStyledAttributes(null, C6934a.m.f130197a, C6934a.b.f129121f, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(C6934a.m.f130309o, 0);
        Resources resources = this.f8598a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C6934a.e.f129383j));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f8598a.getResources().getBoolean(C6934a.c.f129234a);
    }

    public boolean h() {
        return true;
    }
}
