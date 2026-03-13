package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f141104a = new a();

    static class a implements Q {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
        @Nullable
        public String getName() {
            return null;
        }
    }

    @Nullable
    String getName();
}
