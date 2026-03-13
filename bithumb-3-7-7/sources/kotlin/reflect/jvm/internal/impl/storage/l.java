package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: loaded from: classes5.dex */
class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f143923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f143924b = Thread.currentThread();

    l(T t7) {
        this.f143923a = t7;
    }

    public T a() {
        if (b()) {
            return this.f143923a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f143924b == Thread.currentThread();
    }
}
