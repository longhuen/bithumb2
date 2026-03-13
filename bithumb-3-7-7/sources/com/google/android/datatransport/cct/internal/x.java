package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes2.dex */
public enum x {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SparseArray<x> f93232h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f93234a;

    static {
        x xVar = DEFAULT;
        x xVar2 = UNMETERED_ONLY;
        x xVar3 = UNMETERED_OR_DAILY;
        x xVar4 = FAST_IF_RADIO_AWAKE;
        x xVar5 = NEVER;
        x xVar6 = UNRECOGNIZED;
        SparseArray<x> sparseArray = new SparseArray<>();
        f93232h = sparseArray;
        sparseArray.put(0, xVar);
        sparseArray.put(1, xVar2);
        sparseArray.put(2, xVar3);
        sparseArray.put(3, xVar4);
        sparseArray.put(4, xVar5);
        sparseArray.put(-1, xVar6);
    }

    x(int i7) {
        this.f93234a = i7;
    }

    @P
    public static x a(int i7) {
        if (i7 == 0) {
            return DEFAULT;
        }
        if (i7 == 1) {
            return UNMETERED_ONLY;
        }
        if (i7 == 2) {
            return UNMETERED_OR_DAILY;
        }
        if (i7 == 3) {
            return FAST_IF_RADIO_AWAKE;
        }
        if (i7 != 4) {
            return null;
        }
        return NEVER;
    }

    public final int getNumber() {
        return this.f93234a;
    }
}
