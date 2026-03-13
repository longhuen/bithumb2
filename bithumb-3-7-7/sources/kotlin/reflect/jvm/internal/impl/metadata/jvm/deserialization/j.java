package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class j {
    @NotNull
    public static final byte[] a(@NotNull String[] strings) {
        int i7;
        Intrinsics.checkNotNullParameter(strings, "strings");
        int length = 0;
        for (String str : strings) {
            length += str.length();
        }
        byte[] bArr = new byte[length];
        int i8 = 0;
        for (String str2 : strings) {
            int length2 = str2.length() - 1;
            if (length2 >= 0) {
                int i9 = 0;
                while (true) {
                    i7 = i8 + 1;
                    bArr[i8] = (byte) str2.charAt(i9);
                    if (i9 == length2) {
                        break;
                    }
                    i9++;
                    i8 = i7;
                }
                i8 = i7;
            }
        }
        return bArr;
    }
}
