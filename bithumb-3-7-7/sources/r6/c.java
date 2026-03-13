package r6;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends b {
    @Override // r6.b
    public final int b(CharSequence charSequence, int i7, Writer writer) throws IOException {
        return f(Character.codePointAt(charSequence, i7), writer) ? 1 : 0;
    }

    public abstract boolean f(int i7, Writer writer) throws IOException;
}
