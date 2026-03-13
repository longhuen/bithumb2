package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface n {

    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f141885a = new a();

        private a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.n
        public void a(@NotNull kotlin.reflect.jvm.internal.impl.load.java.descriptors.d classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        }
    }

    void a(@NotNull kotlin.reflect.jvm.internal.impl.load.java.descriptors.d dVar);
}
