package com.softsecurity.transkey;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: com.softsecurity.transkey.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6918w extends C6917v {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f127335n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f127336o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f127337p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f127338q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f127339r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f127340s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f127341t = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f127342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f127343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f127344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LayoutInflater f127345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private LinearLayout f127346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewGroup f127347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f127348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImageView f127349m;

    public C6918w(Context context) {
        super(context);
        this.f127343g = context;
        this.f127345i = (LayoutInflater) context.getSystemService(com.softsecurity.transkey.pattern.zhanghai.f.e("\u0019\u0013\f\u001d\u0000\u0006*\u001b\u001b\u0014\u0019\u0013\u0001\u0017\u0007"));
        p(context.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("\u001fJ\nV\u0018S\u000eA4H\u0004H\u001eH"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u001e\u0014\u000b\u001a\u0007\u0001"), context.getPackageName()));
        this.f127348l = 5;
    }

    private /* synthetic */ void k(int i7, int i8) {
        int identifier = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("L\u0019Y\u0005K\u0000]\u0012g\nJ\u0019W\u001cg\u001eH"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u001b\u0011"), this.f127343g.getPackageName());
        ImageView imageView = i7 == identifier ? this.f127349m : this.f127344h;
        ImageView imageView2 = i7 == identifier ? this.f127344h : this.f127349m;
        int measuredWidth = this.f127349m.getMeasuredWidth();
        imageView.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) imageView.getLayoutParams()).leftMargin = i8 - (measuredWidth / 2);
        imageView2.setVisibility(4);
    }

    private /* synthetic */ void l(int i7, int i8, boolean z7) {
        int measuredWidth = i8 - (this.f127349m.getMeasuredWidth() / 2);
        int i9 = this.f127348l;
        if (i9 == 1) {
            int identifier = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001bm\u001bu\u000eV\u001e\u0016']\rL"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            int identifier2 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001b|\u0004O\u0005u\u000eV\u001e\u0016']\rL"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            PopupWindow popupWindow = this.f127330a;
            if (!z7) {
                identifier = identifier2;
            }
            popupWindow.setAnimationStyle(identifier);
            return;
        }
        if (i9 == 2) {
            int identifier3 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("?J\nV\u0018s\u000eA*V\u0002U\nL\u0002W\u0005KEh\u0004H>H&]\u0005MEj\u0002_\u0003L"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            int identifier4 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("?J\nV\u0018s\u000eA*V\u0002U\nL\u0002W\u0005KEh\u0004H/W\u001cV&]\u0005MEj\u0002_\u0003L"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            PopupWindow popupWindow2 = this.f127330a;
            if (!z7) {
                identifier3 = identifier4;
            }
            popupWindow2.setAnimationStyle(identifier3);
            return;
        }
        if (i9 == 3) {
            int identifier5 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001bm\u001bu\u000eV\u001e\u0016(]\u0005L\u000eJ"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            int identifier6 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001b|\u0004O\u0005u\u000eV\u001e\u0016(]\u0005L\u000eJ"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            PopupWindow popupWindow3 = this.f127330a;
            if (!z7) {
                identifier5 = identifier6;
            }
            popupWindow3.setAnimationStyle(identifier5);
            return;
        }
        if (i9 == 4) {
            int identifier7 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("?J\nV\u0018s\u000eA*V\u0002U\nL\u0002W\u0005KEh\u0004H>H&]\u0005MEj\u000e^\u0007]\bL"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            int identifier8 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("?J\nV\u0018s\u000eA*V\u0002U\nL\u0002W\u0005KEh\u0004H/W\u001cV&]\u0005MEj\u000e^\u0007]\bL"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            PopupWindow popupWindow4 = this.f127330a;
            if (!z7) {
                identifier7 = identifier8;
            }
            popupWindow4.setAnimationStyle(identifier7);
            return;
        }
        if (i9 != 5) {
            return;
        }
        int i10 = i7 / 4;
        if (measuredWidth <= i10) {
            int identifier9 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001bm\u001bu\u000eV\u001e\u0016']\rL"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            int identifier10 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001b|\u0004O\u0005u\u000eV\u001e\u0016']\rL"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            PopupWindow popupWindow5 = this.f127330a;
            if (!z7) {
                identifier9 = identifier10;
            }
            popupWindow5.setAnimationStyle(identifier9);
            return;
        }
        if (measuredWidth <= i10 || measuredWidth >= i10 * 3) {
            int identifier11 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("?J\nV\u0018s\u000eA*V\u0002U\nL\u0002W\u0005KEh\u0004H>H&]\u0005MEj\u0002_\u0003L"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            int identifier12 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("?J\nV\u0018s\u000eA*V\u0002U\nL\u0002W\u0005KEh\u0004H/W\u001cV&]\u0005MEj\u0002_\u0003L"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
            PopupWindow popupWindow6 = this.f127330a;
            if (!z7) {
                identifier11 = identifier12;
            }
            popupWindow6.setAnimationStyle(identifier11);
            return;
        }
        int identifier13 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001bm\u001bu\u000eV\u001e\u0016(]\u0005L\u000eJ"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
        int identifier14 = this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("l\u0019Y\u0005K ]\u0012y\u0005Q\u0006Y\u001fQ\u0004V\u0018\u0016;W\u001b|\u0004O\u0005u\u000eV\u001e\u0016(]\u0005L\u000eJ"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u0006\u0006\f\u001e\u0010"), this.f127343g.getPackageName());
        PopupWindow popupWindow7 = this.f127330a;
        if (!z7) {
            identifier13 = identifier14;
        }
        popupWindow7.setAnimationStyle(identifier13);
    }

    public void i(View view) {
        this.f127347k.addView(view);
    }

    public View j() {
        return this.f127342f;
    }

    public boolean m() {
        return this.f127330a.isShowing();
    }

    public void n() {
        this.f127347k.removeAllViews();
    }

    public void o(int i7) {
        this.f127348l = i7;
    }

    public void p(int i7) {
        this.f127342f = (ViewGroup) this.f127345i.inflate(i7, (ViewGroup) null);
        this.f127347k = (ViewGroup) this.f127342f.findViewById(this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("L\u0019Y\u0005K\u0000]\u0012g\u001fJ\n[\u0000K"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u001b\u0011"), this.f127343g.getPackageName()));
        this.f127344h = (ImageView) this.f127342f.findViewById(this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("L\u0019Y\u0005K\u0000]\u0012g\nJ\u0019W\u001cg\u000fW\u001cV"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u001b\u0011"), this.f127343g.getPackageName()));
        this.f127349m = (ImageView) this.f127342f.findViewById(this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("L\u0019Y\u0005K\u0000]\u0012g\nJ\u0019W\u001cg\u001eH"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u001b\u0011"), this.f127343g.getPackageName()));
        this.f127346j = (LinearLayout) this.f127342f.findViewById(this.f127343g.getResources().getIdentifier(com.softsecurity.transkey.pattern.zhanghai.g.a("\u001fJ\nV\u0018S\u000eA4[\u0004V\u001fY\u0002V\u000eJ"), com.softsecurity.transkey.pattern.zhanghai.f.e("\u001b\u0011"), this.f127343g.getPackageName()));
        g(this.f127342f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q(android.view.View r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softsecurity.transkey.C6918w.q(android.view.View, int, int):void");
    }
}
