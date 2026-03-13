package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f140467a;

    public r0(int i7) {
        this.f140467a = new ArrayList<>(i7);
    }

    public void a(Object obj) {
        this.f140467a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f140467a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f140467a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f140467a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f140467a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f140467a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f140467a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f140467a.toArray(objArr);
    }
}
