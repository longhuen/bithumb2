package kotlin.collections;

import java.util.AbstractSet;
import java.util.Set;
import kotlin.InterfaceC7318e0;

/* JADX INFO: renamed from: kotlin.collections.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.1")
public abstract class AbstractC7299j<E> extends AbstractSet<E> implements Set<E>, K5.h {
    protected AbstractC7299j() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean add(E e7);

    public abstract int b();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return b();
    }
}
