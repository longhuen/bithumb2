package r6;

import com.xshield.dc;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f156859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f156860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f156861c;

    private f(int i7, int i8, boolean z7) {
        this.f156859a = i7;
        this.f156860b = i8;
        this.f156861c = z7;
    }

    public static f g(int i7) {
        return j(0, i7);
    }

    public static f h(int i7) {
        return j(i7, Integer.MAX_VALUE);
    }

    public static f i(int i7, int i8) {
        return new f(i7, i8, true);
    }

    public static f j(int i7, int i8) {
        return new f(i7, i8, false);
    }

    @Override // r6.c
    public boolean f(int i7, Writer writer) throws IOException {
        if (this.f156861c) {
            if (i7 < this.f156859a || i7 > this.f156860b) {
                return false;
            }
        } else if (i7 >= this.f156859a && i7 <= this.f156860b) {
            return false;
        }
        writer.write(dc.m998(2054339935));
        writer.write(Integer.toString(i7, 10));
        writer.write(59);
        return true;
    }

    public f() {
        this(0, Integer.MAX_VALUE, true);
    }
}
