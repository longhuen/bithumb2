package com.scichart.charting.utility;

import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class j<E> extends com.scichart.core.observable.c<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f124057c;

    public j(int i7) {
        super(i7);
        this.f124057c = new m();
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        this.f124057c.c();
        try {
            super.add(i7, e7);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i7, Collection<? extends E> collection) {
        this.f124057c.c();
        try {
            return super.addAll(i7, collection);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f124057c.c();
        try {
            super.clear();
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList, java.util.List
    public E remove(int i7) {
        this.f124057c.c();
        try {
            return (E) super.remove(i7);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        this.f124057c.c();
        try {
            return super.removeAll(collection);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        this.f124057c.c();
        try {
            super.removeRange(i7, i8);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        this.f124057c.c();
        try {
            return super.retainAll(collection);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        this.f124057c.c();
        try {
            return (E) super.set(i7, e7);
        } finally {
            this.f124057c.b();
        }
    }

    public j() {
        this.f124057c = new m();
    }

    public j(Collection<? extends E> collection) {
        super(collection);
        this.f124057c = new m();
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        this.f124057c.c();
        try {
            return super.add(e7);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        this.f124057c.c();
        try {
            return super.addAll(collection);
        } finally {
            this.f124057c.b();
        }
    }

    @Override // com.scichart.core.observable.c, java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        this.f124057c.c();
        try {
            return super.remove(obj);
        } finally {
            this.f124057c.b();
        }
    }
}
