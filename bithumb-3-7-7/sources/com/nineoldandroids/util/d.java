package com.nineoldandroids.util;

import com.xshield.dc;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
class d<T, V> extends c<T, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f118217f = "get";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f118218g = "is";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f118219h = "set";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Method f118220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f118221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Field f118222e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Class<T> cls, Class<V> cls2, String str) {
        super(cls2, str);
        String strM990 = dc.m990(1113310649);
        String strM997 = dc.m997(-719835619);
        String strM992 = dc.m992(-876120965);
        String strM986 = dc.m986(1246837136);
        String str2 = Character.toUpperCase(str.charAt(0)) + str.substring(1);
        String str3 = dc.m986(1246823256) + str2;
        try {
            try {
                this.f118221d = cls.getMethod(str3, null);
            } catch (NoSuchMethodException unused) {
                Method declaredMethod = cls.getDeclaredMethod(str3, null);
                this.f118221d = declaredMethod;
                declaredMethod.setAccessible(true);
            }
        } catch (NoSuchMethodException unused2) {
            String str4 = dc.m986(1246836744) + str2;
            try {
                try {
                    try {
                        this.f118221d = cls.getMethod(str4, null);
                    } catch (NoSuchMethodException unused3) {
                        Field field = cls.getField(str);
                        this.f118222e = field;
                        Class<?> type = field.getType();
                        if (g(cls2, type)) {
                            return;
                        }
                        throw new NoSuchPropertyException(strM986 + type + strM992 + strM997 + cls2 + strM990);
                    }
                } catch (NoSuchFieldException unused4) {
                    throw new NoSuchPropertyException(dc.m991(-621519754) + str);
                }
            } catch (NoSuchMethodException unused5) {
                Method declaredMethod2 = cls.getDeclaredMethod(str4, null);
                this.f118221d = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
        }
        Class<?> returnType = this.f118221d.getReturnType();
        if (g(cls2, returnType)) {
            try {
                Method declaredMethod3 = cls.getDeclaredMethod(dc.m992(-876362405) + str2, returnType);
                this.f118220c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                return;
            } catch (NoSuchMethodException unused6) {
                return;
            }
        }
        throw new NoSuchPropertyException(strM986 + returnType + strM992 + strM997 + cls2 + strM990);
    }

    private boolean g(Class<V> cls, Class cls2) {
        if (cls2 == cls) {
            return true;
        }
        if (!cls2.isPrimitive()) {
            return false;
        }
        if (cls2 == Float.TYPE && cls == Float.class) {
            return true;
        }
        if (cls2 == Integer.TYPE && cls == Integer.class) {
            return true;
        }
        if (cls2 == Boolean.TYPE && cls == Boolean.class) {
            return true;
        }
        if (cls2 == Long.TYPE && cls == Long.class) {
            return true;
        }
        if (cls2 == Double.TYPE && cls == Double.class) {
            return true;
        }
        if (cls2 == Short.TYPE && cls == Short.class) {
            return true;
        }
        if (cls2 == Byte.TYPE && cls == Byte.class) {
            return true;
        }
        return cls2 == Character.TYPE && cls == Character.class;
    }

    @Override // com.nineoldandroids.util.c
    public V a(T t7) {
        Method method = this.f118221d;
        if (method != null) {
            try {
                return (V) method.invoke(t7, null);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7.getCause());
            }
        }
        Field field = this.f118222e;
        if (field == null) {
            throw new AssertionError();
        }
        try {
            return (V) field.get(t7);
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        }
    }

    @Override // com.nineoldandroids.util.c
    public boolean d() {
        return this.f118220c == null && this.f118222e == null;
    }

    @Override // com.nineoldandroids.util.c
    public void f(T t7, V v7) {
        Method method = this.f118220c;
        if (method != null) {
            try {
                method.invoke(t7, v7);
                return;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7.getCause());
            }
        }
        Field field = this.f118222e;
        if (field != null) {
            try {
                field.set(t7, v7);
            } catch (IllegalAccessException unused2) {
                throw new AssertionError();
            }
        } else {
            throw new UnsupportedOperationException(dc.m998(2051870351) + b() + dc.m986(1246837496));
        }
    }
}
