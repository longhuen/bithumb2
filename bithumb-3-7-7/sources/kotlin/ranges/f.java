package kotlin.ranges;

import java.lang.Comparable;
import kotlin.InterfaceC7318e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.1")
public interface f<T extends Comparable<? super T>> extends g<T> {

    public static final class a {
        public static <T extends Comparable<? super T>> boolean a(@NotNull f<T> fVar, @NotNull T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return fVar.i(fVar.getStart(), value) && fVar.i(value, fVar.j());
        }

        public static <T extends Comparable<? super T>> boolean b(@NotNull f<T> fVar) {
            return !fVar.i(fVar.getStart(), fVar.j());
        }
    }

    @Override // kotlin.ranges.g
    boolean b(@NotNull T t7);

    boolean i(@NotNull T t7, @NotNull T t8);

    @Override // kotlin.ranges.g
    boolean isEmpty();
}
