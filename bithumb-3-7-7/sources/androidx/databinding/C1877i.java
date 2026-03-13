package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.databinding.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1877i<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20045f = "CallbackRegistry";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<C> f20046a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20047b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f20048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<C, T, A> f20050e;

    /* JADX INFO: renamed from: androidx.databinding.i$a */
    public static abstract class a<C, T, A> {
        public abstract void a(C callback, T sender, int arg, A arg2);
    }

    public C1877i(a<C, T, A> notifier) {
        this.f20050e = notifier;
    }

    private boolean g(int index) {
        int i7;
        if (index < 64) {
            return ((1 << index) & this.f20047b) != 0;
        }
        long[] jArr = this.f20048c;
        if (jArr != null && (i7 = (index / 64) - 1) < jArr.length) {
            return ((1 << (index % 64)) & jArr[i7]) != 0;
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void i(T t7, int i7, A a7, int i8, int i9, long j7) {
        long j8 = 1;
        while (i8 < i9) {
            if ((j7 & j8) == 0) {
                this.f20050e.a(this.f20046a.get(i8), t7, i7, a7);
            }
            j8 <<= 1;
            i8++;
        }
    }

    private void j(T sender, int arg, A arg2) {
        i(sender, arg, arg2, 0, Math.min(64, this.f20046a.size()), this.f20047b);
    }

    private void k(T sender, int arg, A arg2) {
        int size = this.f20046a.size();
        int length = this.f20048c == null ? -1 : r0.length - 1;
        l(sender, arg, arg2, length);
        i(sender, arg, arg2, (length + 2) * 64, size, 0L);
    }

    private void l(T sender, int arg, A arg2, int remainderIndex) {
        if (remainderIndex < 0) {
            j(sender, arg, arg2);
            return;
        }
        long j7 = this.f20048c[remainderIndex];
        int i7 = (remainderIndex + 1) * 64;
        int iMin = Math.min(this.f20046a.size(), i7 + 64);
        l(sender, arg, arg2, remainderIndex - 1);
        i(sender, arg, arg2, i7, iMin, j7);
    }

    private void n(int startIndex, long removed) {
        long j7 = Long.MIN_VALUE;
        for (int i7 = startIndex + 63; i7 >= startIndex; i7--) {
            if ((removed & j7) != 0) {
                this.f20046a.remove(i7);
            }
            j7 >>>= 1;
        }
    }

    private void o(int index) {
        if (index < 64) {
            this.f20047b = (1 << index) | this.f20047b;
            return;
        }
        int i7 = (index / 64) - 1;
        long[] jArr = this.f20048c;
        if (jArr == null) {
            this.f20048c = new long[this.f20046a.size() / 64];
        } else if (jArr.length <= i7) {
            long[] jArr2 = new long[this.f20046a.size() / 64];
            long[] jArr3 = this.f20048c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f20048c = jArr2;
        }
        long j7 = 1 << (index % 64);
        long[] jArr4 = this.f20048c;
        jArr4[i7] = j7 | jArr4[i7];
    }

    public synchronized void a(C callback) {
        try {
            if (callback == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f20046a.lastIndexOf(callback);
            if (iLastIndexOf < 0 || g(iLastIndexOf)) {
                this.f20046a.add(callback);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        try {
            if (this.f20049d == 0) {
                this.f20046a.clear();
            } else if (!this.f20046a.isEmpty()) {
                for (int size = this.f20046a.size() - 1; size >= 0; size--) {
                    o(size);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public synchronized C1877i<C, T, A> clone() {
        C1877i<C, T, A> c1877i;
        CloneNotSupportedException e7;
        try {
            c1877i = (C1877i) super.clone();
        } catch (CloneNotSupportedException e8) {
            c1877i = null;
            e7 = e8;
        }
        try {
            c1877i.f20047b = 0L;
            c1877i.f20048c = null;
            c1877i.f20049d = 0;
            c1877i.f20046a = new ArrayList();
            int size = this.f20046a.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (!g(i7)) {
                    c1877i.f20046a.add(this.f20046a.get(i7));
                }
            }
        } catch (CloneNotSupportedException e9) {
            e7 = e9;
            e7.printStackTrace();
        }
        return c1877i;
    }

    public synchronized ArrayList<C> d() {
        ArrayList<C> arrayList;
        arrayList = new ArrayList<>(this.f20046a.size());
        int size = this.f20046a.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!g(i7)) {
                arrayList.add(this.f20046a.get(i7));
            }
        }
        return arrayList;
    }

    public synchronized void e(List<C> callbacks) {
        callbacks.clear();
        int size = this.f20046a.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!g(i7)) {
                callbacks.add(this.f20046a.get(i7));
            }
        }
    }

    public synchronized boolean f() {
        if (this.f20046a.isEmpty()) {
            return true;
        }
        if (this.f20049d == 0) {
            return false;
        }
        int size = this.f20046a.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!g(i7)) {
                return false;
            }
        }
        return true;
    }

    public synchronized void h(T sender, int arg, A arg2) {
        try {
            this.f20049d++;
            k(sender, arg, arg2);
            int i7 = this.f20049d - 1;
            this.f20049d = i7;
            if (i7 == 0) {
                long[] jArr = this.f20048c;
                if (jArr != null) {
                    for (int length = jArr.length - 1; length >= 0; length--) {
                        long j7 = this.f20048c[length];
                        if (j7 != 0) {
                            n((length + 1) * 64, j7);
                            this.f20048c[length] = 0;
                        }
                    }
                }
                long j8 = this.f20047b;
                if (j8 != 0) {
                    n(0, j8);
                    this.f20047b = 0L;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void m(C callback) {
        try {
            if (this.f20049d == 0) {
                this.f20046a.remove(callback);
            } else {
                int iLastIndexOf = this.f20046a.lastIndexOf(callback);
                if (iLastIndexOf >= 0) {
                    o(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
