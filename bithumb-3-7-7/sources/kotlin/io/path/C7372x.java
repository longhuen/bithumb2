package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.io.path.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7372x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C7372x f140361a = new C7372x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final LinkOption[] f140362b = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final LinkOption[] f140363c = new LinkOption[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Set<FileVisitOption> f140364d = kotlin.collections.w0.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final Set<FileVisitOption> f140365e = kotlin.collections.v0.f(FileVisitOption.FOLLOW_LINKS);

    private C7372x() {
    }

    @NotNull
    public final LinkOption[] a(boolean z7) {
        return z7 ? f140363c : f140362b;
    }

    @NotNull
    public final Set<FileVisitOption> b(boolean z7) {
        return z7 ? f140365e : f140364d;
    }
}
