package androidx.collection;

import androidx.annotation.NonNull;
import androidx.annotation.P;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f11829e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f11830f = "ArraySet";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f11831g = new int[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object[] f11832h = new Object[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f11833i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f11834j = 10;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @P
    private static Object[] f11835k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f11836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @P
    private static Object[] f11837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f11838n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f11839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object[] f11840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f11841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l<E, E> f11842d;

    class a extends l<E, E> {
        a() {
        }

        @Override // androidx.collection.l
        protected void a() {
            c.this.clear();
        }

        @Override // androidx.collection.l
        protected Object b(int i7, int i8) {
            return c.this.f11840b[i7];
        }

        @Override // androidx.collection.l
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // androidx.collection.l
        protected int d() {
            return c.this.f11841c;
        }

        @Override // androidx.collection.l
        protected int e(Object obj) {
            return c.this.indexOf(obj);
        }

        @Override // androidx.collection.l
        protected int f(Object obj) {
            return c.this.indexOf(obj);
        }

        @Override // androidx.collection.l
        protected void g(E e7, E e8) {
            c.this.add(e7);
        }

        @Override // androidx.collection.l
        protected void h(int i7) {
            c.this.r(i7);
        }

        @Override // androidx.collection.l
        protected E i(int i7, E e7) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public c() {
        this(0);
    }

    private void h(int i7) {
        if (i7 == 8) {
            synchronized (c.class) {
                try {
                    Object[] objArr = f11837m;
                    if (objArr != null) {
                        this.f11840b = objArr;
                        f11837m = (Object[]) objArr[0];
                        this.f11839a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f11838n--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i7 == 4) {
            synchronized (c.class) {
                try {
                    Object[] objArr2 = f11835k;
                    if (objArr2 != null) {
                        this.f11840b = objArr2;
                        f11835k = (Object[]) objArr2[0];
                        this.f11839a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f11836l--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f11839a = new int[i7];
        this.f11840b = new Object[i7];
    }

    private static void j(int[] iArr, Object[] objArr, int i7) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                try {
                    if (f11838n < 10) {
                        objArr[0] = f11837m;
                        objArr[1] = iArr;
                        for (int i8 = i7 - 1; i8 >= 2; i8--) {
                            objArr[i8] = null;
                        }
                        f11837m = objArr;
                        f11838n++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                try {
                    if (f11836l < 10) {
                        objArr[0] = f11835k;
                        objArr[1] = iArr;
                        for (int i9 = i7 - 1; i9 >= 2; i9--) {
                            objArr[i9] = null;
                        }
                        f11835k = objArr;
                        f11836l++;
                    }
                } finally {
                }
            }
        }
    }

    private l<E, E> l() {
        if (this.f11842d == null) {
            this.f11842d = new a();
        }
        return this.f11842d;
    }

    private int o(Object obj, int i7) {
        int i8 = this.f11841c;
        if (i8 == 0) {
            return -1;
        }
        int iA = g.a(this.f11839a, i8, i7);
        if (iA < 0 || obj.equals(this.f11840b[iA])) {
            return iA;
        }
        int i9 = iA + 1;
        while (i9 < i8 && this.f11839a[i9] == i7) {
            if (obj.equals(this.f11840b[i9])) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iA - 1; i10 >= 0 && this.f11839a[i10] == i7; i10--) {
            if (obj.equals(this.f11840b[i10])) {
                return i10;
            }
        }
        return ~i9;
    }

    private int p() {
        int i7 = this.f11841c;
        if (i7 == 0) {
            return -1;
        }
        int iA = g.a(this.f11839a, i7, 0);
        if (iA < 0 || this.f11840b[iA] == null) {
            return iA;
        }
        int i8 = iA + 1;
        while (i8 < i7 && this.f11839a[i8] == 0) {
            if (this.f11840b[i8] == null) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iA - 1; i9 >= 0 && this.f11839a[i9] == 0; i9--) {
            if (this.f11840b[i9] == null) {
                return i9;
            }
        }
        return ~i8;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(@P E e7) {
        int i7;
        int iO;
        if (e7 == null) {
            iO = p();
            i7 = 0;
        } else {
            int iHashCode = e7.hashCode();
            i7 = iHashCode;
            iO = o(e7, iHashCode);
        }
        if (iO >= 0) {
            return false;
        }
        int i8 = ~iO;
        int i9 = this.f11841c;
        int[] iArr = this.f11839a;
        if (i9 >= iArr.length) {
            int i10 = 8;
            if (i9 >= 8) {
                i10 = (i9 >> 1) + i9;
            } else if (i9 < 4) {
                i10 = 4;
            }
            Object[] objArr = this.f11840b;
            h(i10);
            int[] iArr2 = this.f11839a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f11840b, 0, objArr.length);
            }
            j(iArr, objArr, this.f11841c);
        }
        int i11 = this.f11841c;
        if (i8 < i11) {
            int[] iArr3 = this.f11839a;
            int i12 = i8 + 1;
            System.arraycopy(iArr3, i8, iArr3, i12, i11 - i8);
            Object[] objArr2 = this.f11840b;
            System.arraycopy(objArr2, i8, objArr2, i12, this.f11841c - i8);
        }
        this.f11839a[i8] = i7;
        this.f11840b[i8] = e7;
        this.f11841c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NonNull Collection<? extends E> collection) {
        i(this.f11841c + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public void b(@NonNull c<? extends E> cVar) {
        int i7 = cVar.f11841c;
        i(this.f11841c + i7);
        if (this.f11841c != 0) {
            for (int i8 = 0; i8 < i7; i8++) {
                add(cVar.t(i8));
            }
        } else if (i7 > 0) {
            System.arraycopy(cVar.f11839a, 0, this.f11839a, 0, i7);
            System.arraycopy(cVar.f11840b, 0, this.f11840b, 0, i7);
            this.f11841c = i7;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i7 = this.f11841c;
        if (i7 != 0) {
            j(this.f11839a, this.f11840b, i7);
            this.f11839a = f11831g;
            this.f11840b = f11832h;
            this.f11841c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(@P Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i7 = 0; i7 < this.f11841c; i7++) {
                try {
                    if (!set.contains(t(i7))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f11839a;
        int i7 = this.f11841c;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            i8 += iArr[i9];
        }
        return i8;
    }

    public void i(int i7) {
        int[] iArr = this.f11839a;
        if (iArr.length < i7) {
            Object[] objArr = this.f11840b;
            h(i7);
            int i8 = this.f11841c;
            if (i8 > 0) {
                System.arraycopy(iArr, 0, this.f11839a, 0, i8);
                System.arraycopy(objArr, 0, this.f11840b, 0, this.f11841c);
            }
            j(iArr, objArr, this.f11841c);
        }
    }

    public int indexOf(@P Object obj) {
        return obj == null ? p() : o(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f11841c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return l().m().iterator();
    }

    public boolean q(@NonNull c<? extends E> cVar) {
        int i7 = cVar.f11841c;
        int i8 = this.f11841c;
        for (int i9 = 0; i9 < i7; i9++) {
            remove(cVar.t(i9));
        }
        return i8 != this.f11841c;
    }

    public E r(int i7) {
        Object[] objArr = this.f11840b;
        E e7 = (E) objArr[i7];
        int i8 = this.f11841c;
        if (i8 <= 1) {
            j(this.f11839a, objArr, i8);
            this.f11839a = f11831g;
            this.f11840b = f11832h;
            this.f11841c = 0;
        } else {
            int[] iArr = this.f11839a;
            if (iArr.length <= 8 || i8 >= iArr.length / 3) {
                int i9 = i8 - 1;
                this.f11841c = i9;
                if (i7 < i9) {
                    int i10 = i7 + 1;
                    System.arraycopy(iArr, i10, iArr, i7, i9 - i7);
                    Object[] objArr2 = this.f11840b;
                    System.arraycopy(objArr2, i10, objArr2, i7, this.f11841c - i7);
                }
                this.f11840b[this.f11841c] = null;
            } else {
                h(i8 > 8 ? i8 + (i8 >> 1) : 8);
                this.f11841c--;
                if (i7 > 0) {
                    System.arraycopy(iArr, 0, this.f11839a, 0, i7);
                    System.arraycopy(objArr, 0, this.f11840b, 0, i7);
                }
                int i11 = this.f11841c;
                if (i7 < i11) {
                    int i12 = i7 + 1;
                    System.arraycopy(iArr, i12, this.f11839a, i7, i11 - i7);
                    System.arraycopy(objArr, i12, this.f11840b, i7, this.f11841c - i7);
                }
            }
        }
        return e7;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(@P Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        r(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NonNull Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NonNull Collection<?> collection) {
        boolean z7 = false;
        for (int i7 = this.f11841c - 1; i7 >= 0; i7--) {
            if (!collection.contains(this.f11840b[i7])) {
                r(i7);
                z7 = true;
            }
        }
        return z7;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f11841c;
    }

    @P
    public E t(int i7) {
        return (E) this.f11840b[i7];
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public Object[] toArray() {
        int i7 = this.f11841c;
        Object[] objArr = new Object[i7];
        System.arraycopy(this.f11840b, 0, objArr, 0, i7);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11841c * 14);
        sb.append('{');
        for (int i7 = 0; i7 < this.f11841c; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            E eT = t(i7);
            if (eT != this) {
                sb.append(eT);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public c(int i7) {
        if (i7 == 0) {
            this.f11839a = f11831g;
            this.f11840b = f11832h;
        } else {
            h(i7);
        }
        this.f11841c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    @NonNull
    public <T> T[] toArray(@NonNull T[] tArr) {
        if (tArr.length < this.f11841c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f11841c));
        }
        System.arraycopy(this.f11840b, 0, tArr, 0, this.f11841c);
        int length = tArr.length;
        int i7 = this.f11841c;
        if (length > i7) {
            tArr[i7] = null;
        }
        return tArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@P c<E> cVar) {
        this();
        if (cVar != 0) {
            b(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@P Collection<E> collection) {
        this();
        if (collection != 0) {
            addAll(collection);
        }
    }
}
