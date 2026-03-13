package androidx.core.util;

import androidx.annotation.InterfaceC1520u;
import androidx.annotation.NonNull;
import androidx.annotation.W;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class s {

    @W(19)
    static class a {
        private a() {
        }

        @InterfaceC1520u
        static boolean a(Object obj, Object obj2) {
            return Objects.equals(obj, obj2);
        }

        @InterfaceC1520u
        static int b(Object... objArr) {
            return Objects.hash(objArr);
        }
    }

    private s() {
    }

    public static boolean a(@androidx.annotation.P Object obj, @androidx.annotation.P Object obj2) {
        return a.a(obj, obj2);
    }

    public static int b(@androidx.annotation.P Object... objArr) {
        return a.b(objArr);
    }

    public static int c(@androidx.annotation.P Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @NonNull
    public static <T> T d(@androidx.annotation.P T t7) {
        t7.getClass();
        return t7;
    }

    @NonNull
    public static <T> T e(@androidx.annotation.P T t7, @NonNull String str) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(str);
    }

    @androidx.annotation.P
    public static String f(@androidx.annotation.P Object obj, @androidx.annotation.P String str) {
        return obj != null ? obj.toString() : str;
    }
}
