package kotlin.uuid;

import kotlin.jvm.internal.C7394o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q0;
import kotlin.text.C7540h;
import okio.k0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@q0({"SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/UuidKt__UuidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1#2:453\n*E\n"})
class g extends f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(String str, int i7) {
        if (str.charAt(i7) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index " + i7 + ", but was '" + str.charAt(i7) + '\'').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(long j7, byte[] bArr, int i7, int i8) {
        int i9 = i7 + (i8 * 2);
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = C7540h.m()[(int) (255 & j7)];
            bArr[i9 - 1] = (byte) i11;
            i9 -= 2;
            bArr[i9] = (byte) (i11 >> 8);
            j7 >>= 8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(long j7, byte[] bArr, int i7) {
        for (int i8 = 0; i8 < 8; i8++) {
            bArr[i7 + i8] = (byte) (j7 >>> ((7 - i8) * 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long q(byte[] bArr, int i7) {
        return (((long) bArr[i7 + 7]) & 255) | ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
    }

    @a
    @NotNull
    public static final d r(@NotNull byte[] randomBytes) {
        Intrinsics.checkNotNullParameter(randomBytes, "randomBytes");
        byte b7 = (byte) (randomBytes[6] & 15);
        randomBytes[6] = b7;
        randomBytes[6] = (byte) (b7 | 64);
        byte b8 = (byte) (randomBytes[8] & k0.f150821a);
        randomBytes[8] = b8;
        randomBytes[8] = (byte) (b8 | C7394o.f140444b);
        return d.f144897c.a(randomBytes);
    }
}
