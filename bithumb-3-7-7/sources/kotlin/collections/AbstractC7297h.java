package kotlin.collections;

import java.util.AbstractList;
import java.util.List;
import kotlin.InterfaceC7318e0;

/* JADX INFO: renamed from: kotlin.collections.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.1")
public abstract class AbstractC7297h<E> extends AbstractList<E> implements List<E>, K5.e {
    protected AbstractC7297h() {
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract void add(int i7, E e7);

    public abstract int b();

    public abstract E i(int i7);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i7) {
        return i(i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public abstract E set(int i7, E e7);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return b();
    }
}
