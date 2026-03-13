package v1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: v1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8255c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public static final String f160532A = "^[0-9a-zA-Zㄱ-ㅎㅏ-ㅣ가-힣\\(\\)\\[\\]\\*\\,\\.\\|\\@~_\\-\\s\\u20A9\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @NotNull
    public static final String f160533B = "^(https?):\\/\\/([^:\\/\\s]+)(:([^\\/]*))?((\\/[^\\s/\\/]+)*)?\\/?([^#\\s\\?]*)(\\?([^#\\s]*))?(#(\\w*))?$";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NotNull
    public static final String f160534C = ".*[ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣᆢㆍᆞ].*";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public static final String f160535D = "<(?i)b(?i)r ?/?>";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C8255c f160536a = new C8255c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f160537b = "^[0-9]*$";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f160538c = "^[0-9\\-]*$";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f160539d = "[^ㄱ-ㅎㅏ-ㅣ가-힣]";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f160540e = "[^0-9.-]*";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final String f160541f = "^[a-zA-Z]*$";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f160542g = "^[a-zA-Z0-9]*$";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final String f160543h = "^(?=.*[a-z])(?=.*[A-Z]).{1,64}$";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final String f160544i = "^[a-zA-Z0-9~!@#$%^*]*$";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final String f160545j = "^[a-zA-Z0-9~!@#$%^*]{8,64}$";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final String f160546k = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[~!@#$%^*]).{1,64}$";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final String f160547l = "^[0-9a-zA-Zㄱ-ㅎㅏ-ㅣ가-힣\\-\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String f160548m = "^[0-9a-zA-Zㄱ-ㅎㅏ-ㅣ가-힣\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final String f160549n = "^[a-zA-Z0-9\\s\\p{Hangul}]*$";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final String f160550o = "^[a-zA-Z0-9\\s\\p{Hangul}-]*$";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final String f160551p = "^[0-9a-zA-Zㄱ-ㅎㅏ-ㅣ가-힣!@#\\$%^*\\-\\s]*$";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final String f160552q = "^[0-9a-zA-Zㄱ-ㅎㅏ-ㅣ가-힣\\.\\-\\(\\)\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String f160553r = "^(?=.*[0-9])(?=.*[~!@#$%^*]).{1,64}$";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final String f160554s = "^[a-zA-Z0-9._!#$%&*+-/=?^{}~]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-]{1,64}$";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final String f160555t = "^[a-zA-Z0-9._!#%&*+-/=?^{}~]+@[a-zA-Z0-9.-]+\\.[a-zA-Z0-9.-]{2,6}$";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final String f160556u = "^[ㄱ-ㅎㅏ-ㅣ가-힣\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final String f160557v = "^[0-9ㄱ-ㅎㅏ-ㅣ가-힣\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final String f160558w = "^[0-9ㄱ-ㅎㅏ-ㅣ가-힣\\-\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public static final String f160559x = "^[A-Zㄱ-ㅎㅏ-ㅣ가-힣\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public static final String f160560y = "[^A-Zㄱ-ㅎㅏ-ㅣ가-힣\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public static final String f160561z = "^[0-9a-zA-Zㄱ-ㅎㅏ-ㅣ가-힣\\(\\)\\[\\]@~_\\-\\s\\u318D\\u119E\\u11A2\\u2022\\u2025\\u00B7\\uFE55]*$";

    private C8255c() {
    }
}
