package X;

import com.xshield.dc;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<b<?>, Object> f7494a = new LinkedHashMap();

    /* JADX INFO: renamed from: X.a$a, reason: collision with other inner class name */
    public static final class C0050a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0050a f7495b = new C0050a();

        private C0050a() {
        }

        @Override // X.a
        @Nullable
        public <T> T a(@NotNull b<T> bVar) {
            Intrinsics.checkNotNullParameter(bVar, dc.m997(-721035291));
            return null;
        }
    }

    public interface b<T> {
    }

    @Nullable
    public abstract <T> T a(@NotNull b<T> bVar);

    @NotNull
    public final Map<b<?>, Object> b() {
        return this.f7494a;
    }
}
