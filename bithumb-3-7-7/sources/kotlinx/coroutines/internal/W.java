package kotlinx.coroutines.internal;

import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class W {
    public static final int a(@NotNull String str, int i7, int i8, int i9) {
        return (int) U.c(str, i7, i8, i9);
    }

    public static final long b(@NotNull String str, long j7, long j8, long j9) {
        String strD = U.d(str);
        if (strD == null) {
            return j7;
        }
        Long lI1 = StringsKt__StringNumberConversionsKt.i1(strD);
        if (lI1 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strD + '\'').toString());
        }
        long jLongValue = lI1.longValue();
        if (j8 <= jLongValue && jLongValue <= j9) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j8 + ".." + j9 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final boolean c(@NotNull String str, boolean z7) {
        String strD = U.d(str);
        return strD != null ? Boolean.parseBoolean(strD) : z7;
    }

    public static /* synthetic */ int d(String str, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i8 = 1;
        }
        if ((i10 & 8) != 0) {
            i9 = Integer.MAX_VALUE;
        }
        return U.b(str, i7, i8, i9);
    }

    public static /* synthetic */ long e(String str, long j7, long j8, long j9, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            j8 = 1;
        }
        long j10 = j8;
        if ((i7 & 8) != 0) {
            j9 = Long.MAX_VALUE;
        }
        return U.c(str, j7, j10, j9);
    }
}
