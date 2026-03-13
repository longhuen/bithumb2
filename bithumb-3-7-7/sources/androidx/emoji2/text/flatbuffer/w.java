package androidx.emoji2.text.flatbuffer;

import com.raonsecure.oms.asm.api.dialog.samsungpass.SPassError;
import java.nio.ByteBuffer;
import okio.k0;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static w f21554a;

    static class a {
        a() {
        }

        static void a(byte b7, byte b8, byte b9, byte b10, char[] cArr, int i7) throws IllegalArgumentException {
            if (f(b8) || (((b7 << 28) + (b8 + 112)) >> 30) != 0 || f(b9) || f(b10)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int iK = ((b7 & 7) << 18) | (k(b8) << 12) | (k(b9) << 6) | k(b10);
            cArr[i7] = e(iK);
            cArr[i7 + 1] = j(iK);
        }

        static void b(byte b7, char[] cArr, int i7) {
            cArr[i7] = (char) b7;
        }

        static void c(byte b7, byte b8, byte b9, char[] cArr, int i7) throws IllegalArgumentException {
            if (f(b8) || ((b7 == -32 && b8 < -96) || ((b7 == -19 && b8 >= -96) || f(b9)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i7] = (char) (((b7 & 15) << 12) | (k(b8) << 6) | k(b9));
        }

        static void d(byte b7, byte b8, char[] cArr, int i7) throws IllegalArgumentException {
            if (b7 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (f(b8)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i7] = (char) (((b7 & 31) << 6) | k(b8));
        }

        private static char e(int i7) {
            return (char) ((i7 >>> 10) + k0.f150824d);
        }

        private static boolean f(byte b7) {
            return b7 > -65;
        }

        static boolean g(byte b7) {
            return b7 >= 0;
        }

        static boolean h(byte b7) {
            return b7 < -16;
        }

        static boolean i(byte b7) {
            return b7 < -32;
        }

        private static char j(int i7) {
            return (char) ((i7 & SPassError.SAMSUNGACCOUNT_FAIL) + k0.f150825e);
        }

        private static int k(byte b7) {
            return b7 & k0.f150821a;
        }
    }

    static class b extends IllegalArgumentException {
        b(int i7, int i8) {
            super("Unpaired surrogate at index " + i7 + " of " + i8);
        }
    }

    public static w d() {
        if (f21554a == null) {
            f21554a = new A();
        }
        return f21554a;
    }

    public static void e(w wVar) {
        f21554a = wVar;
    }

    public abstract String a(ByteBuffer byteBuffer, int i7, int i8);

    public abstract void b(CharSequence charSequence, ByteBuffer byteBuffer);

    public abstract int c(CharSequence charSequence);
}
