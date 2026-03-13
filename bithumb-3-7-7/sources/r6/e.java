package r6;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<CharSequence, CharSequence> f156856a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f156857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f156858c;

    public e(CharSequence[]... charSequenceArr) {
        int i7 = Integer.MAX_VALUE;
        int i8 = 0;
        if (charSequenceArr != null) {
            int i9 = 0;
            for (CharSequence[] charSequenceArr2 : charSequenceArr) {
                this.f156856a.put(charSequenceArr2[0], charSequenceArr2[1]);
                int length = charSequenceArr2[0].length();
                i7 = length < i7 ? length : i7;
                if (length > i9) {
                    i9 = length;
                }
            }
            i8 = i9;
        }
        this.f156857b = i7;
        this.f156858c = i8;
    }

    @Override // r6.b
    public int b(CharSequence charSequence, int i7, Writer writer) throws IOException {
        int length = this.f156858c;
        if (i7 + length > charSequence.length()) {
            length = charSequence.length() - i7;
        }
        while (length >= this.f156857b) {
            CharSequence charSequence2 = this.f156856a.get(charSequence.subSequence(i7, i7 + length));
            if (charSequence2 != null) {
                writer.write(charSequence2.toString());
                return length;
            }
            length--;
        }
        return 0;
    }
}
