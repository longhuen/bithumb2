package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public enum a0 {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35576a;

        static {
            int[] iArr = new int[a0.values().length];
            f35576a = iArr;
            try {
                iArr[a0.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35576a[a0.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35576a[a0.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public boolean a(int i7, boolean z7, int i8) {
        int i9 = a.f35576a[ordinal()];
        if (i9 == 1) {
            return false;
        }
        if (i9 != 2) {
            return (z7 && i7 < 28) || i8 > 4 || i7 <= 25;
        }
        return true;
    }
}
