package androidx.sqlite.db;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f27376j = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27378b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f27380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object[] f27381e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27377a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f27379c = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f27382f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f27383g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f27384h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f27385i = null;

    private g(String str) {
        this.f27378b = str;
    }

    private static void a(StringBuilder sb, String str, String str2) {
        if (i(str2)) {
            return;
        }
        sb.append(str);
        sb.append(str2);
    }

    private static void b(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            String str = strArr[i7];
            if (i7 > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(' ');
    }

    public static g c(String str) {
        return new g(str);
    }

    private static boolean i(String str) {
        return str == null || str.length() == 0;
    }

    public g d(String[] strArr) {
        this.f27379c = strArr;
        return this;
    }

    public f e() {
        if (i(this.f27382f) && !i(this.f27383g)) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        StringBuilder sb = new StringBuilder(120);
        sb.append("SELECT ");
        if (this.f27377a) {
            sb.append("DISTINCT ");
        }
        String[] strArr = this.f27379c;
        if (strArr == null || strArr.length == 0) {
            sb.append(" * ");
        } else {
            b(sb, strArr);
        }
        sb.append(" FROM ");
        sb.append(this.f27378b);
        a(sb, " WHERE ", this.f27380d);
        a(sb, " GROUP BY ", this.f27382f);
        a(sb, " HAVING ", this.f27383g);
        a(sb, " ORDER BY ", this.f27384h);
        a(sb, " LIMIT ", this.f27385i);
        return new b(sb.toString(), this.f27381e);
    }

    public g f() {
        this.f27377a = true;
        return this;
    }

    public g g(String str) {
        this.f27382f = str;
        return this;
    }

    public g h(String str) {
        this.f27383g = str;
        return this;
    }

    public g j(String str) {
        if (i(str) || f27376j.matcher(str).matches()) {
            this.f27385i = str;
            return this;
        }
        throw new IllegalArgumentException("invalid LIMIT clauses:" + str);
    }

    public g k(String str) {
        this.f27384h = str;
        return this;
    }

    public g l(String str, Object[] objArr) {
        this.f27380d = str;
        this.f27381e = objArr;
        return this;
    }
}
