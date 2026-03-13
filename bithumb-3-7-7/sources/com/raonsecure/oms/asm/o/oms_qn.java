package com.raonsecure.oms.asm.o;

import com.raonsecure.oms.auth.utility.crypto.oms_e;
import com.raonsecure.oms.auth.utility.crypto.oms_za;

/* JADX INFO: loaded from: classes5.dex */
public class oms_qn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f122296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f122297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f122298c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f122299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short f122300f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short f122301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f122302i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private short f122303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f122304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f122305m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f122306o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f122307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f122308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f122309s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f122310t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f122311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f122312v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f122313w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private short f122314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f122315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private short f122316z;

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'u');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '[');
        }
        return new String(cArr);
    }

    public String C() {
        return this.f122304l;
    }

    public String F() {
        return this.f122299e;
    }

    public String I() {
        return this.f122308r;
    }

    public String K() {
        return this.f122315y;
    }

    public String M() {
        return this.f122309s;
    }

    public String b() {
        return this.f122307q;
    }

    public String e() {
        return this.f122296a;
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public short m571j() {
        return this.f122303k;
    }

    public int m() {
        return this.f122313w;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_za.L("\u0017=\" 3&\"!5)\"'$h\r\t\u0017\u0001\u0012u"));
        sbInsert.append(this.f122308r);
        sbInsert.append(oms_e.L(")Jd\u001fq\u0002`\u0004q\u0003f\u000bq\u0005w#k\u000e`\u00128"));
        sbInsert.append((int) this.f122301h);
        sbInsert.append(oms_za.L("zh7;;\u001e3:%!9&%u"));
        sbInsert.append(this.f122299e);
        sbInsert.append(oms_e.L(")Jl\u0019P\u0019`\u0018@\u0004w\u0005i\u0006`\u000e8"));
        sbInsert.append(this.f122298c);
        sbInsert.append(oms_za.L("zh>)%\u001b3<\"!8/%u"));
        sbInsert.append(this.f122312v);
        sbInsert.append(oms_e.L("F%\u000bv\u0019`\u0018q\u0003j\u0004v\tm\u000fh\u000f8"));
        sbInsert.append(this.f122315y);
        sbInsert.append(oms_za.L("zh7=\" 3&\"!5)\"!9&\u0017$1u"));
        sbInsert.append((int) this.f122303k);
        sbInsert.append(oms_e.L(")Jd\u001fq\u0002`\u0004q\u0003f\u000bq\u0005w>|\u001a`\u00198"));
        sbInsert.append(this.f122310t);
        sbInsert.append(oms_za.L("dv=%-$\u001e3:?.?+7<?'8u"));
        sbInsert.append(this.f122297b);
        sbInsert.append(oms_e.L("F%\u0001`\u0013U\u0018j\u001e`\tq\u0003j\u00048"));
        sbInsert.append((int) this.f122314x);
        sbInsert.append(oms_za.L("zh;)\"+>-$\u0018$'\"-5<?'8u"));
        sbInsert.append((int) this.f122300f);
        sbInsert.append(oms_e.L(")Jd\u001eq\u000bf\u0002h\u000fk\u001em\u0003k\u001e8"));
        sbInsert.append(this.f122313w);
        sbInsert.append(oms_za.L("dv!%\u001b3+9&2\u000e7+\"'$\u00078$/u"));
        sbInsert.append(this.f122311u);
        sbInsert.append(oms_e.L(")Jl\u0019W\u0005d\u0007l\u0004b+p\u001em\u000fk\u001el\td\u001ej\u00188"));
        sbInsert.append(this.f122306o);
        sbInsert.append(oms_za.L("zh%=&89:\"-2\r.<3&%!9&\u001f,%u"));
        sbInsert.append(this.f122305m);
        sbInsert.append(oms_e.L("F%>F.l\u0019u\u0006d\u00138"));
        sbInsert.append((int) this.f122316z);
        sbInsert.append(oms_za.L("zh5'8<3&\"\u001c/83u"));
        sbInsert.append(this.f122296a);
        sbInsert.append(oms_e.L(")Jq\tU$B\u00198"));
        sbInsert.append(this.f122307q);
        sbInsert.append(oms_za.L("zh\"!\"$3u"));
        sbInsert.append(this.f122302i);
        sbInsert.append(oms_e.L("F%\u000e`\u0019f\u0018l\u001aq\u0003j\u00048"));
        sbInsert.append(this.f122304l);
        sbInsert.append(oms_za.L("dv!5'8u"));
        sbInsert.append(this.f122309s);
        sbInsert.append(oms_e.L("X"));
        return sbInsert.toString();
    }

    /* JADX INFO: renamed from: C, reason: collision with other method in class */
    public short m564C() {
        return this.f122314x;
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public short m565F() {
        return this.f122316z;
    }

    public void I(String str) {
        this.f122299e = str;
    }

    public void K(String str) {
        this.f122304l = str;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public short m568L() {
        return this.f122300f;
    }

    public void M(String str) {
        this.f122315y = str;
    }

    public void b(String str) {
        this.f122309s = str;
    }

    public void e(String str) {
        this.f122296a = str;
    }

    public String j() {
        return this.f122305m;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public String m573m() {
        return this.f122310t;
    }

    public void C(short s7) {
        this.f122300f = s7;
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public boolean m566F() {
        return this.f122298c;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public String m567L() {
        return this.f122302i;
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public boolean m572j() {
        return this.f122306o;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public short m574m() {
        return this.f122301h;
    }

    public void C(String str) {
        this.f122305m = str;
    }

    public void F(short s7) {
        this.f122316z = s7;
    }

    public int L() {
        return this.f122297b;
    }

    public void j(String str) {
        this.f122308r = str;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public boolean m575m() {
        return this.f122311u;
    }

    public void F(String str) {
        this.f122307q = str;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public boolean m570L() {
        return this.f122312v;
    }

    public void j(short s7) {
        this.f122301h = s7;
    }

    public void m(short s7) {
        this.f122314x = s7;
    }

    public void F(boolean z7) {
        this.f122298c = z7;
    }

    public void L(int i7) {
        this.f122313w = i7;
    }

    public void j(boolean z7) {
        this.f122306o = z7;
    }

    public void m(boolean z7) {
        this.f122311u = z7;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public void m569L(String str) {
        this.f122310t = str;
    }

    public void m(String str) {
        this.f122302i = str;
    }

    public void L(short s7) {
        this.f122303k = s7;
    }

    public void m(int i7) {
        this.f122297b = i7;
    }

    public void L(boolean z7) {
        this.f122312v = z7;
    }
}
