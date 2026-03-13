package org.apache.commons.lang3.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static void A(Field field, Object obj) throws IllegalAccessException {
        B(field, obj, false);
    }

    public static void B(Field field, Object obj, boolean z7) throws IllegalAccessException {
        if (field == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (Modifier.isStatic(field.getModifiers())) {
            x(field, null, obj, z7);
            return;
        }
        throw new IllegalArgumentException("The field '" + field.getName() + "' is not static");
    }

    public static Field a(Class<?> cls, String str) {
        return b(cls, str, false);
    }

    public static Field b(Class<?> cls, String str, boolean z7) {
        if (cls == null) {
            throw new IllegalArgumentException("The class must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("The field name must not be null");
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (!c.e(declaredField)) {
                if (!z7) {
                    return null;
                }
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    public static Field c(Class<?> cls, String str) {
        Field fieldD = d(cls, str, false);
        c.g(fieldD);
        return fieldD;
    }

    public static Field d(Class<?> cls, String str, boolean z7) {
        Field declaredField;
        if (cls == null) {
            throw new IllegalArgumentException("The class must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("The field name must not be null");
        }
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(str);
            } catch (NoSuchFieldException unused) {
            }
            if (!Modifier.isPublic(declaredField.getModifiers())) {
                if (z7) {
                    declaredField.setAccessible(true);
                } else {
                    continue;
                }
            }
            return declaredField;
        }
        Iterator<Class<?>> it = k.d(cls).iterator();
        Field field = null;
        while (it.hasNext()) {
            try {
                Field field2 = it.next().getField(str);
                if (field != null) {
                    throw new IllegalArgumentException("Reference to field " + str + " is ambiguous relative to " + cls + "; a matching field exists on two or more implemented interfaces.");
                }
                field = field2;
            } catch (NoSuchFieldException unused2) {
            }
        }
        return field;
    }

    public static Object e(Object obj, String str) throws IllegalAccessException {
        return f(obj, str, false);
    }

    public static Object f(Object obj, String str, boolean z7) throws IllegalAccessException {
        if (obj == null) {
            throw new IllegalArgumentException("target object must not be null");
        }
        Class<?> cls = obj.getClass();
        Field fieldB = b(cls, str, z7);
        if (fieldB != null) {
            return k(fieldB, obj);
        }
        throw new IllegalArgumentException("Cannot locate declared field " + cls.getName() + "." + str);
    }

    public static Object g(Class<?> cls, String str) throws IllegalAccessException {
        return h(cls, str, false);
    }

    public static Object h(Class<?> cls, String str, boolean z7) throws IllegalAccessException {
        Field fieldB = b(cls, str, z7);
        if (fieldB != null) {
            return p(fieldB, false);
        }
        throw new IllegalArgumentException("Cannot locate declared field " + cls.getName() + "." + str);
    }

    public static Object i(Object obj, String str) throws IllegalAccessException {
        return j(obj, str, false);
    }

    public static Object j(Object obj, String str, boolean z7) throws IllegalAccessException {
        if (obj == null) {
            throw new IllegalArgumentException("target object must not be null");
        }
        Class<?> cls = obj.getClass();
        Field fieldD = d(cls, str, z7);
        if (fieldD != null) {
            return k(fieldD, obj);
        }
        throw new IllegalArgumentException("Cannot locate field " + str + " on " + cls);
    }

    public static Object k(Field field, Object obj) throws IllegalAccessException {
        return l(field, obj, false);
    }

    public static Object l(Field field, Object obj, boolean z7) throws IllegalAccessException {
        if (field == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!z7 || field.isAccessible()) {
            c.g(field);
        } else {
            field.setAccessible(true);
        }
        return field.get(obj);
    }

    public static Object m(Class<?> cls, String str) throws IllegalAccessException {
        return n(cls, str, false);
    }

    public static Object n(Class<?> cls, String str, boolean z7) throws IllegalAccessException {
        Field fieldD = d(cls, str, z7);
        if (fieldD != null) {
            return p(fieldD, false);
        }
        throw new IllegalArgumentException("Cannot locate field " + str + " on " + cls);
    }

    public static Object o(Field field) throws IllegalAccessException {
        return p(field, false);
    }

    public static Object p(Field field, boolean z7) throws IllegalAccessException {
        if (field == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (Modifier.isStatic(field.getModifiers())) {
            return l(field, null, z7);
        }
        throw new IllegalArgumentException("The field '" + field.getName() + "' is not static");
    }

    public static void q(Object obj, String str, Object obj2) throws IllegalAccessException {
        r(obj, str, obj2, false);
    }

    public static void r(Object obj, String str, Object obj2, boolean z7) throws IllegalAccessException {
        if (obj == null) {
            throw new IllegalArgumentException("target object must not be null");
        }
        Class<?> cls = obj.getClass();
        Field fieldB = b(cls, str, z7);
        if (fieldB != null) {
            w(fieldB, obj, obj2);
            return;
        }
        throw new IllegalArgumentException("Cannot locate declared field " + cls.getName() + "." + str);
    }

    public static void s(Class<?> cls, String str, Object obj) throws IllegalAccessException {
        t(cls, str, obj, false);
    }

    public static void t(Class<?> cls, String str, Object obj, boolean z7) throws IllegalAccessException {
        Field fieldB = b(cls, str, z7);
        if (fieldB != null) {
            w(fieldB, null, obj);
            return;
        }
        throw new IllegalArgumentException("Cannot locate declared field " + cls.getName() + "." + str);
    }

    public static void u(Object obj, String str, Object obj2) throws IllegalAccessException {
        v(obj, str, obj2, false);
    }

    public static void v(Object obj, String str, Object obj2, boolean z7) throws IllegalAccessException {
        if (obj == null) {
            throw new IllegalArgumentException("target object must not be null");
        }
        Class<?> cls = obj.getClass();
        Field fieldD = d(cls, str, z7);
        if (fieldD != null) {
            w(fieldD, obj, obj2);
            return;
        }
        throw new IllegalArgumentException("Cannot locate declared field " + cls.getName() + "." + str);
    }

    public static void w(Field field, Object obj, Object obj2) throws IllegalAccessException {
        x(field, obj, obj2, false);
    }

    public static void x(Field field, Object obj, Object obj2, boolean z7) throws IllegalAccessException {
        if (field == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        if (!z7 || field.isAccessible()) {
            c.g(field);
        } else {
            field.setAccessible(true);
        }
        field.set(obj, obj2);
    }

    public static void y(Class<?> cls, String str, Object obj) throws IllegalAccessException {
        z(cls, str, obj, false);
    }

    public static void z(Class<?> cls, String str, Object obj, boolean z7) throws IllegalAccessException {
        Field fieldD = d(cls, str, z7);
        if (fieldD != null) {
            A(fieldD, obj);
            return;
        }
        throw new IllegalArgumentException("Cannot locate field " + str + " on " + cls);
    }
}
