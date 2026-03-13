package com.netfunnel.api;

import com.btckorea.bithumb.native_.utils.C5349k;

/* JADX INFO: loaded from: classes4.dex */
public class k implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f118056a = b.None;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f118057b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f118058c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f118059d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f118060e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f118061f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f118062g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f118063h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f118064i = 0;

    public static k a(String str) throws CodeException {
        int iIndexOf = str.indexOf(":");
        if (iIndexOf < 0) {
            throw new CodeException(b.ErrorData);
        }
        k kVar = new k();
        try {
            kVar.n(b.a(Integer.parseInt(str.substring(0, iIndexOf))));
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length >= 2) {
                    if (strArrSplit[0].equals(C5349k.f87630v)) {
                        kVar.p(strArrSplit[1]);
                    } else if (strArrSplit[0].equals("utime")) {
                        kVar.u(Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("ip")) {
                        kVar.o(strArrSplit[1]);
                    } else if (strArrSplit[0].equals("port")) {
                        kVar.r(Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("ttl")) {
                        kVar.t(Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("tps")) {
                        kVar.s(Float.parseFloat(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("nwait")) {
                        kVar.v(Integer.parseInt(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("nnext")) {
                        kVar.q(Integer.parseInt(strArrSplit[1]));
                    }
                }
            }
            return kVar;
        } catch (Exception e7) {
            throw new CodeException(b.ErrorData, e7.getMessage());
        }
    }

    public void b() {
        this.f118056a = b.None;
        this.f118057b = "";
        this.f118058c = 0;
        this.f118059d = "";
        this.f118060e = 0;
        this.f118061f = 0;
        this.f118062g = 0.0f;
        this.f118063h = 0;
        this.f118064i = 0;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public k clone() {
        try {
            k kVar = (k) super.clone();
            kVar.n(this.f118056a);
            kVar.u(this.f118058c);
            kVar.p(this.f118057b);
            kVar.o(this.f118059d);
            kVar.r(this.f118060e);
            kVar.t(this.f118061f);
            kVar.s(this.f118062g);
            kVar.v(this.f118063h);
            kVar.q(this.f118064i);
            return kVar;
        } catch (CloneNotSupportedException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public b d() {
        return this.f118056a;
    }

    public String e() {
        return this.f118059d;
    }

    public String f() {
        return this.f118057b;
    }

    public int g() {
        return this.f118064i;
    }

    public int h() {
        return this.f118060e;
    }

    public float i() {
        return this.f118062g;
    }

    public int j() {
        return this.f118061f;
    }

    public int k(int i7, int i8) {
        int i9 = this.f118061f;
        if (i7 <= 0 || i9 <= i7) {
            i7 = i9;
        }
        return i7 < i8 ? i8 : i7;
    }

    public int l() {
        return this.f118058c;
    }

    public int m() {
        return this.f118063h;
    }

    public void n(b bVar) {
        this.f118056a = bVar;
    }

    public void o(String str) {
        this.f118059d = str;
    }

    public void p(String str) {
        this.f118057b = str;
    }

    public void q(int i7) {
        this.f118064i = i7;
    }

    public void r(int i7) {
        this.f118060e = i7;
    }

    public void s(float f7) {
        this.f118062g = f7;
    }

    public void t(int i7) {
        this.f118061f = i7;
    }

    public void u(int i7) {
        this.f118058c = i7;
    }

    public void v(int i7) {
        this.f118063h = i7;
    }
}
