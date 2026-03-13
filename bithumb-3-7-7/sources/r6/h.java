package r6;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public class h extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f156867a = 377;

    @Override // r6.b
    public int b(CharSequence charSequence, int i7, Writer writer) throws IOException {
        if (charSequence.charAt(i7) != '\\' || i7 >= charSequence.length() - 1) {
            return 0;
        }
        int i8 = i7 + 1;
        if (!Character.isDigit(charSequence.charAt(i8))) {
            return 0;
        }
        int i9 = i7 + 2;
        while (i9 < charSequence.length() && Character.isDigit(charSequence.charAt(i9))) {
            int i10 = i9 + 1;
            if (Integer.parseInt(charSequence.subSequence(i8, i10).toString(), 10) > f156867a) {
                break;
            }
            i9 = i10;
        }
        writer.write(Integer.parseInt(charSequence.subSequence(i8, i9).toString(), 8));
        return (i9 + 1) - i8;
    }
}
