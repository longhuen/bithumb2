package com.scichart.core.observable;

import H4.f;
import com.scichart.core.observable.a;
import com.scichart.core.utility.k;
import com.scichart.core.utility.p;
import com.xshield.dc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c<E> extends ArrayList<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f125538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f125539b;

    public c(int i7) {
        super(i7);
        this.f125538a = new ArrayList();
        this.f125539b = new a();
    }

    private void Q2(Object obj, int i7) {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Add;
            aVar.f125532e = i7;
            aVar.c().add(obj);
            W2(this.f125539b);
        } finally {
            this.f125539b.clear();
        }
    }

    private void S2(Collection collection, int i7) {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Add;
            aVar.f125532e = i7;
            aVar.c().addAll(collection);
            W2(this.f125539b);
        } finally {
            this.f125539b.clear();
        }
    }

    private void W2(a aVar) {
        int size;
        b[] bVarArr;
        synchronized (this) {
            size = this.f125538a.size();
            bVarArr = new b[size];
            this.f125538a.toArray(bVarArr);
        }
        for (int i7 = 0; i7 < size; i7++) {
            try {
                bVarArr[i7].d2(this, aVar);
            } catch (Exception e7) {
                p.b().a(e7);
                return;
            }
        }
    }

    private void d3(Object obj, int i7) {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Remove;
            aVar.f125531d = i7;
            aVar.e().add(obj);
            W2(this.f125539b);
        } finally {
            this.f125539b.clear();
        }
    }

    private Object f3(int i7) {
        Object objRemove = super.remove(i7);
        d3(objRemove, i7);
        return objRemove;
    }

    private boolean g3(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        f3(iIndexOf);
        return true;
    }

    public final void N2(b<E> bVar) {
        if (bVar == null) {
            throw new NullPointerException(dc.m990(1111779073));
        }
        synchronized (this) {
            k.n(this.f125538a, bVar);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        super.add(i7, e7);
        Q2(e7, i7);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i7, Collection<? extends E> collection) {
        boolean zAddAll = super.addAll(i7, collection);
        if (zAddAll) {
            S2(collection, i7);
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Reset;
            aVar.e().addAll(this);
            super.clear();
            W2(this.f125539b);
        } finally {
            this.f125539b.clear();
        }
    }

    public final synchronized void h3(b<E> bVar) {
        this.f125538a.remove(bVar);
    }

    public boolean i3(Collection<? extends E> collection) {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Replace;
            aVar.f125531d = 0;
            aVar.e().addAll(this);
            super.clear();
            boolean zAddAll = super.addAll(collection);
            this.f125539b.c().addAll(this);
            a aVar2 = this.f125539b;
            aVar2.f125532e = 0;
            W2(aVar2);
            return zAddAll;
        } finally {
            this.f125539b.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean k3(List<? extends E> list, f<? super E> fVar) {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Replace;
            aVar.f125531d = 0;
            aVar.e().addAll(this);
            super.clear();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                E e7 = list.get(i7);
                if (fVar.a(e7)) {
                    super.add(e7);
                }
            }
            this.f125539b.c().addAll(this);
            a aVar2 = this.f125539b;
            aVar2.f125532e = 0;
            W2(aVar2);
            this.f125539b.clear();
            return true;
        } catch (Throwable th) {
            this.f125539b.clear();
            throw th;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E remove(int i7) {
        return (E) f3(i7);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        HashSet hashSet = new HashSet(collection);
        for (int size = size() - 1; size >= 0; size--) {
            E e7 = get(size);
            if (hashSet.contains(e7)) {
                g3(e7);
            }
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Remove;
            aVar.f125531d = i7;
            List<E> listE = aVar.e();
            for (int i9 = i7; i9 < i8; i9++) {
                listE.add(get(i9));
            }
            super.removeRange(i7, i8);
            W2(this.f125539b);
            this.f125539b.clear();
        } catch (Throwable th) {
            this.f125539b.clear();
            throw th;
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        HashSet hashSet = new HashSet(collection);
        for (int size = size() - 1; size >= 0; size--) {
            E e7 = get(size);
            if (!hashSet.contains(e7)) {
                g3(e7);
            }
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        E e8 = (E) super.set(i7, e7);
        try {
            a aVar = this.f125539b;
            aVar.f125530c = a.EnumC0995a.Replace;
            aVar.f125531d = i7;
            aVar.e().add(e8);
            this.f125539b.c().add(e7);
            W2(this.f125539b);
            return e8;
        } finally {
            this.f125539b.clear();
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        return g3(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        int size = size();
        super.add(e7);
        Q2(e7, size);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            S2(collection, size);
        }
        return zAddAll;
    }

    public c() {
        this.f125538a = new ArrayList();
        this.f125539b = new a();
    }

    public c(Collection<? extends E> collection) {
        super(collection);
        this.f125538a = new ArrayList();
        this.f125539b = new a();
    }
}
