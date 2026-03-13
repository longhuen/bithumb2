package J4;

import H4.c;
import com.scichart.core.framework.InterfaceC6830c;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public final class a<T extends InterfaceC6830c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5611a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue f5612b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f5613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5614d;

    public a(c<T> cVar) {
        this.f5613c = cVar;
    }

    public final T a() {
        return (T) b(this.f5613c);
    }

    public final T b(c<T> cVar) {
        synchronized (this.f5611a) {
            try {
                if (this.f5612b.size() > 0) {
                    return (T) this.f5612b.remove();
                }
                this.f5614d++;
                return cVar.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        return this.f5612b.isEmpty();
    }

    public final void d(T t7) {
        t7.clear();
        synchronized (this.f5611a) {
            this.f5612b.add(t7);
        }
    }

    public final int e() {
        return this.f5614d;
    }
}
