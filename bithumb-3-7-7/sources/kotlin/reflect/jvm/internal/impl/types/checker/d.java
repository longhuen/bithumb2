package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.m0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f143990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f143991b;

    static {
        int[] iArr = new int[Z5.t.values().length];
        f143990a = iArr;
        iArr[Z5.t.INV.ordinal()] = 1;
        iArr[Z5.t.IN.ordinal()] = 2;
        iArr[Z5.t.OUT.ordinal()] = 3;
        int[] iArr2 = new int[m0.values().length];
        f143991b = iArr2;
        iArr2[m0.INVARIANT.ordinal()] = 1;
        iArr2[m0.IN_VARIANCE.ordinal()] = 2;
        iArr2[m0.OUT_VARIANCE.ordinal()] = 3;
    }
}
