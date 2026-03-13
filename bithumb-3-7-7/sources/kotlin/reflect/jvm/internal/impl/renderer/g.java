package kotlin.reflect.jvm.internal.impl.renderer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f143357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f143358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f143359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int[] f143360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int[] f143361e;

    static {
        int[] iArr = new int[p.values().length];
        f143357a = iArr;
        p pVar = p.PLAIN;
        iArr[pVar.ordinal()] = 1;
        p pVar2 = p.HTML;
        iArr[pVar2.ordinal()] = 2;
        int[] iArr2 = new int[p.values().length];
        f143358b = iArr2;
        iArr2[pVar.ordinal()] = 1;
        iArr2[pVar2.ordinal()] = 2;
        int[] iArr3 = new int[p.values().length];
        f143359c = iArr3;
        iArr3[pVar.ordinal()] = 1;
        iArr3[pVar2.ordinal()] = 2;
        int[] iArr4 = new int[p.values().length];
        f143360d = iArr4;
        iArr4[pVar.ordinal()] = 1;
        iArr4[pVar2.ordinal()] = 2;
        int[] iArr5 = new int[n.values().length];
        f143361e = iArr5;
        iArr5[n.ALL.ordinal()] = 1;
        iArr5[n.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
        iArr5[n.NONE.ordinal()] = 3;
    }
}
