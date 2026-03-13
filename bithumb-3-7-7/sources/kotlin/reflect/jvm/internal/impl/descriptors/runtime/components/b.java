package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Annotation f141470b;

    public b(@NotNull Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f141470b = annotation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.P
    @NotNull
    public Q b() {
        Q q7 = Q.f141104a;
        Intrinsics.checkNotNullExpressionValue(q7, "SourceFile.NO_SOURCE_FILE");
        return q7;
    }

    @NotNull
    public final Annotation d() {
        return this.f141470b;
    }
}
