package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.xshield.dc;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import kotlin.w0;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f92792a = 31;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f92793b = 17;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f92794c = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f92795d = new char[64];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92796a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f92796a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92796a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92796a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92796a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92796a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private m() {
    }

    public static void a() {
        if (!s()) {
            throw new IllegalArgumentException(dc.m985(-83914124));
        }
    }

    public static void b() {
        if (!t()) {
            throw new IllegalArgumentException(dc.m997(-720924627));
        }
    }

    public static boolean c(@P Object obj, @P Object obj2) {
        return obj == null ? obj2 == null : obj instanceof com.bumptech.glide.load.model.l ? ((com.bumptech.glide.load.model.l) obj).a(obj2) : obj.equals(obj2);
    }

    public static boolean d(@P Object obj, @P Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @NonNull
    private static String e(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b7 = bArr[i7];
            int i8 = b7 & w0.f144910d;
            int i9 = i7 * 2;
            char[] cArr2 = f92794c;
            cArr[i9] = cArr2[i8 >>> 4];
            cArr[i9 + 1] = cArr2[b7 & 15];
        }
        return new String(cArr);
    }

    @NonNull
    public static <T> Queue<T> f(int i7) {
        return new ArrayDeque(i7);
    }

    public static int g(int i7, int i8, @P Bitmap.Config config) {
        return i7 * i8 * i(config);
    }

    @TargetApi(19)
    public static int h(@NonNull Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException(dc.m990(1113081697) + bitmap + dc.m990(1113150625) + bitmap.getWidth() + dc.m997(-720991755) + bitmap.getHeight() + dc.m996(-61874182) + bitmap.getConfig());
    }

    private static int i(@P Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i7 = a.f92796a[config.ordinal()];
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2 || i7 == 3) {
            return 2;
        }
        return i7 != 4 ? 4 : 8;
    }

    @Deprecated
    public static int j(@NonNull Bitmap bitmap) {
        return h(bitmap);
    }

    @NonNull
    public static <T> List<T> k(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t7 : collection) {
            if (t7 != null) {
                arrayList.add(t7);
            }
        }
        return arrayList;
    }

    public static int l(float f7) {
        return m(f7, 17);
    }

    public static int m(float f7, int i7) {
        return o(Float.floatToIntBits(f7), i7);
    }

    public static int n(int i7) {
        return o(i7, 17);
    }

    public static int o(int i7, int i8) {
        return (i8 * 31) + i7;
    }

    public static int p(@P Object obj, int i7) {
        return o(obj == null ? 0 : obj.hashCode(), i7);
    }

    public static int q(boolean z7) {
        return r(z7, 17);
    }

    public static int r(boolean z7, int i7) {
        return o(z7 ? 1 : 0, i7);
    }

    public static boolean s() {
        return !t();
    }

    public static boolean t() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    private static boolean u(int i7) {
        return i7 > 0 || i7 == Integer.MIN_VALUE;
    }

    public static boolean v(int i7, int i8) {
        return u(i7) && u(i8);
    }

    @NonNull
    public static String w(@NonNull byte[] bArr) {
        String strE;
        char[] cArr = f92795d;
        synchronized (cArr) {
            strE = e(bArr, cArr);
        }
        return strE;
    }
}
