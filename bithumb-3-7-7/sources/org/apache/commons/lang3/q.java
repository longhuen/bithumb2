package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final class q<T> implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f151084f = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator<T> f151085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f151086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f151087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f151088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient String f151089e;

    private enum a implements Comparator {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    private q(T t7, T t8, Comparator<T> comparator) {
        if (t7 == null || t8 == null) {
            throw new IllegalArgumentException("Elements in a range must not be null: element1=" + t7 + ", element2=" + t8);
        }
        comparator = comparator == null ? a.INSTANCE : comparator;
        if (comparator.compare(t7, t8) < 1) {
            this.f151086b = t7;
            this.f151087c = t8;
        } else {
            this.f151086b = t8;
            this.f151087c = t7;
        }
        this.f151085a = comparator;
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<TT;>;>(TT;TT;)Lorg/apache/commons/lang3/q<TT;>; */
    public static q a(Comparable comparable, Comparable comparable2) {
        return b(comparable, comparable2, null);
    }

    public static <T> q<T> b(T t7, T t8, Comparator<T> comparator) {
        return new q<>(t7, t8, comparator);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<TT;>;>(TT;)Lorg/apache/commons/lang3/q<TT;>; */
    public static q i(Comparable comparable) {
        return b(comparable, comparable, null);
    }

    public static <T> q<T> j(T t7, Comparator<T> comparator) {
        return b(t7, t7, comparator);
    }

    public boolean c(T t7) {
        return t7 != null && this.f151085a.compare(t7, this.f151086b) > -1 && this.f151085a.compare(t7, this.f151087c) < 1;
    }

    public boolean d(q<T> qVar) {
        return qVar != null && c(qVar.f151086b) && c(qVar.f151087c);
    }

    public int e(T t7) {
        if (t7 == null) {
            throw new NullPointerException("Element is null");
        }
        if (k(t7)) {
            return -1;
        }
        return m(t7) ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != q.class) {
            return false;
        }
        q qVar = (q) obj;
        return this.f151086b.equals(qVar.f151086b) && this.f151087c.equals(qVar.f151087c);
    }

    public Comparator<T> f() {
        return this.f151085a;
    }

    public T g() {
        return this.f151087c;
    }

    public T h() {
        return this.f151086b;
    }

    public int hashCode() {
        int i7 = this.f151088d;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = this.f151087c.hashCode() + ((((629 + q.class.hashCode()) * 37) + this.f151086b.hashCode()) * 37);
        this.f151088d = iHashCode;
        return iHashCode;
    }

    public boolean k(T t7) {
        return t7 != null && this.f151085a.compare(t7, this.f151086b) < 0;
    }

    public boolean l(q<T> qVar) {
        if (qVar == null) {
            return false;
        }
        return k(qVar.f151087c);
    }

    public boolean m(T t7) {
        return t7 != null && this.f151085a.compare(t7, this.f151087c) > 0;
    }

    public boolean n(q<T> qVar) {
        if (qVar == null) {
            return false;
        }
        return m(qVar.f151086b);
    }

    public boolean o(T t7) {
        return t7 != null && this.f151085a.compare(t7, this.f151087c) == 0;
    }

    public boolean p() {
        return this.f151085a == a.INSTANCE;
    }

    public boolean q(q<T> qVar) {
        if (qVar == null) {
            return false;
        }
        return qVar.c(this.f151086b) || qVar.c(this.f151087c) || c(qVar.f151086b);
    }

    public boolean r(T t7) {
        return t7 != null && this.f151085a.compare(t7, this.f151086b) == 0;
    }

    public String s(String str) {
        return String.format(str, this.f151086b, this.f151087c, this.f151085a);
    }

    public String toString() {
        String str = this.f151089e;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(this.f151086b);
        sb.append("..");
        sb.append(this.f151087c);
        sb.append(']');
        String string = sb.toString();
        this.f151089e = string;
        return string;
    }
}
