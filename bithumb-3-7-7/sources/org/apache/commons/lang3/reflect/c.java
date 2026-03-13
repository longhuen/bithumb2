package org.apache.commons.lang3.reflect;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes6.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f151092a = 7;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f151093b = {Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE};

    c() {
    }

    static int a(Class<?>[] clsArr, Class<?>[] clsArr2, Class<?>[] clsArr3) {
        float fD = d(clsArr3, clsArr);
        float fD2 = d(clsArr3, clsArr2);
        if (fD < fD2) {
            return -1;
        }
        return fD2 < fD ? 1 : 0;
    }

    private static float b(Class<?> cls, Class<?> cls2) {
        if (cls2.isPrimitive()) {
            return c(cls, cls2);
        }
        float f7 = 0.0f;
        while (true) {
            if (cls != null && !cls2.equals(cls)) {
                if (cls2.isInterface() && k.A(cls, cls2)) {
                    f7 += 0.25f;
                    break;
                }
                f7 += 1.0f;
                cls = cls.getSuperclass();
            } else {
                break;
            }
        }
        return cls == null ? f7 + 1.5f : f7;
    }

    private static float c(Class<?> cls, Class<?> cls2) {
        float f7;
        if (cls.isPrimitive()) {
            f7 = 0.0f;
        } else {
            cls = k.J(cls);
            f7 = 0.1f;
        }
        int i7 = 0;
        while (cls != cls2) {
            Class<?>[] clsArr = f151093b;
            if (i7 >= clsArr.length) {
                break;
            }
            if (cls == clsArr[i7]) {
                f7 += 0.1f;
                if (i7 < clsArr.length - 1) {
                    cls = clsArr[i7 + 1];
                }
            }
            i7++;
        }
        return f7;
    }

    private static float d(Class<?>[] clsArr, Class<?>[] clsArr2) {
        float fB = 0.0f;
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            fB += b(clsArr[i7], clsArr2[i7]);
        }
        return fB;
    }

    static boolean e(Member member) {
        return (member == null || !Modifier.isPublic(member.getModifiers()) || member.isSynthetic()) ? false : true;
    }

    static boolean f(int i7) {
        return (i7 & 7) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void g(AccessibleObject accessibleObject) {
        if (accessibleObject == 0 || accessibleObject.isAccessible()) {
            return;
        }
        Member member = (Member) accessibleObject;
        if (Modifier.isPublic(member.getModifiers()) && f(member.getDeclaringClass().getModifiers())) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException unused) {
            }
        }
    }
}
