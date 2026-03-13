package kotlin.reflect.jvm.internal.impl.utils;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class i<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f144267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f144268b;

    private static class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f144269a = new b();

        private b() {
        }

        public static <T> b<T> a() {
            return f144269a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    private class c extends d<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f144270b;

        public c() {
            super();
            this.f144270b = ((AbstractList) i.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.i.d
        protected void a() {
            if (((AbstractList) i.this).modCount == this.f144270b) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) i.this).modCount + "; expected: " + this.f144270b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.i.d
        protected E b() {
            return (E) i.this.f144268b;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            i.this.clear();
        }
    }

    private static abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f144272a;

        private d() {
        }

        protected abstract void a();

        protected abstract T b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f144272a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f144272a) {
                throw new NoSuchElementException();
            }
            this.f144272a = true;
            a();
            return b();
        }
    }

    private static /* synthetic */ void b(int i7) {
        String str = (i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : 3];
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i7 == 2 || i7 == 3) {
            objArr[1] = "iterator";
        } else if (i7 == 5 || i7 == 6 || i7 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i7) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3 && i7 != 5 && i7 != 6 && i7 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        int i7 = this.f144267a;
        if (i7 == 0) {
            this.f144268b = e7;
        } else if (i7 == 1) {
            this.f144268b = new Object[]{this.f144268b, e7};
        } else {
            Object[] objArr = (Object[]) this.f144268b;
            int length = objArr.length;
            if (i7 >= length) {
                int i8 = ((length * 3) / 2) + 1;
                int i9 = i7 + 1;
                if (i8 < i9) {
                    i8 = i9;
                }
                Object[] objArr2 = new Object[i8];
                this.f144268b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f144267a] = e7;
        }
        this.f144267a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f144268b = null;
        this.f144267a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i7) {
        int i8;
        if (i7 >= 0 && i7 < (i8 = this.f144267a)) {
            return i8 == 1 ? (E) this.f144268b : (E) ((Object[]) this.f144268b)[i7];
        }
        throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f144267a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        int i7 = this.f144267a;
        if (i7 == 0) {
            b bVarA = b.a();
            if (bVarA == null) {
                b(2);
            }
            return bVarA;
        }
        if (i7 == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            b(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i7) {
        int i8;
        E e7;
        if (i7 < 0 || i7 >= (i8 = this.f144267a)) {
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f144267a);
        }
        if (i8 == 1) {
            e7 = (E) this.f144268b;
            this.f144268b = null;
        } else {
            Object[] objArr = (Object[]) this.f144268b;
            Object obj = objArr[i7];
            if (i8 == 2) {
                this.f144268b = objArr[1 - i7];
            } else {
                int i9 = (i8 - i7) - 1;
                if (i9 > 0) {
                    System.arraycopy(objArr, i7 + 1, objArr, i7, i9);
                }
                objArr[this.f144267a - 1] = null;
            }
            e7 = (E) obj;
        }
        this.f144267a--;
        ((AbstractList) this).modCount++;
        return e7;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        int i8;
        if (i7 < 0 || i7 >= (i8 = this.f144267a)) {
            throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f144267a);
        }
        if (i8 == 1) {
            E e8 = (E) this.f144268b;
            this.f144268b = e7;
            return e8;
        }
        Object[] objArr = (Object[]) this.f144268b;
        E e9 = (E) objArr[i7];
        objArr[i7] = e7;
        return e9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f144267a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == 0) {
            b(4);
        }
        int length = tArr.length;
        int i7 = this.f144267a;
        if (i7 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f144268b;
                return tArr2;
            }
            tArr[0] = this.f144268b;
        } else {
            if (length < i7) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f144268b, i7, tArr.getClass());
                if (tArr3 == null) {
                    b(6);
                }
                return tArr3;
            }
            if (i7 != 0) {
                System.arraycopy(this.f144268b, 0, tArr, 0, i7);
            }
        }
        int i8 = this.f144267a;
        if (length > i8) {
            tArr[i8] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        int i8;
        if (i7 >= 0 && i7 <= (i8 = this.f144267a)) {
            if (i8 == 0) {
                this.f144268b = e7;
            } else if (i8 == 1 && i7 == 0) {
                this.f144268b = new Object[]{e7, this.f144268b};
            } else {
                Object[] objArr = new Object[i8 + 1];
                if (i8 == 1) {
                    objArr[0] = this.f144268b;
                } else {
                    Object[] objArr2 = (Object[]) this.f144268b;
                    System.arraycopy(objArr2, 0, objArr, 0, i7);
                    System.arraycopy(objArr2, i7, objArr, i7 + 1, this.f144267a - i7);
                }
                objArr[i7] = e7;
                this.f144268b = objArr;
            }
            this.f144267a++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i7 + ", Size: " + this.f144267a);
    }
}
