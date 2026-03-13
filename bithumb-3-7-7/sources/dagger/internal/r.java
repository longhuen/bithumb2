package dagger.internal;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    private enum a implements dagger.g<Object> {
        INSTANCE;

        @Override // dagger.g
        public void a(Object instance) {
            s.c(instance, dc.m998(2054261271));
        }
    }

    private r() {
    }

    public static <T> dagger.g<T> a() {
        return a.INSTANCE;
    }
}
