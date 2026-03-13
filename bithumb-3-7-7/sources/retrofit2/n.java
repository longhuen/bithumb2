package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f157029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<?> f157030b;

    n(Method method, List<?> list) {
        this.f157029a = method;
        this.f157030b = Collections.unmodifiableList(list);
    }

    public static n c(Method method, List<?> list) {
        Objects.requireNonNull(method, "method == null");
        Objects.requireNonNull(list, "arguments == null");
        return new n(method, new ArrayList(list));
    }

    public List<?> a() {
        return this.f157030b;
    }

    public Method b() {
        return this.f157029a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f157029a.getDeclaringClass().getName(), this.f157029a.getName(), this.f157030b);
    }
}
