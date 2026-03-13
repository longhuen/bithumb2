package org.apache.commons.lang3;

import androidx.constraintlayout.core.motion.utils.w;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char f151059c = '$';

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f151061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f151062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, String> f151063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, String> f151064h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char f151057a = '.';

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f151058b = String.valueOf(f151057a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f151060d = String.valueOf('$');

    static {
        HashMap map = new HashMap();
        f151061e = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(Integer.TYPE, Integer.class);
        map.put(Long.TYPE, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(Float.TYPE, Float.class);
        Class cls = Void.TYPE;
        map.put(cls, cls);
        f151062f = new HashMap();
        for (Class<?> cls2 : map.keySet()) {
            Class<?> cls3 = f151061e.get(cls2);
            if (!cls2.equals(cls3)) {
                f151062f.put(cls3, cls2);
            }
        }
        f151063g = new HashMap();
        f151064h = new HashMap();
        a("int", "I");
        a(w.b.f12780e, "Z");
        a(w.b.f12777b, "F");
        a("long", "J");
        a("short", "S");
        a("byte", "B");
        a("double", "D");
        a("char", "C");
    }

    public static boolean A(Class<?> cls, Class<?> cls2) {
        return B(cls, cls2, u.j(m.JAVA_1_5));
    }

    public static boolean B(Class<?> cls, Class<?> cls2, boolean z7) {
        if (cls2 == null) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (z7) {
            if (cls.isPrimitive() && !cls2.isPrimitive() && (cls = F(cls)) == null) {
                return false;
            }
            if (cls2.isPrimitive() && !cls.isPrimitive() && (cls = J(cls)) == null) {
                return false;
            }
        }
        if (cls.equals(cls2)) {
            return true;
        }
        if (!cls.isPrimitive()) {
            return cls2.isAssignableFrom(cls);
        }
        if (!cls2.isPrimitive()) {
            return false;
        }
        Class cls3 = Integer.TYPE;
        if (cls3.equals(cls)) {
            return Long.TYPE.equals(cls2) || Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        Class cls4 = Long.TYPE;
        if (cls4.equals(cls)) {
            return Float.TYPE.equals(cls2) || Double.TYPE.equals(cls2);
        }
        if (Boolean.TYPE.equals(cls)) {
            return false;
        }
        Class cls5 = Double.TYPE;
        if (cls5.equals(cls)) {
            return false;
        }
        Class cls6 = Float.TYPE;
        if (cls6.equals(cls)) {
            return cls5.equals(cls2);
        }
        if (Character.TYPE.equals(cls)) {
            return cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        Class cls7 = Short.TYPE;
        if (cls7.equals(cls)) {
            return cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        if (Byte.TYPE.equals(cls)) {
            return cls7.equals(cls2) || cls3.equals(cls2) || cls4.equals(cls2) || cls6.equals(cls2) || cls5.equals(cls2);
        }
        return false;
    }

    public static boolean C(Class<?>[] clsArr, Class<?>... clsArr2) {
        return D(clsArr, clsArr2, u.j(m.JAVA_1_5));
    }

    public static boolean D(Class<?>[] clsArr, Class<?>[] clsArr2, boolean z7) {
        if (!b.R0(clsArr, clsArr2)) {
            return false;
        }
        if (clsArr == null) {
            clsArr = b.f150898b;
        }
        if (clsArr2 == null) {
            clsArr2 = b.f150898b;
        }
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            if (!B(clsArr[i7], clsArr2[i7], z7)) {
                return false;
            }
        }
        return true;
    }

    public static boolean E(Class<?> cls) {
        return (cls == null || cls.getEnclosingClass() == null) ? false : true;
    }

    public static Class<?> F(Class<?> cls) {
        return (cls == null || !cls.isPrimitive()) ? cls : f151061e.get(cls);
    }

    public static Class<?>[] G(Class<?>... clsArr) {
        if (clsArr == null) {
            return null;
        }
        if (clsArr.length == 0) {
            return clsArr;
        }
        Class<?>[] clsArr2 = new Class[clsArr.length];
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            clsArr2[i7] = F(clsArr[i7]);
        }
        return clsArr2;
    }

    private static String H(String str) {
        String strZ = t.z(str);
        if (strZ == null) {
            throw new NullPointerException("className must not be null.");
        }
        if (!strZ.endsWith(okhttp3.w.f150573p)) {
            return strZ;
        }
        StringBuilder sb = new StringBuilder();
        while (strZ.endsWith(okhttp3.w.f150573p)) {
            strZ = strZ.substring(0, strZ.length() - 2);
            sb.append("[");
        }
        String str2 = f151063g.get(strZ);
        if (str2 != null) {
            sb.append(str2);
        } else {
            sb.append("L");
            sb.append(strZ);
            sb.append(";");
        }
        return sb.toString();
    }

    public static Class<?>[] I(Object... objArr) {
        if (objArr == null) {
            return null;
        }
        if (objArr.length == 0) {
            return b.f150898b;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            clsArr[i7] = obj == null ? null : obj.getClass();
        }
        return clsArr;
    }

    public static Class<?> J(Class<?> cls) {
        return f151062f.get(cls);
    }

    public static Class<?>[] K(Class<?>... clsArr) {
        if (clsArr == null) {
            return null;
        }
        if (clsArr.length == 0) {
            return clsArr;
        }
        Class<?>[] clsArr2 = new Class[clsArr.length];
        for (int i7 = 0; i7 < clsArr.length; i7++) {
            clsArr2[i7] = J(clsArr[i7]);
        }
        return clsArr2;
    }

    private static void a(String str, String str2) {
        f151063g.put(str, str2);
        f151064h.put(str2, str);
    }

    public static List<Class<?>> b(List<String> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Class.forName(it.next()));
            } catch (Exception unused) {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static List<String> c(List<Class<?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Class<?> cls : list) {
            if (cls == null) {
                arrayList.add(null);
            } else {
                arrayList.add(cls.getName());
            }
        }
        return arrayList;
    }

    public static List<Class<?>> d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e(cls, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    private static void e(Class<?> cls, HashSet<Class<?>> hashSet) {
        while (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (hashSet.add(cls2)) {
                    e(cls2, hashSet);
                }
            }
            cls = cls.getSuperclass();
        }
    }

    public static List<Class<?>> f(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            arrayList.add(superclass);
        }
        return arrayList;
    }

    private static String g(String str) {
        String strZ = t.z(str);
        if (strZ == null) {
            return null;
        }
        int i7 = 0;
        while (strZ.startsWith("[")) {
            i7++;
            strZ = strZ.substring(1);
        }
        if (i7 < 1) {
            return strZ;
        }
        if (strZ.startsWith("L")) {
            strZ = strZ.substring(1, strZ.endsWith(";") ? strZ.length() - 1 : strZ.length());
        } else if (strZ.length() > 0) {
            strZ = f151064h.get(strZ.substring(0, 1));
        }
        StringBuilder sb = new StringBuilder(strZ);
        for (int i8 = 0; i8 < i7; i8++) {
            sb.append(okhttp3.w.f150573p);
        }
        return sb.toString();
    }

    public static Class<?> h(ClassLoader classLoader, String str) throws ClassNotFoundException {
        return i(classLoader, str, true);
    }

    public static Class<?> i(ClassLoader classLoader, String str, boolean z7) throws ClassNotFoundException {
        try {
            Map<String, String> map = f151063g;
            if (!map.containsKey(str)) {
                return Class.forName(H(str), z7, classLoader);
            }
            return Class.forName("[" + map.get(str), z7, classLoader).getComponentType();
        } catch (ClassNotFoundException e7) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                try {
                    return i(classLoader, str.substring(0, iLastIndexOf) + '$' + str.substring(iLastIndexOf + 1), z7);
                } catch (ClassNotFoundException unused) {
                    throw e7;
                }
            }
            throw e7;
        }
    }

    public static Class<?> j(String str) throws ClassNotFoundException {
        return k(str, true);
    }

    public static Class<?> k(String str, boolean z7) throws ClassNotFoundException {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = k.class.getClassLoader();
        }
        return i(contextClassLoader, str, z7);
    }

    public static String l(Class<?> cls) {
        return cls == null ? "" : n(cls.getName());
    }

    public static String m(Object obj, String str) {
        return obj == null ? str : n(obj.getClass().getName());
    }

    public static String n(String str) {
        return q(g(str));
    }

    public static String o(Class<?> cls) {
        return cls == null ? "" : q(cls.getName());
    }

    public static String p(Object obj, String str) {
        return obj == null ? str : o(obj.getClass());
    }

    public static String q(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        while (str.charAt(0) == '[') {
            str = str.substring(1);
        }
        if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
            str = str.substring(1);
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : str.substring(0, iLastIndexOf);
    }

    public static Method r(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method method = cls.getMethod(str, clsArr);
        if (Modifier.isPublic(method.getDeclaringClass().getModifiers())) {
            return method;
        }
        ArrayList<Class> arrayList = new ArrayList();
        arrayList.addAll(d(cls));
        arrayList.addAll(f(cls));
        for (Class cls2 : arrayList) {
            if (Modifier.isPublic(cls2.getModifiers())) {
                try {
                    Method method2 = cls2.getMethod(str, clsArr);
                    if (Modifier.isPublic(method2.getDeclaringClass().getModifiers())) {
                        return method2;
                    }
                } catch (NoSuchMethodException unused) {
                }
            }
        }
        throw new NoSuchMethodException("Can't find a public method for " + str + " " + b.S2(clsArr));
    }

    public static String s(Class<?> cls) {
        return cls == null ? "" : u(cls.getName());
    }

    public static String t(Object obj, String str) {
        return obj == null ? str : u(obj.getClass().getName());
    }

    public static String u(String str) {
        return x(g(str));
    }

    public static String v(Class<?> cls) {
        return cls == null ? "" : x(cls.getName());
    }

    public static String w(Object obj, String str) {
        return obj == null ? str : v(obj.getClass());
    }

    public static String x(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str.startsWith("[")) {
            while (str.charAt(0) == '[') {
                str = str.substring(1);
                sb.append(okhttp3.w.f150573p);
            }
            if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
                str = str.substring(1, str.length() - 1);
            }
        }
        Map<String, String> map = f151064h;
        if (map.containsKey(str)) {
            str = map.get(str);
        }
        int iLastIndexOf = str.lastIndexOf(46);
        int iIndexOf = str.indexOf(36, iLastIndexOf != -1 ? iLastIndexOf + 1 : 0);
        String strSubstring = str.substring(iLastIndexOf + 1);
        if (iIndexOf != -1) {
            strSubstring = strSubstring.replace('$', f151057a);
        }
        return strSubstring + ((Object) sb);
    }

    public static String y(Class<?> cls) {
        return cls == null ? "" : cls.getSimpleName();
    }

    public static String z(Object obj, String str) {
        return obj == null ? str : y(obj.getClass());
    }
}
