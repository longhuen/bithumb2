package kotlin.reflect.full;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class e implements b.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Function1 f140654a;

    e(Function1 function1) {
        this.f140654a = function1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.utils.b.d
    @NotNull
    public final /* synthetic */ Iterable a(Object obj) {
        return (Iterable) this.f140654a.invoke(obj);
    }
}
