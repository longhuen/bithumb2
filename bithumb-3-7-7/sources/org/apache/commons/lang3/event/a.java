package org.apache.commons.lang3.event;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.commons.lang3.v;

/* JADX INFO: loaded from: classes6.dex */
public class a<L> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f151018d = 3593265990380473632L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<L> f151019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient L f151020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient L[] f151021c;

    /* JADX INFO: renamed from: org.apache.commons.lang3.event.a$a, reason: collision with other inner class name */
    protected class C1397a implements InvocationHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f151022b = 1;

        protected C1397a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Iterator it = a.this.f151019a.iterator();
            while (it.hasNext()) {
                method.invoke(it.next(), objArr);
            }
            return null;
        }
    }

    public a(Class<L> cls) {
        this(cls, Thread.currentThread().getContextClassLoader());
    }

    public static <T> a<T> c(Class<T> cls) {
        return new a<>(cls);
    }

    private void e(Class<L> cls, ClassLoader classLoader) {
        this.f151020b = cls.cast(Proxy.newProxyInstance(classLoader, new Class[]{cls}, d()));
    }

    private void i(Class<L> cls, ClassLoader classLoader) {
        this.f151021c = (L[]) ((Object[]) Array.newInstance((Class<?>) cls, 0));
        e(cls, classLoader);
    }

    private void j(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Object[] objArr = (Object[]) objectInputStream.readObject();
        this.f151019a = new CopyOnWriteArrayList(objArr);
        i(objArr.getClass().getComponentType(), Thread.currentThread().getContextClassLoader());
    }

    private void l(ObjectOutputStream objectOutputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new ByteArrayOutputStream());
        for (L l7 : this.f151019a) {
            try {
                objectOutputStream2.writeObject(l7);
                arrayList.add(l7);
            } catch (IOException unused) {
                objectOutputStream2 = new ObjectOutputStream(new ByteArrayOutputStream());
            }
        }
        objectOutputStream.writeObject(arrayList.toArray(this.f151021c));
    }

    public void b(L l7) {
        v.D(l7, "Listener object cannot be null.", new Object[0]);
        this.f151019a.add(l7);
    }

    protected InvocationHandler d() {
        return new C1397a();
    }

    public L f() {
        return this.f151020b;
    }

    int g() {
        return this.f151019a.size();
    }

    public L[] h() {
        return (L[]) this.f151019a.toArray(this.f151021c);
    }

    public void k(L l7) {
        v.D(l7, "Listener object cannot be null.", new Object[0]);
        this.f151019a.remove(l7);
    }

    public a(Class<L> cls, ClassLoader classLoader) {
        this();
        v.D(cls, "Listener interface cannot be null.", new Object[0]);
        v.D(classLoader, "ClassLoader cannot be null.", new Object[0]);
        v.l(cls.isInterface(), "Class {0} is not an interface", cls.getName());
        i(cls, classLoader);
    }

    private a() {
        this.f151019a = new CopyOnWriteArrayList();
    }
}
