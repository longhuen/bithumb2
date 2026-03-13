package androidx.databinding;

import androidx.databinding.y;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class v<T> extends ArrayList<T> implements y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient s f20234a = new s();

    private void b(int i7, int i8) {
        s sVar = this.f20234a;
        if (sVar != null) {
            sVar.t(this, i7, i8);
        }
    }

    private void h(int i7, int i8) {
        s sVar = this.f20234a;
        if (sVar != null) {
            sVar.v(this, i7, i8);
        }
    }

    @Override // androidx.databinding.y
    public void I1(y.a aVar) {
        s sVar = this.f20234a;
        if (sVar != null) {
            sVar.m(aVar);
        }
    }

    @Override // androidx.databinding.y
    public void Yb(y.a aVar) {
        if (this.f20234a == null) {
            this.f20234a = new s();
        }
        this.f20234a.a(aVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t7) {
        super.add(t7);
        b(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            b(size, size() - size);
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            h(0, size);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int i7) {
        T t7 = (T) super.remove(i7);
        h(i7, 1);
        return t7;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        super.removeRange(i7, i8);
        h(i7, i8 - i7);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i7, T t7) {
        T t8 = (T) super.set(i7, t7);
        s sVar = this.f20234a;
        if (sVar != null) {
            sVar.s(this, i7, 1);
        }
        return t8;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i7, T t7) {
        super.add(i7, t7);
        b(i7, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i7, Collection<? extends T> collection) {
        boolean zAddAll = super.addAll(i7, collection);
        if (zAddAll) {
            b(i7, collection.size());
        }
        return zAddAll;
    }
}
