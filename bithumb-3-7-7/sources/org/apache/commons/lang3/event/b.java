package org.apache.commons.lang3.event;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.lang3.reflect.d;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f151024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f151025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<String> f151026c;

        a(Object obj, String str, String[] strArr) {
            this.f151024a = obj;
            this.f151025b = str;
            this.f151026c = new HashSet(Arrays.asList(strArr));
        }

        private boolean a(Method method) {
            return d.a(this.f151024a.getClass(), this.f151025b, method.getParameterTypes()) != null;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (this.f151026c.isEmpty() || this.f151026c.contains(method.getName())) {
                return a(method) ? d.j(this.f151024a, this.f151025b, objArr) : d.j(this.f151024a, this.f151025b, new Object[0]);
            }
            return null;
        }
    }

    public static <L> void a(Object obj, Class<L> cls, L l7) {
        try {
            d.j(obj, "add" + cls.getSimpleName(), l7);
        } catch (IllegalAccessException unused) {
            throw new IllegalArgumentException("Class " + obj.getClass().getName() + " does not have an accessible add" + cls.getSimpleName() + " method which takes a parameter of type " + cls.getName() + ".");
        } catch (NoSuchMethodException unused2) {
            throw new IllegalArgumentException("Class " + obj.getClass().getName() + " does not have a public add" + cls.getSimpleName() + " method which takes a parameter of type " + cls.getName() + ".");
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("Unable to add listener.", e7.getCause());
        }
    }

    public static <L> void b(Object obj, String str, Object obj2, Class<L> cls, String... strArr) {
        a(obj2, cls, cls.cast(Proxy.newProxyInstance(obj.getClass().getClassLoader(), new Class[]{cls}, new a(obj, str, strArr))));
    }
}
