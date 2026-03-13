package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m {

    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f102322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f102323b;

        a(Method method, Object obj) {
            this.f102322a = method;
            this.f102323b = obj;
        }

        @Override // com.google.gson.internal.m
        public <T> T c(Class<T> cls) throws Exception {
            m.a(cls);
            return (T) this.f102322a.invoke(this.f102323b, cls);
        }
    }

    class b extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f102324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f102325b;

        b(Method method, int i7) {
            this.f102324a = method;
            this.f102325b = i7;
        }

        @Override // com.google.gson.internal.m
        public <T> T c(Class<T> cls) throws Exception {
            m.a(cls);
            return (T) this.f102324a.invoke(null, cls, Integer.valueOf(this.f102325b));
        }
    }

    class c extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f102326a;

        c(Method method) {
            this.f102326a = method;
        }

        @Override // com.google.gson.internal.m
        public <T> T c(Class<T> cls) throws Exception {
            m.a(cls);
            return (T) this.f102326a.invoke(null, cls, Object.class);
        }
    }

    class d extends m {
        d() {
        }

        @Override // com.google.gson.internal.m
        public <T> T c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    static void a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static m b() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    return new c(declaredMethod);
                }
            } catch (Exception unused2) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new b(declaredMethod3, iIntValue);
            }
        } catch (Exception unused3) {
            return new d();
        }
    }

    public abstract <T> T c(Class<T> cls) throws Exception;
}
