package com.softsecurity.transkey.util;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f127308a = "DebugLog";

    public static String a(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        return h("H") + stackTraceElement.getFileName().replace(com.softsecurity.transkey.pattern.zhanghai.f.e("[\u0018\u0014\u0004\u0014"), "") + h("&)") + stackTraceElement.getMethodName() + com.softsecurity.transkey.pattern.zhanghai.f.e("/U") + str;
    }

    public static void b() {
    }

    public static void c(String str) {
    }

    public static void d() {
    }

    public static void e(String str) {
    }

    public static void f() {
    }

    public static void g(String str) {
    }

    public static String h(Object obj) {
        String str = (String) obj;
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 19);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 28);
        }
        return new String(cArr);
    }

    public static void i() {
    }

    public static void j(String str) {
    }

    public static void k() {
    }

    public static void l(String str) {
    }
}
