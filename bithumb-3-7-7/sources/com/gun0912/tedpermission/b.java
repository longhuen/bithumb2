package com.gun0912.tedpermission;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.f0;
import com.gun0912.tedpermission.b;
import com.gun0912.tedpermission.d;
import com.gun0912.tedpermission.provider.TedPermissionProvider;
import com.xshield.dc;
import l4.C7698a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T extends b> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f104544m = "PREFS_NAME_PERMISSION";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f104545n = "PREFS_IS_FIRST_REQUEST";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f104546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f104547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f104548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f104549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f104550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f104551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f104552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f104553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f104554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f104555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f104556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f104557l;

    public b() {
        Context context = TedPermissionProvider.f106181a;
        this.f104546a = context;
        this.f104554i = true;
        this.f104555j = context.getString(d.l.f105388E);
        this.f104556k = context.getString(d.l.f105389F);
        this.f104557l = -1;
    }

    private CharSequence b(@f0 int i7) {
        return this.f104546a.getText(i7);
    }

    protected void a() {
        if (this.f104547b == null) {
            throw new IllegalArgumentException(dc.m998(2051914871));
        }
        if (C7698a.a(this.f104548c)) {
            throw new IllegalArgumentException(dc.m990(1111979081));
        }
        if (Build.VERSION.SDK_INT < 23) {
            this.f104547b.a();
            return;
        }
        Intent intent = new Intent(this.f104546a, (Class<?>) TedPermissionActivity.class);
        intent.putExtra(dc.m990(1112779841), this.f104548c);
        intent.putExtra(dc.m985(-85935996), this.f104549d);
        intent.putExtra(dc.m996(-61753110), this.f104550e);
        intent.putExtra(dc.m990(1111977905), this.f104551f);
        intent.putExtra(dc.m986(1246860608), this.f104552g);
        intent.putExtra(dc.m996(-61751438), this.f104546a.getPackageName());
        intent.putExtra(dc.m997(-719798995), this.f104554i);
        intent.putExtra(dc.m990(1111976305), this.f104555j);
        intent.putExtra(dc.m998(2051908511), this.f104556k);
        intent.putExtra(dc.m991(-621481458), this.f104553h);
        intent.putExtra(dc.m991(-621481306), this.f104557l);
        intent.addFlags(R4.a.f7193d);
        intent.addFlags(262144);
        TedPermissionActivity.z1(this.f104546a, intent, this.f104547b);
        g.l(this.f104548c);
    }

    public T c(@f0 int i7) {
        return (T) d(b(i7));
    }

    public T d(CharSequence charSequence) {
        this.f104555j = charSequence;
        return this;
    }

    public T e(@f0 int i7) {
        return (T) f(b(i7));
    }

    public T f(CharSequence charSequence) {
        this.f104552g = charSequence;
        return this;
    }

    public T g(@f0 int i7) {
        return (T) h(b(i7));
    }

    public T h(CharSequence charSequence) {
        this.f104551f = charSequence;
        return this;
    }

    public T i(boolean z7) {
        this.f104554i = z7;
        return this;
    }

    public T j(@f0 int i7) {
        return (T) k(b(i7));
    }

    public T k(CharSequence charSequence) {
        this.f104553h = charSequence;
        return this;
    }

    public T l(c cVar) {
        this.f104547b = cVar;
        return this;
    }

    public T m(String... strArr) {
        this.f104548c = strArr;
        return this;
    }

    public T n(@f0 int i7) {
        return (T) o(b(i7));
    }

    public T o(CharSequence charSequence) {
        this.f104556k = charSequence;
        return this;
    }

    public T p(@f0 int i7) {
        return (T) q(b(i7));
    }

    public T q(CharSequence charSequence) {
        this.f104550e = charSequence;
        return this;
    }

    public T r(@f0 int i7) {
        return (T) s(b(i7));
    }

    public T s(CharSequence charSequence) {
        this.f104549d = charSequence;
        return this;
    }

    public T t(int i7) {
        this.f104557l = i7;
        return this;
    }
}
