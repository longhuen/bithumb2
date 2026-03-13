package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Range;
import androidx.annotation.W;
import kotlin.ranges.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class G {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements kotlin.ranges.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Range<T> f18891a;

        a(Range<T> range) {
            this.f18891a = range;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Z */
        @Override // kotlin.ranges.g
        public boolean b(@NotNull Comparable comparable) {
            return g.a.a(this, comparable);
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // kotlin.ranges.g
        public Comparable getStart() {
            return this.f18891a.getLower();
        }

        @Override // kotlin.ranges.g
        public boolean isEmpty() {
            return g.a.b(this);
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // kotlin.ranges.g
        public Comparable j() {
            return this.f18891a.getUpper();
        }
    }

    @W(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> a(@NotNull Range<T> range, @NotNull Range<T> range2) {
        return range.intersect(range2);
    }

    @W(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> b(@NotNull Range<T> range, @NotNull Range<T> range2) {
        return range.extend(range2);
    }

    @W(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> c(@NotNull Range<T> range, @NotNull T t7) {
        return range.extend(t7);
    }

    @W(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> d(@NotNull T t7, @NotNull T t8) {
        return new Range<>(t7, t8);
    }

    @W(21)
    @NotNull
    public static final <T extends Comparable<? super T>> kotlin.ranges.g<T> e(@NotNull Range<T> range) {
        return new a(range);
    }

    @W(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> f(@NotNull kotlin.ranges.g<T> gVar) {
        return new Range<>(gVar.getStart(), gVar.j());
    }
}
