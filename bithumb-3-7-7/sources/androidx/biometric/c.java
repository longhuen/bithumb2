package androidx.biometric;

import androidx.annotation.P;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    private final CharSequence f10068b;

    c(int i7, @P CharSequence charSequence) {
        this.f10067a = i7;
        this.f10068b = charSequence;
    }

    @P
    private static String a(@P CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(@P CharSequence charSequence) {
        String strA = a(this.f10068b);
        String strA2 = a(charSequence);
        return (strA == null && strA2 == null) || (strA != null && strA.equals(strA2));
    }

    int b() {
        return this.f10067a;
    }

    @P
    CharSequence c() {
        return this.f10068b;
    }

    public boolean equals(@P Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f10067a == cVar.f10067a && d(cVar.f10068b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10067a), a(this.f10068b)});
    }
}
