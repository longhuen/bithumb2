package org.apache.commons.lang3.text;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final char f151165f = '$';

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f151166g = g.m("${");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f151167h = g.m("}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char f151168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f151169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f151170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f<?> f151171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f151172e;

    public h() {
        this((f<?>) null, f151166g, f151167h, '$');
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int H(org.apache.commons.lang3.text.e r22, int r23, int r24, java.util.List<java.lang.String> r25) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.text.h.H(org.apache.commons.lang3.text.e, int, int, java.util.List):int");
    }

    private void a(String str, List<String> list) {
        if (list.contains(str)) {
            e eVar = new e(256);
            eVar.i("Infinite loop in property interpolation of ");
            eVar.i(list.remove(0));
            eVar.i(": ");
            eVar.H(list, "->");
            throw new IllegalStateException(eVar.toString());
        }
    }

    public static <V> String h(Object obj, Map<String, V> map) {
        return new h(map).g(obj);
    }

    public static <V> String i(Object obj, Map<String, V> map, String str, String str2) {
        return new h(map, str, str2).g(obj);
    }

    public static String j(Object obj, Properties properties) {
        if (properties == null) {
            return obj.toString();
        }
        HashMap map = new HashMap();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String str = (String) enumerationPropertyNames.nextElement();
            map.put(str, properties.getProperty(str));
        }
        return h(obj, map);
    }

    public static String w(Object obj) {
        return new h(f.d()).g(obj);
    }

    public h A(char c7) {
        return C(g.a(c7));
    }

    public h B(String str) {
        if (str != null) {
            return C(g.m(str));
        }
        throw new IllegalArgumentException("Variable prefix must not be null!");
    }

    public h C(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Variable prefix matcher must not be null!");
        }
        this.f151169b = gVar;
        return this;
    }

    public void D(f<?> fVar) {
        this.f151171d = fVar;
    }

    public h E(char c7) {
        return G(g.a(c7));
    }

    public h F(String str) {
        if (str != null) {
            return G(g.m(str));
        }
        throw new IllegalArgumentException("Variable suffix must not be null!");
    }

    public h G(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Variable suffix matcher must not be null!");
        }
        this.f151170c = gVar;
        return this;
    }

    protected boolean I(e eVar, int i7, int i8) {
        return H(eVar, i7, i8, null) > 0;
    }

    public char b() {
        return this.f151168a;
    }

    public g c() {
        return this.f151169b;
    }

    public f<?> d() {
        return this.f151171d;
    }

    public g e() {
        return this.f151170c;
    }

    public boolean f() {
        return this.f151172e;
    }

    public String g(Object obj) {
        if (obj == null) {
            return null;
        }
        e eVarH = new e().h(obj);
        I(eVarH, 0, eVarH.length());
        return eVarH.toString();
    }

    public String k(String str) {
        if (str == null) {
            return null;
        }
        e eVar = new e(str);
        return !I(eVar, 0, str.length()) ? str : eVar.toString();
    }

    public String l(String str, int i7, int i8) {
        if (str == null) {
            return null;
        }
        e eVarJ = new e(i8).j(str, i7, i8);
        return !I(eVarJ, 0, i8) ? str.substring(i7, i8 + i7) : eVarJ.toString();
    }

    public String m(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return null;
        }
        e eVarK = new e(stringBuffer.length()).k(stringBuffer);
        I(eVarK, 0, eVarK.length());
        return eVarK.toString();
    }

    public String n(StringBuffer stringBuffer, int i7, int i8) {
        if (stringBuffer == null) {
            return null;
        }
        e eVarL = new e(i8).l(stringBuffer, i7, i8);
        I(eVarL, 0, i8);
        return eVarL.toString();
    }

    public String o(e eVar) {
        if (eVar == null) {
            return null;
        }
        e eVarM = new e(eVar.length()).m(eVar);
        I(eVarM, 0, eVarM.length());
        return eVarM.toString();
    }

    public String p(e eVar, int i7, int i8) {
        if (eVar == null) {
            return null;
        }
        e eVarN = new e(i8).n(eVar, i7, i8);
        I(eVarN, 0, i8);
        return eVarN.toString();
    }

    public String q(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        e eVarP = new e(cArr.length).p(cArr);
        I(eVarP, 0, cArr.length);
        return eVarP.toString();
    }

    public String r(char[] cArr, int i7, int i8) {
        if (cArr == null) {
            return null;
        }
        e eVarQ = new e(i8).q(cArr, i7, i8);
        I(eVarQ, 0, i8);
        return eVarQ.toString();
    }

    public boolean s(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return false;
        }
        return t(stringBuffer, 0, stringBuffer.length());
    }

    public boolean t(StringBuffer stringBuffer, int i7, int i8) {
        if (stringBuffer == null) {
            return false;
        }
        e eVarL = new e(i8).l(stringBuffer, i7, i8);
        if (!I(eVarL, 0, i8)) {
            return false;
        }
        stringBuffer.replace(i7, i8 + i7, eVarL.toString());
        return true;
    }

    public boolean u(e eVar) {
        if (eVar == null) {
            return false;
        }
        return I(eVar, 0, eVar.length());
    }

    public boolean v(e eVar, int i7, int i8) {
        if (eVar == null) {
            return false;
        }
        return I(eVar, i7, i8);
    }

    protected String x(String str, e eVar, int i7, int i8) {
        f<?> fVarD = d();
        if (fVarD == null) {
            return null;
        }
        return fVarD.a(str);
    }

    public void y(boolean z7) {
        this.f151172e = z7;
    }

    public void z(char c7) {
        this.f151168a = c7;
    }

    public <V> h(Map<String, V> map) {
        this((f<?>) f.b(map), f151166g, f151167h, '$');
    }

    public <V> h(Map<String, V> map, String str, String str2) {
        this((f<?>) f.b(map), str, str2, '$');
    }

    public <V> h(Map<String, V> map, String str, String str2, char c7) {
        this((f<?>) f.b(map), str, str2, c7);
    }

    public h(f<?> fVar) {
        this(fVar, f151166g, f151167h, '$');
    }

    public h(f<?> fVar, String str, String str2, char c7) {
        D(fVar);
        B(str);
        F(str2);
        z(c7);
    }

    public h(f<?> fVar, g gVar, g gVar2, char c7) {
        D(fVar);
        C(gVar);
        G(gVar2);
        z(c7);
    }
}
