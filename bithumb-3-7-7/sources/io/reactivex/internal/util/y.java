package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class y<T> extends AtomicInteger implements List<T>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f137662b = 3972397474470203923L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<T> f137663a;

    public y() {
        this.f137663a = new ArrayList<>();
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T t7) {
        boolean zAdd = this.f137663a.add(t7);
        lazySet(this.f137663a.size());
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        boolean zAddAll = this.f137663a.addAll(collection);
        lazySet(this.f137663a.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f137663a.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f137663a.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f137663a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return obj instanceof y ? this.f137663a.equals(((y) obj).f137663a) : this.f137663a.equals(obj);
    }

    @Override // java.util.List
    public T get(int i7) {
        return this.f137663a.get(i7);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f137663a.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f137663a.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return this.f137663a.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f137663a.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return this.f137663a.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = this.f137663a.remove(obj);
        lazySet(this.f137663a.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll = this.f137663a.removeAll(collection);
        lazySet(this.f137663a.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll = this.f137663a.retainAll(collection);
        lazySet(this.f137663a.size());
        return zRetainAll;
    }

    @Override // java.util.List
    public T set(int i7, T t7) {
        return this.f137663a.set(i7, t7);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return get();
    }

    @Override // java.util.List
    public List<T> subList(int i7, int i8) {
        return this.f137663a.subList(i7, i8);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f137663a.toArray();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.f137663a.toString();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int i7) {
        return this.f137663a.listIterator(i7);
    }

    @Override // java.util.List, java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        return (E[]) this.f137663a.toArray(eArr);
    }

    public y(int i7) {
        this.f137663a = new ArrayList<>(i7);
    }

    @Override // java.util.List
    public void add(int i7, T t7) {
        this.f137663a.add(i7, t7);
        lazySet(this.f137663a.size());
    }

    @Override // java.util.List
    public boolean addAll(int i7, Collection<? extends T> collection) {
        boolean zAddAll = this.f137663a.addAll(i7, collection);
        lazySet(this.f137663a.size());
        return zAddAll;
    }

    @Override // java.util.List
    public T remove(int i7) {
        T tRemove = this.f137663a.remove(i7);
        lazySet(this.f137663a.size());
        return tRemove;
    }
}
