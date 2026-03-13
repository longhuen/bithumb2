package r6;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f156845a;

    public a(b... bVarArr) {
        this.f156845a = (b[]) org.apache.commons.lang3.b.I(bVarArr);
    }

    @Override // r6.b
    public int b(CharSequence charSequence, int i7, Writer writer) throws IOException {
        for (b bVar : this.f156845a) {
            int iB = bVar.b(charSequence, i7, writer);
            if (iB != 0) {
                return iB;
            }
        }
        return 0;
    }
}
