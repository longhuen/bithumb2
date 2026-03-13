package V5;

import com.xshield.dc;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final d f7436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f7437b;

    @NotNull
    public String a() {
        return b().getDescription();
    }

    @NotNull
    public d b() {
        return this.f7436a;
    }

    @NotNull
    public String toString() {
        String strA = a();
        if (strA.length() <= 0) {
            return this.f7437b;
        }
        return this.f7437b + dc.m990(1113180777) + strA + ')';
    }
}
