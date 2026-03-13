package com.netfunnel.api.http;

import com.netfunnel.api.i;
import com.xshield.dc;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f116529a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f116530b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f116531c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f116532d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f116533e = "";

    public c() {
    }

    public static c h(i iVar) {
        return i(iVar.j(), iVar.d(), iVar.i(), iVar.k());
    }

    public static c i(String str, String str2, int i7, String str3) {
        c cVar = new c();
        cVar.m(str);
        cVar.j(str2);
        cVar.l(i7);
        cVar.k(str3);
        return cVar;
    }

    public void a() {
        this.f116529a = "";
        this.f116530b = "";
        this.f116531c = -1;
        this.f116532d = "";
        this.f116533e = "";
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c clone() {
        try {
            c cVar = (c) super.clone();
            cVar.m(this.f116529a);
            cVar.j(this.f116530b);
            cVar.l(this.f116531c);
            cVar.k(this.f116532d);
            cVar.n(this.f116533e);
            return cVar;
        } catch (CloneNotSupportedException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public String c() {
        return this.f116530b;
    }

    public String d() {
        return this.f116532d;
    }

    public int e() {
        return this.f116531c;
    }

    public String f() {
        return this.f116529a;
    }

    public String g() {
        return this.f116533e;
    }

    public void j(String str) {
        this.f116530b = str;
    }

    public void k(String str) {
        this.f116532d = str;
    }

    public void l(int i7) {
        this.f116531c = i7;
    }

    public void m(String str) {
        this.f116529a = str;
    }

    public void n(String str) {
        this.f116533e = str;
    }

    public String toString() {
        String str = new String();
        String str2 = this.f116529a;
        if (str2 != null && str2.length() > 0) {
            str = str + this.f116529a + dc.m997(-719838691);
        }
        String str3 = this.f116530b;
        if (str3 != null && str3.length() > 0) {
            str = str + this.f116530b;
        }
        if (this.f116531c > 0) {
            boolean zEquals = this.f116529a.equals(dc.m998(2051090263));
            String strM990 = dc.m990(1113086457);
            if (zEquals) {
                if (this.f116531c != 80) {
                    str = str + strM990 + this.f116531c;
                }
            } else if (!this.f116529a.equals("https")) {
                str = str + strM990 + this.f116531c;
            } else if (this.f116531c != 443) {
                str = str + strM990 + this.f116531c;
            }
        }
        String str4 = str + dc.m996(-62536662);
        String str5 = this.f116532d;
        if (str5 != null && str5.length() > 0) {
            str4 = str4 + this.f116532d;
        }
        String str6 = this.f116533e;
        if (str6 == null || str6.length() <= 0) {
            return str4;
        }
        return str4 + dc.m998(2051588391) + this.f116533e;
    }

    public c(String str) throws MalformedURLException {
        URL url = new URL(str);
        m(url.getProtocol());
        j(url.getHost());
        k(url.getPath());
        n(url.getQuery());
        l(url.getPort());
    }
}
