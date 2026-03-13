package kotlin.collections;

import java.util.AbstractCollection;
import java.util.Collection;
import kotlin.InterfaceC7318e0;

/* JADX INFO: renamed from: kotlin.collections.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.1")
public abstract class AbstractC7296g<E> extends AbstractCollection<E> implements Collection<E>, K5.b {
    protected AbstractC7296g() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean add(E e7);

    public abstract int b();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }
}
