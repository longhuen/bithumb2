package x0;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: x0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8280a {

    /* JADX INFO: renamed from: x0.a$a, reason: collision with other inner class name */
    public static final class C1483a {
        public static /* synthetic */ void a(InterfaceC8280a interfaceC8280a, Object obj, int i7, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestChartData");
            }
            if ((i7 & 1) != 0) {
                obj = null;
            }
            interfaceC8280a.a(obj);
        }
    }

    void a(@Nullable Object obj);
}
