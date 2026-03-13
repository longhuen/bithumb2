package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlinx.coroutines.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7685w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f146783b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f146784c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f146785d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f146786e = 1000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f146787f = 9223372036854L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f146788g = 4611686018427387903L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final kotlinx.coroutines.internal.S f146782a = new kotlinx.coroutines.internal.S("REMOVED_TASK");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final kotlinx.coroutines.internal.S f146789h = new kotlinx.coroutines.internal.S("CLOSED_EMPTY");

    public static final long c(long j7) {
        return j7 / f146786e;
    }

    public static final long d(long j7) {
        if (j7 <= 0) {
            return 0L;
        }
        if (j7 >= f146787f) {
            return Long.MAX_VALUE;
        }
        return f146786e * j7;
    }

    private static /* synthetic */ void e() {
    }

    private static /* synthetic */ void f() {
    }
}
