package com.afollestad.materialdialogs;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import androidx.core.view.C;
import com.xshield.dc;

/* JADX INFO: loaded from: classes.dex */
public enum f {
    START,
    CENTER,
    END;


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f31455d = true;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31457a;

        static {
            int[] iArr = new int[f.values().length];
            f31457a = iArr;
            try {
                iArr[f.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31457a[f.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31457a[f.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @SuppressLint({"RtlHardcoded"})
    public int a() {
        int i7 = a.f31457a[ordinal()];
        if (i7 == 1) {
            if (f31455d) {
                return C.f19020b;
            }
            return 3;
        }
        if (i7 == 2) {
            return 1;
        }
        if (i7 != 3) {
            throw new IllegalStateException(dc.m992(-874548525));
        }
        if (f31455d) {
            return C.f19021c;
        }
        return 5;
    }

    @TargetApi(17)
    public int b() {
        int i7 = a.f31457a[ordinal()];
        if (i7 != 2) {
            return i7 != 3 ? 5 : 6;
        }
        return 4;
    }
}
