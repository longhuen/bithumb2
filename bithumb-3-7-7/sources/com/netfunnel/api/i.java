package com.netfunnel.api;

import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class i implements Cloneable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static i f116534t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f116535a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f116536b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f116537c = dc.m998(2051090263);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f116538d = dc.m996(-61792230);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f116539e = 80;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f116540f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f116541g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f116542h = dc.m990(1112010905);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f116543i = dc.m996(-61978398);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f116544j = dc.m991(-621516306);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f116545k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f116546l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f116547m = 30;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f116548n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f116549o = 180;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f116550p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f116551q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f116552r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f116553s = 0;

    public static i c() {
        i iVar = f116534t;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i();
        f116534t = iVar2;
        return iVar2;
    }

    public void A(String str) {
        this.f116538d = str;
    }

    public void D(boolean z7) {
        this.f116548n = z7;
    }

    public void E(int i7) {
        this.f116547m = i7;
    }

    public void F(Integer num) {
        this.f116545k = num;
    }

    public void G(int i7) {
        this.f116550p = i7;
    }

    public void H(int i7) {
        this.f116549o = i7;
    }

    public void I(int i7) {
        this.f116539e = i7;
    }

    public void J(String str) {
        this.f116537c = str;
    }

    public void K(String str) {
        this.f116542h = str;
    }

    public void L(int i7) {
        this.f116541g = i7;
    }

    public void M(String str) {
        this.f116543i = str;
    }

    public void N(int i7) {
        this.f116540f = i7;
    }

    public void O(int i7) {
        this.f116553s = i7;
    }

    public void P(int i7) {
        this.f116552r = i7;
    }

    public void Q(int i7) {
        this.f116551q = i7;
    }

    public void R(String str) {
        if (str == null) {
            str = "";
        }
        this.f116546l = str.replaceAll(dc.m991(-621516778), "");
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i clone() {
        try {
            i iVar = (i) super.clone();
            iVar.v(this);
            return iVar;
        } catch (CloneNotSupportedException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public String b() {
        return this.f116544j;
    }

    public String d() {
        return this.f116538d;
    }

    public int e() {
        return this.f116547m;
    }

    public Integer f() {
        return this.f116545k;
    }

    public int g() {
        return this.f116550p;
    }

    public int h() {
        return this.f116549o;
    }

    public int i() {
        return this.f116539e;
    }

    public String j() {
        return this.f116537c;
    }

    public String k() {
        return this.f116542h;
    }

    public int l() {
        return this.f116541g;
    }

    public String m() {
        return this.f116543i;
    }

    public int n() {
        return this.f116540f;
    }

    public int o() {
        return this.f116553s;
    }

    public int p() {
        return this.f116552r;
    }

    public int q() {
        return this.f116551q;
    }

    public String r() {
        return this.f116546l;
    }

    public boolean s() {
        return this.f116535a;
    }

    public boolean t() {
        return this.f116536b;
    }

    public boolean u() {
        return this.f116548n;
    }

    public void v(i iVar) {
        x(iVar.s());
        z(iVar.t());
        J(iVar.j());
        A(iVar.d());
        I(iVar.i());
        K(iVar.k());
        M(iVar.m());
        w(iVar.b());
        F(iVar.f());
        R(iVar.r());
        E(iVar.e());
        N(iVar.n());
        L(iVar.l());
        D(iVar.u());
        H(iVar.h());
        G(iVar.g());
        Q(iVar.q());
        P(iVar.p());
        O(iVar.o());
    }

    public void w(String str) {
        this.f116544j = str;
    }

    public void x(boolean z7) {
        this.f116535a = z7;
    }

    public void z(boolean z7) {
        this.f116536b = z7;
    }
}
