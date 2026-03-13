package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f93775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f93776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f93777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f93778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f93779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f93780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f93781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f93782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f93783m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f93785o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f93786p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f93787q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f93788r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f93771a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f93772b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f93773c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f93774d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List<Integer> f93784n = new ArrayList();

    f() {
    }

    public int a() {
        return this.f93777g;
    }

    public int b() {
        return this.f93785o;
    }

    public int c() {
        return this.f93778h;
    }

    public int d() {
        return this.f93778h - this.f93779i;
    }

    public int e() {
        return this.f93775e;
    }

    public float f() {
        return this.f93780j;
    }

    public float g() {
        return this.f93781k;
    }

    void h(View view, int leftDecoration, int topDecoration, int rightDecoration, int bottomDecoration) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f93771a = Math.min(this.f93771a, (view.getLeft() - flexItem.E0()) - leftDecoration);
        this.f93772b = Math.min(this.f93772b, (view.getTop() - flexItem.Y()) - topDecoration);
        this.f93773c = Math.max(this.f93773c, view.getRight() + flexItem.L0() + rightDecoration);
        this.f93774d = Math.max(this.f93774d, view.getBottom() + flexItem.C0() + bottomDecoration);
    }
}
