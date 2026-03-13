package com.raon.lockmodule.g;

import com.raon.lockmodule.api.PatternManager;
import com.xshield.dc;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class pat_ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f121911a = "PATTERN_TIME";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f121912g = "PATTERN_ID";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f121913h = "PATTERN_WRONG";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f121914m = "PATTERN_RESOLVE3";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f121915n = "PATTERN_INDEX";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f121916p = "PATTERN_RESOLVE2";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f121917w = "PATTERN_SR";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f121918y = "PATTERN_RESOLVE1";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f121919z = "PATTERN_HASH";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuffer f121920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuffer f121921c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f121922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f121923j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f121924l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f121925o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f121926q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f121927r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f121928v;

    public pat_ob(int i7, String str, String str2, String str3, int i8, String str4, String str5, String str6, String str7) {
        this.f121925o = i7;
        this.f121921c = new StringBuffer(str3);
        this.f121920b = new StringBuffer(str2);
        this.f121923j = i8;
        this.f121926q = str4;
        this.f121928v = str5;
        this.f121924l = str6;
        this.f121927r = str7;
        this.f121922i = str;
    }

    public static String H(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'r');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'J');
        }
        return new String(cArr);
    }

    public String A() {
        return this.f121924l;
    }

    public String D() {
        return this.f121927r;
    }

    public String F() {
        return this.f121921c.toString();
    }

    public int M() {
        return this.f121925o;
    }

    public void e(String str) {
        this.f121921c.setLength(0);
        this.f121921c.append(str);
    }

    public void g(String str) {
        this.f121920b.setLength(0);
        this.f121920b.append(str);
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, PatternManager.H(dc.m986(1246989640)));
        sbInsert.append(this.f121925o);
        sbInsert.append(H("^j\u0001>\u0000\u000f\u001c)!\u0018O"));
        sbInsert.append((Object) this.f121921c);
        sbInsert.append(PatternManager.H(dc.m998(2052045079)));
        sbInsert.append((Object) this.f121920b);
        sbInsert.append(H("fR$%8\u001d$\u0015\t\u001c>O"));
        sbInsert.append(this.f121923j);
        sbInsert.append(PatternManager.H(dc.m997(-719674211)));
        sbInsert.append(this.f121928v);
        sbInsert.append('\'');
        sbInsert.append(H("^j\u0001>\u0000\u0018\u00179\u001d&\u0004/@wU"));
        sbInsert.append(this.f121924l);
        sbInsert.append('\'');
        sbInsert.append(PatternManager.H(dc.m992(-876526141)));
        sbInsert.append(this.f121927r);
        sbInsert.append('\'');
        sbInsert.append(H("^j\u0001>\u0000\u000e\u0013>\u0017wU"));
        sbInsert.append(this.f121926q);
        sbInsert.append('\'');
        sbInsert.append(PatternManager.H(dc.m985(-85810108)));
        sbInsert.append(this.f121922i);
        sbInsert.append('\'');
        sbInsert.append('}');
        return sbInsert.toString();
    }

    public void A(String str) {
        this.f121924l = str;
    }

    public void D(String str) {
        this.f121926q = str;
    }

    public void F(String str) {
        this.f121922i = str;
    }

    public void H(int i7) {
        this.f121925o = i7;
    }

    public void M(int i7) {
        this.f121923j = i7;
    }

    public int H() {
        return this.f121923j;
    }

    /* JADX INFO: renamed from: M, reason: collision with other method in class */
    public String m471M() {
        return this.f121928v;
    }

    public String e() {
        return this.f121920b.toString();
    }

    public String g() {
        return this.f121926q;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public void m470H(String str) {
        this.f121928v = str;
    }

    public void M(String str) {
        this.f121927r = str;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public void m469H() {
        for (int i7 = 0; i7 < this.f121921c.length(); i7++) {
            this.f121921c.setCharAt(i7, 'A');
        }
        for (int i8 = 0; i8 < this.f121920b.length(); i8++) {
            this.f121920b.setCharAt(i8, 'A');
        }
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public String m467H() {
        return this.f121922i;
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public JSONObject m468H() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PATTERN_INDEX", this.f121925o);
            jSONObject.put("PATTERN_ID", this.f121925o);
            jSONObject.put("PATTERN_HASH", this.f121920b);
            jSONObject.put("PATTERN_SR", this.f121921c);
            jSONObject.put("PATTERN_WRONG", this.f121923j);
            jSONObject.put("PATTERN_TIME", this.f121926q);
            jSONObject.put("PATTERN_RESOLVE1", this.f121928v);
            jSONObject.put("PATTERN_RESOLVE2", this.f121924l);
            jSONObject.put("PATTERN_RESOLVE3", this.f121927r);
            return jSONObject;
        } catch (JSONException e7) {
            e7.printStackTrace();
            return jSONObject;
        }
    }
}
