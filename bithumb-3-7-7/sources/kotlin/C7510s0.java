package kotlin;

/* JADX INFO: renamed from: kotlin.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C7510s0 {
    public static /* synthetic */ long a(long j7, long j8) {
        if (j8 < 0) {
            return (j7 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j8) ? j7 : j7 - j8;
        }
        if (j7 >= 0) {
            return j7 % j8;
        }
        long j9 = j7 - ((((j7 >>> 1) / j8) << 1) * j8);
        if ((j9 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j8)) {
            j8 = 0;
        }
        return j9 - j8;
    }
}
