package com.squareup.otto;

import com.xshield.dc;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<Class<?>, Map<Class<?>, Method>> f127350a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<Class<?>, Map<Class<?>, Set<Method>>> f127351b = new ConcurrentHashMap();

    private a() {
    }

    static Map<Class<?>, e> a(Object obj) {
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map<Class<?>, Method> map2 = f127350a.get(cls);
        if (map2 == null) {
            map2 = new HashMap<>();
            d(cls, map2);
        }
        if (!map2.isEmpty()) {
            for (Map.Entry<Class<?>, Method> entry : map2.entrySet()) {
                map.put(entry.getKey(), new e(obj, entry.getValue()));
            }
        }
        return map;
    }

    static Map<Class<?>, Set<d>> b(Object obj) {
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map<Class<?>, Set<Method>> map2 = f127351b.get(cls);
        if (map2 == null) {
            map2 = new HashMap<>();
            e(cls, map2);
        }
        if (!map2.isEmpty()) {
            for (Map.Entry<Class<?>, Set<Method>> entry : map2.entrySet()) {
                HashSet hashSet = new HashSet();
                Iterator<Method> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    hashSet.add(new d(obj, it.next()));
                }
                map.put(entry.getKey(), hashSet);
            }
        }
        return map;
    }

    private static void c(Class<?> cls, Map<Class<?>, Method> map, Map<Class<?>, Set<Method>> map2) {
        for (Method method : cls.getDeclaredMethods()) {
            if (!method.isBridge()) {
                boolean zIsAnnotationPresent = method.isAnnotationPresent(h.class);
                String strM998 = dc.m998(2051938111);
                String strM991 = dc.m991(-621328746);
                if (zIsAnnotationPresent) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length != 1) {
                        throw new IllegalArgumentException(strM991 + method + " has @Subscribe annotation but requires " + parameterTypes.length + " arguments.  Methods must require a single argument.");
                    }
                    Class<?> cls2 = parameterTypes[0];
                    boolean zIsInterface = cls2.isInterface();
                    String strM986 = dc.m986(1246896816);
                    if (zIsInterface) {
                        throw new IllegalArgumentException(strM991 + method + strM986 + cls2 + " which is an interface.  Subscription must be on a concrete class type.");
                    }
                    if ((1 & method.getModifiers()) == 0) {
                        throw new IllegalArgumentException(strM991 + method + strM986 + cls2 + strM998);
                    }
                    Set<Method> hashSet = map2.get(cls2);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map2.put(cls2, hashSet);
                    }
                    hashSet.add(method);
                } else if (method.isAnnotationPresent(g.class)) {
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes2.length != 0) {
                        throw new IllegalArgumentException(strM991 + method + "has @Produce annotation but requires " + parameterTypes2.length + " arguments.  Methods must require zero arguments.");
                    }
                    if (method.getReturnType() == Void.class) {
                        throw new IllegalArgumentException(strM991 + method + " has a return type of void.  Must declare a non-void type.");
                    }
                    Class<?> returnType = method.getReturnType();
                    boolean zIsInterface2 = returnType.isInterface();
                    String strM9862 = dc.m986(1246897584);
                    if (zIsInterface2) {
                        throw new IllegalArgumentException(strM991 + method + strM9862 + returnType + " which is an interface.  Producers must return a concrete class type.");
                    }
                    if (returnType.equals(Void.TYPE)) {
                        throw new IllegalArgumentException(strM991 + method + " has @Produce annotation but has no return type.");
                    }
                    if ((1 & method.getModifiers()) == 0) {
                        throw new IllegalArgumentException(strM991 + method + strM9862 + returnType + strM998);
                    }
                    if (map.containsKey(returnType)) {
                        throw new IllegalArgumentException("Producer for type " + returnType + " has already been registered.");
                    }
                    map.put(returnType, method);
                } else {
                    continue;
                }
            }
        }
        f127350a.put(cls, map);
        f127351b.put(cls, map2);
    }

    private static void d(Class<?> cls, Map<Class<?>, Method> map) {
        c(cls, map, new HashMap());
    }

    private static void e(Class<?> cls, Map<Class<?>, Set<Method>> map) {
        c(cls, new HashMap(), map);
    }
}
