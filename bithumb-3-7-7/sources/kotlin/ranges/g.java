package kotlin.ranges;

import java.lang.Comparable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface g<T extends Comparable<? super T>> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean a(@NotNull g<T> gVar, @NotNull T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value.compareTo(gVar.getStart()) >= 0 && value.compareTo(gVar.j()) <= 0;
        }

        public static <T extends Comparable<? super T>> boolean b(@NotNull g<T> gVar) {
            return gVar.getStart().compareTo(gVar.j()) > 0;
        }
    }

    boolean b(@NotNull T t7);

    @NotNull
    T getStart();

    boolean isEmpty();

    @NotNull
    T j();
}
