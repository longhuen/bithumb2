package com.xshield;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: db.java */
/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private static final Set<String> IiiIIiiiII = new HashSet();
    private static int IIiIIiIIII = 0;

    public static String iiiIIIiiiI(Object obj) {
        String str = (String) obj;
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '8');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '4');
        }
        return new String(cArr);
    }

    private /* synthetic */ b() {
    }

    public static int iiiIIIiiiI(Context context, String str, List<File> list) {
        try {
            ApplicationInfo applicationInfoIiiIIIiiiI = iiiIIIiiiI(context);
            if (applicationInfoIiiIIIiiiI == null) {
                return -14;
            }
            Set<String> set = IiiIIiiiII;
            synchronized (set) {
                String str2 = applicationInfoIiiIIIiiiI.sourceDir;
                if (set.contains(str2)) {
                    return -13;
                }
                set.add(str2);
                try {
                    ClassLoader classLoader = context.getClassLoader();
                    if (classLoader == null) {
                        return -11;
                    }
                    return iiiIIIiiiI(classLoader, new File(str), list);
                } catch (Throwable unused) {
                    return -12;
                }
            }
        } catch (Throwable unused2) {
            return -10;
        }
    }

    private static /* synthetic */ ApplicationInfo iiiIIIiiiI(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            if (packageManager != null && packageName != null) {
                return packageManager.getApplicationInfo(packageName, 128);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static /* synthetic */ int iiiIIIiiiI(ClassLoader classLoader, File file, List<File> list) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (list.isEmpty()) {
            return -8;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return aa.iiiIIIiiiI(classLoader, list, file);
        }
        return k.iiiIIIiiiI(classLoader, list, file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Field iiiIIIiiiI(Object obj, String str) throws NoSuchFieldException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (Throwable unused) {
            }
        }
        StringBuilder sbInsert = new StringBuilder().insert(0, iiiIIIiiiI("rQQTP\u0018"));
        sbInsert.append(str);
        sbInsert.append(iiiIIIiiiI("\u0014V[L\u0014^[MZ\\\u0014QZ\u0018"));
        sbInsert.append(obj.getClass());
        throw new NoSuchFieldException(sbInsert.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iiiIIIiiiI, reason: collision with other method in class */
    public static /* synthetic */ Method m963iiiIIIiiiI(Object obj, String str) throws NoSuchMethodException {
        Class<?>[] parameterTypes;
        Method declaredMethod;
        Class<?> superclass = obj.getClass();
        while (true) {
            int i7 = 0;
            if (superclass != null) {
                try {
                    Method[] declaredMethods = superclass.getDeclaredMethods();
                    int length = declaredMethods.length;
                    while (true) {
                        if (i7 >= length) {
                            parameterTypes = null;
                            break;
                        }
                        Method method = declaredMethods[i7];
                        if (method.getName().equals(str)) {
                            parameterTypes = method.getParameterTypes();
                            IIiIIiIIII = parameterTypes.length;
                            break;
                        }
                        i7++;
                    }
                    declaredMethod = superclass.getDeclaredMethod(str, parameterTypes);
                    if (!declaredMethod.isAccessible()) {
                        declaredMethod.setAccessible(true);
                        break;
                    }
                    break;
                } catch (Throwable unused) {
                    superclass = superclass.getSuperclass();
                }
            } else {
                StringBuilder sbInsert = new StringBuilder().insert(0, iiiIIIiiiI("uQL\\WP\u0018"));
                sbInsert.append(str);
                sbInsert.append(iiiIIIiiiI("\u0014V[L\u0014^[MZ\\\u0014QZ\u0018"));
                sbInsert.append(obj.getClass());
                throw new NoSuchMethodException(sbInsert.toString());
            }
        }
        return declaredMethod;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void iiiIIIiiiI(Object obj, Object[] objArr) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Field fieldIiiIIIiiiI = iiiIIIiiiI(obj, iiiIIIiiiI("\\Q@qTQUQV@K"));
        Object[] objArr2 = (Object[]) fieldIiiIIIiiiI.get(obj);
        if (objArr2 == null) {
            return;
        }
        Object[] objArr3 = (Object[]) Array.newInstance((Class<?>) Objects.requireNonNull(objArr2.getClass().getComponentType()), objArr2.length + objArr.length);
        System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        fieldIiiIIIiiiI.set(obj, objArr3);
    }
}
