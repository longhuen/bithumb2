package kotlin.reflect;

import kotlin.InterfaceC7318e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface o<V> extends kotlin.reflect.c<V> {

    public interface a<V> {
        @NotNull
        o<V> h();
    }

    public static final class b {
        @InterfaceC7318e0(version = "1.1")
        public static /* synthetic */ void a() {
        }

        @InterfaceC7318e0(version = "1.1")
        public static /* synthetic */ void b() {
        }
    }

    public interface c<V> extends a<V>, i<V> {
    }

    @NotNull
    c<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
