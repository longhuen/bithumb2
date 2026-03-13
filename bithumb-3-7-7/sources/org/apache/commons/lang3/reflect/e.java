package org.apache.commons.lang3.reflect;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static Map<TypeVariable<?>, Type> a(Class<?> cls, ParameterizedType parameterizedType) {
        Class<?> clsG = g(parameterizedType);
        if (!o(cls, clsG)) {
            return null;
        }
        if (cls.equals(clsG)) {
            return k(parameterizedType, clsG, null);
        }
        Type typeC = c(cls, clsG);
        if (typeC instanceof Class) {
            return a((Class) typeC, parameterizedType);
        }
        ParameterizedType parameterizedType2 = (ParameterizedType) typeC;
        Map<TypeVariable<?>, Type> mapA = a(g(parameterizedType2), parameterizedType);
        w(cls, parameterizedType2, mapA);
        return mapA;
    }

    public static Type b(Type type) {
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return ((GenericArrayType) type).getGenericComponentType();
            }
            return null;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return cls.getComponentType();
        }
        return null;
    }

    private static Type c(Class<?> cls, Class<?> cls2) {
        Class<?> clsG;
        if (cls2.isInterface()) {
            Type type = null;
            for (Type type2 : cls.getGenericInterfaces()) {
                if (type2 instanceof ParameterizedType) {
                    clsG = g((ParameterizedType) type2);
                } else {
                    if (!(type2 instanceof Class)) {
                        throw new IllegalStateException("Unexpected generic interface type found: " + type2);
                    }
                    clsG = (Class) type2;
                }
                if (o(clsG, cls2) && r(type, clsG)) {
                    type = type2;
                }
            }
            if (type != null) {
                return type;
            }
        }
        return cls.getGenericSuperclass();
    }

    public static Type[] d(TypeVariable<?> typeVariable) {
        Type[] bounds = typeVariable.getBounds();
        return bounds.length == 0 ? new Type[]{Object.class} : x(bounds);
    }

    public static Type[] e(WildcardType wildcardType) {
        Type[] lowerBounds = wildcardType.getLowerBounds();
        return lowerBounds.length == 0 ? new Type[]{null} : lowerBounds;
    }

    public static Type[] f(WildcardType wildcardType) {
        Type[] upperBounds = wildcardType.getUpperBounds();
        return upperBounds.length == 0 ? new Type[]{Object.class} : x(upperBounds);
    }

    private static Class<?> g(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        if (rawType instanceof Class) {
            return (Class) rawType;
        }
        throw new IllegalStateException("Wait... What!? Type of rawType: " + rawType);
    }

    public static Class<?> h(Type type, Type type2) {
        Map<TypeVariable<?>, Type> mapL;
        Type type3;
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return g((ParameterizedType) type);
        }
        if (type instanceof TypeVariable) {
            if (type2 == null) {
                return null;
            }
            GenericDeclaration genericDeclaration = ((TypeVariable) type).getGenericDeclaration();
            if (!(genericDeclaration instanceof Class) || (mapL = l(type2, (Class) genericDeclaration)) == null || (type3 = mapL.get(type)) == null) {
                return null;
            }
            return h(type3, type2);
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(h(((GenericArrayType) type).getGenericComponentType(), type2), 0).getClass();
        }
        if (type instanceof WildcardType) {
            return null;
        }
        throw new IllegalArgumentException("unknown type: " + type);
    }

    private static Map<TypeVariable<?>, Type> i(Class<?> cls, Class<?> cls2, Map<TypeVariable<?>, Type> map) {
        if (!o(cls, cls2)) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (cls2.isPrimitive()) {
                return new HashMap();
            }
            cls = k.F(cls);
        }
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        return (cls.getTypeParameters().length > 0 || cls2.equals(cls)) ? map2 : m(c(cls, cls2), cls2, map2);
    }

    public static Map<TypeVariable<?>, Type> j(ParameterizedType parameterizedType) {
        return k(parameterizedType, g(parameterizedType), null);
    }

    private static Map<TypeVariable<?>, Type> k(ParameterizedType parameterizedType, Class<?> cls, Map<TypeVariable<?>, Type> map) {
        Map<TypeVariable<?>, Type> map2;
        Class<?> clsG = g(parameterizedType);
        if (!o(clsG, cls)) {
            return null;
        }
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            ParameterizedType parameterizedType2 = (ParameterizedType) ownerType;
            map2 = k(parameterizedType2, g(parameterizedType2), map);
        } else {
            map2 = map == null ? new HashMap<>() : new HashMap(map);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeVariable<Class<?>>[] typeParameters = clsG.getTypeParameters();
        for (int i7 = 0; i7 < typeParameters.length; i7++) {
            Type type = actualTypeArguments[i7];
            TypeVariable<Class<?>> typeVariable = typeParameters[i7];
            if (map2.containsKey(type)) {
                type = map2.get(type);
            }
            map2.put(typeVariable, type);
        }
        return cls.equals(clsG) ? map2 : m(c(clsG, cls), cls, map2);
    }

    public static Map<TypeVariable<?>, Type> l(Type type, Class<?> cls) {
        return m(type, cls, null);
    }

    private static Map<TypeVariable<?>, Type> m(Type type, Class<?> cls, Map<TypeVariable<?>, Type> map) {
        if (type instanceof Class) {
            return i((Class) type, cls, map);
        }
        if (type instanceof ParameterizedType) {
            return k((ParameterizedType) type, cls, map);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (cls.isArray()) {
                cls = cls.getComponentType();
            }
            return m(genericComponentType, cls, map);
        }
        int i7 = 0;
        if (type instanceof WildcardType) {
            Type[] typeArrF = f((WildcardType) type);
            int length = typeArrF.length;
            while (i7 < length) {
                Type type2 = typeArrF[i7];
                if (o(type2, cls)) {
                    return m(type2, cls, map);
                }
                i7++;
            }
            return null;
        }
        if (!(type instanceof TypeVariable)) {
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        Type[] typeArrD = d((TypeVariable) type);
        int length2 = typeArrD.length;
        while (i7 < length2) {
            Type type3 = typeArrD[i7];
            if (o(type3, cls)) {
                return m(type3, cls, map);
            }
            i7++;
        }
        return null;
    }

    public static boolean n(Type type) {
        return (type instanceof GenericArrayType) || ((type instanceof Class) && ((Class) type).isArray());
    }

    private static boolean o(Type type, Class<?> cls) {
        if (type == null) {
            return cls == null || !cls.isPrimitive();
        }
        if (cls == null) {
            return false;
        }
        if (cls.equals(type)) {
            return true;
        }
        if (type instanceof Class) {
            return k.A((Class) type, cls);
        }
        if (type instanceof ParameterizedType) {
            return o(g((ParameterizedType) type), cls);
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : ((TypeVariable) type).getBounds()) {
                if (o(type2, cls)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            if (cls.equals(Object.class)) {
                return true;
            }
            return cls.isArray() && o(((GenericArrayType) type).getGenericComponentType(), cls.getComponentType());
        }
        if (type instanceof WildcardType) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    private static boolean p(Type type, GenericArrayType genericArrayType, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (genericArrayType == null) {
            return false;
        }
        if (genericArrayType.equals(type)) {
            return true;
        }
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() && s(cls.getComponentType(), genericComponentType, map);
        }
        if (type instanceof GenericArrayType) {
            return s(((GenericArrayType) type).getGenericComponentType(), genericComponentType, map);
        }
        if (type instanceof WildcardType) {
            for (Type type2 : f((WildcardType) type)) {
                if (r(type2, genericArrayType)) {
                    return true;
                }
            }
            return false;
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof ParameterizedType) {
                return false;
            }
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        for (Type type3 : d((TypeVariable) type)) {
            if (r(type3, genericArrayType)) {
                return true;
            }
        }
        return false;
    }

    private static boolean q(Type type, ParameterizedType parameterizedType, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (parameterizedType == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class<?> clsG = g(parameterizedType);
        Map<TypeVariable<?>, Type> mapM = m(type, clsG, null);
        if (mapM == null) {
            return false;
        }
        if (mapM.isEmpty()) {
            return true;
        }
        for (Map.Entry<TypeVariable<?>, Type> entry : k(parameterizedType, clsG, map).entrySet()) {
            Type value = entry.getValue();
            Type type2 = mapM.get(entry.getKey());
            if (type2 != null && !value.equals(type2) && (!(value instanceof WildcardType) || !s(type2, value, map))) {
                return false;
            }
        }
        return true;
    }

    public static boolean r(Type type, Type type2) {
        return s(type, type2, null);
    }

    private static boolean s(Type type, Type type2, Map<TypeVariable<?>, Type> map) {
        if (type2 == null || (type2 instanceof Class)) {
            return o(type, (Class) type2);
        }
        if (type2 instanceof ParameterizedType) {
            return q(type, (ParameterizedType) type2, map);
        }
        if (type2 instanceof GenericArrayType) {
            return p(type, (GenericArrayType) type2, map);
        }
        if (type2 instanceof WildcardType) {
            return u(type, (WildcardType) type2, map);
        }
        if (type2 instanceof TypeVariable) {
            return t(type, (TypeVariable) type2, map);
        }
        throw new IllegalStateException("found an unhandled type: " + type2);
    }

    private static boolean t(Type type, TypeVariable<?> typeVariable, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (typeVariable == null) {
            return false;
        }
        if (typeVariable.equals(type)) {
            return true;
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : d((TypeVariable) type)) {
                if (t(type2, typeVariable, map)) {
                    return true;
                }
            }
        }
        if ((type instanceof Class) || (type instanceof ParameterizedType) || (type instanceof GenericArrayType) || (type instanceof WildcardType)) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    private static boolean u(Type type, WildcardType wildcardType, Map<TypeVariable<?>, Type> map) {
        if (type == null) {
            return true;
        }
        if (wildcardType == null) {
            return false;
        }
        if (wildcardType.equals(type)) {
            return true;
        }
        Type[] typeArrF = f(wildcardType);
        Type[] typeArrE = e(wildcardType);
        if (!(type instanceof WildcardType)) {
            for (Type type2 : typeArrF) {
                if (!s(type, y(type2, map), map)) {
                    return false;
                }
            }
            for (Type type3 : typeArrE) {
                if (!s(y(type3, map), type, map)) {
                    return false;
                }
            }
            return true;
        }
        WildcardType wildcardType2 = (WildcardType) type;
        Type[] typeArrF2 = f(wildcardType2);
        Type[] typeArrE2 = e(wildcardType2);
        for (Type type4 : typeArrF) {
            Type typeY = y(type4, map);
            for (Type type5 : typeArrF2) {
                if (!s(type5, typeY, map)) {
                    return false;
                }
            }
        }
        for (Type type6 : typeArrE) {
            Type typeY2 = y(type6, map);
            for (Type type7 : typeArrE2) {
                if (!s(typeY2, type7, map)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean v(Object obj, Type type) {
        if (type == null) {
            return false;
        }
        return obj == null ? ((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true : s(obj.getClass(), type, null);
    }

    private static <T> void w(Class<T> cls, ParameterizedType parameterizedType, Map<TypeVariable<?>, Type> map) {
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            w(cls, (ParameterizedType) ownerType, map);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeVariable<Class<?>>[] typeParameters = g(parameterizedType).getTypeParameters();
        List listAsList = Arrays.asList(cls.getTypeParameters());
        for (int i7 = 0; i7 < actualTypeArguments.length; i7++) {
            TypeVariable<Class<?>> typeVariable = typeParameters[i7];
            Type type = actualTypeArguments[i7];
            if (listAsList.contains(type) && map.containsKey(typeVariable)) {
                map.put((TypeVariable) type, map.get(typeVariable));
            }
        }
    }

    public static Type[] x(Type[] typeArr) {
        int i7;
        if (typeArr.length < 2) {
            return typeArr;
        }
        HashSet hashSet = new HashSet(typeArr.length);
        int length = typeArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            Type type = typeArr[i8];
            int length2 = typeArr.length;
            while (true) {
                if (i7 >= length2) {
                    hashSet.add(type);
                    break;
                }
                Type type2 = typeArr[i7];
                i7 = (type == type2 || !s(type2, type, null)) ? i7 + 1 : 0;
            }
        }
        return (Type[]) hashSet.toArray(new Type[hashSet.size()]);
    }

    private static Type y(Type type, Map<TypeVariable<?>, Type> map) {
        if (!(type instanceof TypeVariable) || map == null) {
            return type;
        }
        Type type2 = map.get(type);
        if (type2 != null) {
            return type2;
        }
        throw new IllegalArgumentException("missing assignment type for type variable " + type);
    }

    public static boolean z(Map<TypeVariable<?>, Type> map) {
        for (Map.Entry<TypeVariable<?>, Type> entry : map.entrySet()) {
            TypeVariable<?> key = entry.getKey();
            Type value = entry.getValue();
            for (Type type : d(key)) {
                if (!s(value, y(type, map), map)) {
                    return false;
                }
            }
        }
        return true;
    }
}
