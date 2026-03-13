package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public class f extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f150925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f150926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String[] f150927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Class<?> f150928h;

    public f(Object obj) {
        super(obj);
        this.f150925e = false;
        this.f150926f = false;
        this.f150928h = null;
    }

    public static String A0(Object obj, Collection<String> collection) {
        return B0(obj, t0(collection));
    }

    public static String B0(Object obj, String... strArr) {
        return new f(obj).r0(strArr).toString();
    }

    static String[] t0(Collection<String> collection) {
        return collection == null ? org.apache.commons.lang3.b.f150899c : u0(collection.toArray());
    }

    static String[] u0(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj.toString());
            }
        }
        return (String[]) arrayList.toArray(org.apache.commons.lang3.b.f150899c);
    }

    public static String v0(Object obj) {
        return z0(obj, null, false, false, null);
    }

    public static String w0(Object obj, i iVar) {
        return z0(obj, iVar, false, false, null);
    }

    public static String x0(Object obj, i iVar, boolean z7) {
        return z0(obj, iVar, z7, false, null);
    }

    public static String y0(Object obj, i iVar, boolean z7, boolean z8) {
        return z0(obj, iVar, z7, z8, null);
    }

    public static <T> String z0(T t7, i iVar, boolean z7, boolean z8, Class<? super T> cls) {
        return new f(t7, iVar, null, cls, z7, z8).toString();
    }

    protected boolean h0(Field field) {
        if (field.getName().indexOf(36) != -1) {
            return false;
        }
        if (Modifier.isTransient(field.getModifiers()) && !n0()) {
            return false;
        }
        if (Modifier.isStatic(field.getModifiers()) && !m0()) {
            return false;
        }
        String[] strArr = this.f150927g;
        return strArr == null || Arrays.binarySearch(strArr, field.getName()) < 0;
    }

    protected void i0(Class<?> cls) {
        if (cls.isArray()) {
            o0(Z());
            return;
        }
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (Field field : declaredFields) {
            String name = field.getName();
            if (h0(field)) {
                try {
                    n(name, l0(field));
                } catch (IllegalAccessException e7) {
                    throw new InternalError("Unexpected IllegalAccessException: " + e7.getMessage());
                }
            }
        }
    }

    public String[] j0() {
        return (String[]) this.f150927g.clone();
    }

    public Class<?> k0() {
        return this.f150928h;
    }

    protected Object l0(Field field) throws IllegalAccessException, IllegalArgumentException {
        return field.get(Z());
    }

    public boolean m0() {
        return this.f150925e;
    }

    public boolean n0() {
        return this.f150926f;
    }

    public f o0(Object obj) {
        b0().J0(a0(), null, obj);
        return this;
    }

    public void p0(boolean z7) {
        this.f150925e = z7;
    }

    public void q0(boolean z7) {
        this.f150926f = z7;
    }

    public f r0(String... strArr) {
        if (strArr == null) {
            this.f150927g = null;
        } else {
            String[] strArrU0 = u0(strArr);
            this.f150927g = strArrU0;
            Arrays.sort(strArrU0);
        }
        return this;
    }

    public void s0(Class<?> cls) {
        Object objZ;
        if (cls != null && (objZ = Z()) != null && !cls.isInstance(objZ)) {
            throw new IllegalArgumentException("Specified class is not a superclass of the object");
        }
        this.f150928h = cls;
    }

    @Override // org.apache.commons.lang3.builder.h
    public String toString() {
        if (Z() == null) {
            return b0().s0();
        }
        Class<?> superclass = Z().getClass();
        i0(superclass);
        while (superclass.getSuperclass() != null && superclass != k0()) {
            superclass = superclass.getSuperclass();
            i0(superclass);
        }
        return super.toString();
    }

    public f(Object obj, i iVar) {
        super(obj, iVar);
        this.f150925e = false;
        this.f150926f = false;
        this.f150928h = null;
    }

    public f(Object obj, i iVar, StringBuffer stringBuffer) {
        super(obj, iVar, stringBuffer);
        this.f150925e = false;
        this.f150926f = false;
        this.f150928h = null;
    }

    public <T> f(T t7, i iVar, StringBuffer stringBuffer, Class<? super T> cls, boolean z7, boolean z8) {
        super(t7, iVar, stringBuffer);
        this.f150925e = false;
        this.f150926f = false;
        this.f150928h = null;
        s0(cls);
        q0(z7);
        p0(z8);
    }
}
