package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 extends N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f29465a = "android:visibilityPropagation:visibility";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f29466b = "android:visibilityPropagation:center";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f29467c = {f29465a, f29466b};

    private static int d(S s7, int i7) {
        int[] iArr;
        if (s7 == null || (iArr = (int[]) s7.f29237a.get(f29466b)) == null) {
            return -1;
        }
        return iArr[i7];
    }

    @Override // androidx.transition.N
    public void a(S s7) {
        View view = s7.f29238b;
        Integer numValueOf = (Integer) s7.f29237a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        s7.f29237a.put(f29465a, numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        s7.f29237a.put(f29466b, iArr);
    }

    @Override // androidx.transition.N
    public String[] b() {
        return f29467c;
    }

    public int e(S s7) {
        Integer num;
        if (s7 == null || (num = (Integer) s7.f29237a.get(f29465a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(S s7) {
        return d(s7, 0);
    }

    public int g(S s7) {
        return d(s7, 1);
    }
}
