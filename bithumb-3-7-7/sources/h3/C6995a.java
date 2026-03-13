package h3;

/* JADX INFO: renamed from: h3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6995a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f132387a = "release";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f132388b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f132389c = "com.raonsecure.pattern";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f132390d = "1.0.35.6";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f132391e = "6d345ecd";

    public static String a(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 11);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 20);
        }
        return new String(cArr);
    }
}
