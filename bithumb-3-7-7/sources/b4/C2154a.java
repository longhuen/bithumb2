package b4;

import com.google.gson.JsonIOException;
import com.xshield.dc;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: b4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C2154a {
    private C2154a() {
    }

    private static String a(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        sb.append('#');
        sb.append(constructor.getDeclaringClass().getSimpleName());
        sb.append('(');
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        for (int i7 = 0; i7 < parameterTypes.length; i7++) {
            if (i7 > 0) {
                sb.append(dc.m991(-622136802));
            }
            sb.append(parameterTypes[i7].getSimpleName());
        }
        sb.append(')');
        return sb.toString();
    }

    public static void b(Field field) throws JsonIOException {
        try {
            field.setAccessible(true);
        } catch (Exception e7) {
            throw new JsonIOException(dc.m996(-61752574) + field.getDeclaringClass().getName() + dc.m985(-84618660) + field.getName() + "' accessible; either change its visibility or write a custom TypeAdapter for its declaring type", e7);
        }
    }

    public static String c(Constructor<?> constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e7) {
            return dc.m991(-621480794) + a(constructor) + "' accessible; either change its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e7.getMessage();
        }
    }
}
