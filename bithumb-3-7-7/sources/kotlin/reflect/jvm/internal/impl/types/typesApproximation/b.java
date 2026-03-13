package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.reflect.jvm.internal.impl.types.m0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f144118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f144119b;

    static {
        int[] iArr = new int[m0.values().length];
        f144118a = iArr;
        iArr[m0.INVARIANT.ordinal()] = 1;
        m0 m0Var = m0.IN_VARIANCE;
        iArr[m0Var.ordinal()] = 2;
        m0 m0Var2 = m0.OUT_VARIANCE;
        iArr[m0Var2.ordinal()] = 3;
        int[] iArr2 = new int[m0.values().length];
        f144119b = iArr2;
        iArr2[m0Var.ordinal()] = 1;
        iArr2[m0Var2.ordinal()] = 2;
    }
}
