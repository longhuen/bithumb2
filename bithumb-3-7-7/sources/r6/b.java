package r6;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static String a(int i7) {
        return Integer.toHexString(i7).toUpperCase(Locale.ENGLISH);
    }

    public abstract int b(CharSequence charSequence, int i7, Writer writer) throws IOException;

    public final String c(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(charSequence.length() * 2);
            d(charSequence, stringWriter);
            return stringWriter.toString();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public final void d(CharSequence charSequence, Writer writer) throws IOException {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (charSequence == null) {
            return;
        }
        int iCodePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        int iCharCount = 0;
        while (iCharCount < iCodePointCount) {
            int iB = b(charSequence, iCharCount, writer);
            if (iB == 0) {
                writer.write(Character.toChars(Character.codePointAt(charSequence, iCharCount)));
            } else {
                for (int i7 = 0; i7 < iB; i7++) {
                    iCharCount = iCharCount < iCodePointCount + (-2) ? iCharCount + Character.charCount(Character.codePointAt(charSequence, iCharCount)) : iCharCount + 1;
                }
                iCharCount--;
            }
            iCharCount++;
        }
    }

    public final b e(b... bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length + 1];
        bVarArr2[0] = this;
        System.arraycopy(bVarArr, 0, bVarArr2, 1, bVarArr.length);
        return new a(bVarArr2);
    }
}
