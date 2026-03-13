package kotlin.ranges;

import java.lang.Comparable;
import kotlin.InterfaceC7318e0;
import kotlin.InterfaceC7509s;
import kotlin.R0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.9")
@R0(markerClass = {InterfaceC7509s.class})
public interface q<T extends Comparable<? super T>> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean a(@NotNull q<T> qVar, @NotNull T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value.compareTo(qVar.getStart()) >= 0 && value.compareTo(qVar.o()) < 0;
        }

        public static <T extends Comparable<? super T>> boolean b(@NotNull q<T> qVar) {
            return qVar.getStart().compareTo(qVar.o()) >= 0;
        }
    }

    boolean b(@NotNull T t7);

    @NotNull
    T getStart();

    boolean isEmpty();

    @NotNull
    T o();
}
