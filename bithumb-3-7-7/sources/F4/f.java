package F4;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f5320a = new HashMap();

    @Override // F4.c
    public <T> void a(Class<T> cls, T t7) {
        this.f5320a.put(cls, t7);
    }

    @Override // F4.c
    public <T> boolean c(Class<T> cls) {
        return this.f5320a.containsKey(cls);
    }

    @Override // F4.c
    public <T> void d(Class<T> cls) {
        this.f5320a.remove(cls);
    }

    @Override // F4.c
    public <T> T e(Class<T> cls) {
        return (T) this.f5320a.get(cls);
    }
}
