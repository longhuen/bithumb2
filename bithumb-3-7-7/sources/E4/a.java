package E4;

import com.google.android.gms.common.internal.C5856y;
import com.scichart.core.utility.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f5259a = new ArrayList();

    @Override // E4.b
    public synchronized void C2(int i7) {
        for (int i8 = 0; i8 < this.f5259a.size(); i8++) {
            ((b) this.f5259a.get(i8)).C2(i7);
        }
    }

    @Override // E4.c
    public synchronized void a2(b bVar) {
        g.h(bVar, C5856y.a.f95082a);
        if (!this.f5259a.contains(bVar)) {
            this.f5259a.add(bVar);
        }
    }

    @Override // E4.b
    public synchronized void h(int i7, com.scichart.core.observable.a aVar) {
        for (int i8 = 0; i8 < this.f5259a.size(); i8++) {
            ((b) this.f5259a.get(i8)).h(i7, aVar);
        }
    }

    @Override // E4.c
    public synchronized void r0(b bVar) {
        this.f5259a.remove(bVar);
    }
}
