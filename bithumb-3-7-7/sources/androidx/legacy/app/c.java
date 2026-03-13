package androidx.legacy.app;

import android.app.Activity;
import android.app.Fragment;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.W;
import androidx.annotation.b0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e f22284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f22285b;

    @W(15)
    static class a extends d {
        a() {
        }

        @Override // androidx.legacy.app.c.d, androidx.legacy.app.c.e
        public void c(Fragment fragment, boolean z7) {
            fragment.setUserVisibleHint(z7);
        }
    }

    @W(23)
    static class b extends a {
        b() {
        }

        @Override // androidx.legacy.app.c.d, androidx.legacy.app.c.e
        public void a(Fragment fragment, String[] strArr, int i7) {
            fragment.requestPermissions(strArr, i7);
        }

        @Override // androidx.legacy.app.c.d, androidx.legacy.app.c.e
        public boolean b(Fragment fragment, String str) {
            return fragment.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: renamed from: androidx.legacy.app.c$c, reason: collision with other inner class name */
    @W(24)
    static class C0178c extends b {
        C0178c() {
        }

        @Override // androidx.legacy.app.c.a, androidx.legacy.app.c.d, androidx.legacy.app.c.e
        public void c(Fragment fragment, boolean z7) {
            fragment.setUserVisibleHint(z7);
        }
    }

    static class d implements e {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String[] f22286a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Fragment f22287b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f22288c;

            a(String[] strArr, Fragment fragment, int i7) {
                this.f22286a = strArr;
                this.f22287b = fragment;
                this.f22288c = i7;
            }

            @Override // java.lang.Runnable
            public void run() {
                int[] iArr = new int[this.f22286a.length];
                Activity activity = this.f22287b.getActivity();
                if (activity != null) {
                    PackageManager packageManager = activity.getPackageManager();
                    String packageName = activity.getPackageName();
                    int length = this.f22286a.length;
                    for (int i7 = 0; i7 < length; i7++) {
                        iArr[i7] = packageManager.checkPermission(this.f22286a[i7], packageName);
                    }
                } else {
                    Arrays.fill(iArr, -1);
                }
                ((f) this.f22287b).onRequestPermissionsResult(this.f22288c, this.f22286a, iArr);
            }
        }

        d() {
        }

        @Override // androidx.legacy.app.c.e
        public void a(Fragment fragment, String[] strArr, int i7) {
            new Handler(Looper.getMainLooper()).post(new a(strArr, fragment, i7));
        }

        @Override // androidx.legacy.app.c.e
        public boolean b(Fragment fragment, String str) {
            return false;
        }

        @Override // androidx.legacy.app.c.e
        public void c(Fragment fragment, boolean z7) {
        }
    }

    interface e {
        void a(Fragment fragment, String[] strArr, int i7);

        boolean b(Fragment fragment, String str);

        void c(Fragment fragment, boolean z7);
    }

    @Deprecated
    public interface f {
        @Deprecated
        void onRequestPermissionsResult(int i7, @NonNull String[] strArr, @NonNull int[] iArr);
    }

    @Deprecated
    public interface g {
        @Deprecated
        boolean a(Fragment fragment, String[] strArr, int i7);
    }

    static {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 24) {
            f22284a = new C0178c();
        } else if (i7 >= 23) {
            f22284a = new b();
        } else {
            f22284a = new a();
        }
    }

    @Deprecated
    public c() {
    }

    @b0({b0.a.LIBRARY_GROUP})
    @Deprecated
    public static g a() {
        return f22285b;
    }

    @Deprecated
    public static void b(@NonNull Fragment fragment, @NonNull String[] strArr, int i7) {
        g gVar = f22285b;
        if (gVar == null || !gVar.a(fragment, strArr, i7)) {
            f22284a.a(fragment, strArr, i7);
        }
    }

    @Deprecated
    public static void c(Fragment fragment, boolean z7) {
        fragment.setMenuVisibility(z7);
    }

    @Deprecated
    public static void d(g gVar) {
        f22285b = gVar;
    }

    @Deprecated
    public static void e(Fragment fragment, boolean z7) {
        f22284a.c(fragment, z7);
    }

    @Deprecated
    public static boolean f(@NonNull Fragment fragment, @NonNull String str) {
        return f22284a.b(fragment, str);
    }
}
