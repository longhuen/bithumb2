package androidx.profileinstaller;

/* JADX INFO: loaded from: classes.dex */
enum g {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25937a;

    g(long j7) {
        this.f25937a = j7;
    }

    static g b(long j7) {
        g[] gVarArrValues = values();
        for (int i7 = 0; i7 < gVarArrValues.length; i7++) {
            if (gVarArrValues[i7].c() == j7) {
                return gVarArrValues[i7];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j7);
    }

    public long c() {
        return this.f25937a;
    }
}
