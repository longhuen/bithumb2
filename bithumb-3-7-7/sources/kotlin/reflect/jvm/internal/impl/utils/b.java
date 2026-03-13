package kotlin.reflect.jvm.internal.impl.utils;

import com.raon.fido.auth.sw.sdk.PatternDlgHelper;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: Add missing generic type declarations: [N] */
    static class a<N> extends AbstractC1294b<N, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f144233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean[] f144234b;

        a(Function1 function1, boolean[] zArr) {
            this.f144233a = function1;
            this.f144234b = zArr;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.AbstractC1294b, kotlin.reflect.jvm.internal.impl.utils.b.e
        public boolean c(N n7) {
            if (((Boolean) this.f144233a.invoke(n7)).booleanValue()) {
                this.f144234b[0] = true;
            }
            return !this.f144234b[0];
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean a() {
            return Boolean.valueOf(this.f144234b[0]);
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.utils.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC1294b<N, R> implements e<N, R> {
        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        public void b(N n7) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        public boolean c(N n7) {
            return true;
        }
    }

    public static abstract class c<N, R, C extends Iterable<R>> extends AbstractC1294b<N, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        protected final C f144235a;

        protected c(@NotNull C c7) {
            if (c7 == null) {
                d(0);
            }
            this.f144235a = c7;
        }

        private static /* synthetic */ void d(int i7) {
            String str = i7 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i7 != 1 ? 3 : 2];
            if (i7 != 1) {
                objArr[0] = PatternDlgHelper.PATTERNHELPER_RES;
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            }
            if (i7 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            } else {
                objArr[1] = PatternDlgHelper.PATTERNHELPER_RES;
            }
            if (i7 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i7 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.e
        @NotNull
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C a() {
            C c7 = this.f144235a;
            if (c7 == null) {
                d(1);
            }
            return c7;
        }
    }

    public interface d<N> {
        @NotNull
        Iterable<? extends N> a(N n7);
    }

    public interface e<N, R> {
        R a();

        void b(N n7);

        boolean c(N n7);
    }

    public static abstract class f<N, R> extends c<N, R, LinkedList<R>> {
        protected f() {
            super(new LinkedList());
        }
    }

    public interface g<N> {
        boolean a(N n7);
    }

    public static class h<N> implements g<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<N> f144236a;

        public h() {
            this(new HashSet());
        }

        private static /* synthetic */ void b(int i7) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.b.g
        public boolean a(N n7) {
            return this.f144236a.add(n7);
        }

        public h(@NotNull Set<N> set) {
            if (set == null) {
                b(0);
            }
            this.f144236a = set;
        }
    }

    private static /* synthetic */ void a(int i7) {
        Object[] objArr = new Object[3];
        switch (i7) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i7) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static <N, R> R b(@NotNull Collection<N> collection, @NotNull d<N> dVar, @NotNull e<N, R> eVar) {
        if (collection == null) {
            a(4);
        }
        if (dVar == null) {
            a(5);
        }
        if (eVar == null) {
            a(6);
        }
        return (R) c(collection, dVar, new h(), eVar);
    }

    public static <N, R> R c(@NotNull Collection<N> collection, @NotNull d<N> dVar, @NotNull g<N> gVar, @NotNull e<N, R> eVar) {
        if (collection == null) {
            a(0);
        }
        if (dVar == null) {
            a(1);
        }
        if (gVar == null) {
            a(2);
        }
        if (eVar == null) {
            a(3);
        }
        Iterator<N> it = collection.iterator();
        while (it.hasNext()) {
            d(it.next(), dVar, gVar, eVar);
        }
        return eVar.a();
    }

    public static <N> void d(@NotNull N n7, @NotNull d<N> dVar, @NotNull g<N> gVar, @NotNull e<N, ?> eVar) {
        if (n7 == null) {
            a(22);
        }
        if (dVar == null) {
            a(23);
        }
        if (gVar == null) {
            a(24);
        }
        if (eVar == null) {
            a(25);
        }
        if (gVar.a(n7) && eVar.c(n7)) {
            Iterator<? extends N> it = dVar.a(n7).iterator();
            while (it.hasNext()) {
                d(it.next(), dVar, gVar, eVar);
            }
            eVar.b(n7);
        }
    }

    public static <N> Boolean e(@NotNull Collection<N> collection, @NotNull d<N> dVar, @NotNull Function1<N, Boolean> function1) {
        if (collection == null) {
            a(7);
        }
        if (dVar == null) {
            a(8);
        }
        if (function1 == null) {
            a(9);
        }
        return (Boolean) b(collection, dVar, new a(function1, new boolean[1]));
    }
}
