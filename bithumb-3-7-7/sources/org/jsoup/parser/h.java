package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.w;
import com.btckorea.bithumb.fcm.PushFirebaseMessagingService;
import com.google.firebase.messaging.Constants;
import com.raonsecure.oms.auth.o.oms_db;
import java.util.HashMap;
import java.util.Map;
import org.spongycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes6.dex */
public class h implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map<String, h> f151895j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String[] f151896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String[] f151897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f151898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f151899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f151900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String[] f151901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String[] f151902q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f151903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f151904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f151905c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f151906d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f151907e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f151908f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f151909g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f151910h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f151911i = false;

    static {
        String[] strArr = {"html", "head", PushFirebaseMessagingService.f62600n, "frameset", "script", "noscript", "style", "meta", PushFirebaseMessagingService.f62605s, "title", w.a.f12746K, "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", ErrorBundle.DETAIL_ENTRY, "menu", "plaintext", "template", "article", "main", "svg", "math", "center", "template", "dir", "applet", "marquee", "listing"};
        f151896k = strArr;
        f151897l = new String[]{"object", "base", "font", "tt", "i", oms_db.f122483v, "u", "big", "small", "em", "strong", "dfn", com.posicube.reader.d.f118734g, "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", Constants.ScionAnalytics.PARAM_LABEL, "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", ErrorBundle.SUMMARY_ENTRY, "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr"};
        f151898m = new String[]{"meta", PushFirebaseMessagingService.f62605s, "base", w.a.f12746K, "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        f151899n = new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
        f151900o = new String[]{"pre", "plaintext", "title", "textarea"};
        f151901p = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        f151902q = new String[]{"input", "keygen", "object", "select", "textarea"};
        for (String str : strArr) {
            n(new h(str));
        }
        for (String str2 : f151897l) {
            h hVar = new h(str2);
            hVar.f151905c = false;
            hVar.f151906d = false;
            n(hVar);
        }
        for (String str3 : f151898m) {
            h hVar2 = f151895j.get(str3);
            org.jsoup.helper.f.j(hVar2);
            hVar2.f151907e = true;
        }
        for (String str4 : f151899n) {
            h hVar3 = f151895j.get(str4);
            org.jsoup.helper.f.j(hVar3);
            hVar3.f151906d = false;
        }
        for (String str5 : f151900o) {
            h hVar4 = f151895j.get(str5);
            org.jsoup.helper.f.j(hVar4);
            hVar4.f151909g = true;
        }
        for (String str6 : f151901p) {
            h hVar5 = f151895j.get(str6);
            org.jsoup.helper.f.j(hVar5);
            hVar5.f151910h = true;
        }
        for (String str7 : f151902q) {
            h hVar6 = f151895j.get(str7);
            org.jsoup.helper.f.j(hVar6);
            hVar6.f151911i = true;
        }
    }

    private h(String str) {
        this.f151903a = str;
        this.f151904b = org.jsoup.internal.d.a(str);
    }

    public static boolean j(String str) {
        return f151895j.containsKey(str);
    }

    private static void n(h hVar) {
        f151895j.put(hVar.f151903a, hVar);
    }

    public static h p(String str) {
        return q(str, f.f151889d);
    }

    public static h q(String str, f fVar) {
        org.jsoup.helper.f.j(str);
        Map<String, h> map = f151895j;
        h hVar = map.get(str);
        if (hVar != null) {
            return hVar;
        }
        String strD = fVar.d(str);
        org.jsoup.helper.f.h(strD);
        String strA = org.jsoup.internal.d.a(strD);
        h hVar2 = map.get(strA);
        if (hVar2 == null) {
            h hVar3 = new h(strD);
            hVar3.f151905c = false;
            return hVar3;
        }
        if (!fVar.f() || strD.equals(strA)) {
            return hVar2;
        }
        h hVarClone = hVar2.clone();
        hVarClone.f151903a = strD;
        return hVarClone;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            return (h) super.clone();
        } catch (CloneNotSupportedException e7) {
            throw new RuntimeException(e7);
        }
    }

    public boolean b() {
        return this.f151906d;
    }

    public String c() {
        return this.f151903a;
    }

    public boolean d() {
        return this.f151905c;
    }

    public boolean e() {
        return this.f151907e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f151903a.equals(hVar.f151903a) && this.f151907e == hVar.f151907e && this.f151906d == hVar.f151906d && this.f151905c == hVar.f151905c && this.f151909g == hVar.f151909g && this.f151908f == hVar.f151908f && this.f151910h == hVar.f151910h && this.f151911i == hVar.f151911i;
    }

    public boolean f() {
        return this.f151910h;
    }

    public boolean g() {
        return this.f151911i;
    }

    public boolean h() {
        return !this.f151905c;
    }

    public int hashCode() {
        return (((((((((((((this.f151903a.hashCode() * 31) + (this.f151905c ? 1 : 0)) * 31) + (this.f151906d ? 1 : 0)) * 31) + (this.f151907e ? 1 : 0)) * 31) + (this.f151908f ? 1 : 0)) * 31) + (this.f151909g ? 1 : 0)) * 31) + (this.f151910h ? 1 : 0)) * 31) + (this.f151911i ? 1 : 0);
    }

    public boolean i() {
        return f151895j.containsKey(this.f151903a);
    }

    public boolean k() {
        return this.f151907e || this.f151908f;
    }

    public String l() {
        return this.f151904b;
    }

    public boolean m() {
        return this.f151909g;
    }

    h o() {
        this.f151908f = true;
        return this;
    }

    public String toString() {
        return this.f151903a;
    }
}
