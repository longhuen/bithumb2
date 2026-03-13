package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f142265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f142266b;

    static {
        int[] iArr = new int[e.values().length];
        f142265a = iArr;
        iArr[e.READ_ONLY.ordinal()] = 1;
        iArr[e.MUTABLE.ordinal()] = 2;
        int[] iArr2 = new int[g.values().length];
        f142266b = iArr2;
        iArr2[g.NULLABLE.ordinal()] = 1;
        iArr2[g.NOT_NULL.ordinal()] = 2;
    }
}
