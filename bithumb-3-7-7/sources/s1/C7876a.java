package s1;

import com.tictactec.ta.lib.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: s1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7876a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final h f157312a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final h f157313b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final h f157314c = new h();

    @NotNull
    public final h a() {
        return this.f157313b;
    }

    @NotNull
    public final h b() {
        return this.f157314c;
    }

    @NotNull
    public final h c() {
        return this.f157312a;
    }

    public final void d() {
        this.f157313b.f127439a++;
        this.f157314c.f127439a++;
    }

    public final void e() {
        this.f157312a.f127439a = 0;
        this.f157313b.f127439a = 0;
        this.f157314c.f127439a = 0;
    }
}
