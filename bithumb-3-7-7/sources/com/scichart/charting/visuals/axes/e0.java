package com.scichart.charting.visuals.axes;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.scichart.core.framework.InterfaceC6830c;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class e0 implements InterfaceC6830c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final J4.a f124583c = new J4.a(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C6747m f124584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StaticLayout f124585b;

    class a implements H4.c<e0> {
        a() {
        }

        @Override // H4.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e0 a() {
            return new e0(null);
        }
    }

    /* synthetic */ e0(a aVar) {
        this();
    }

    public static e0 k(CharSequence charSequence, TextPaint textPaint, C6747m c6747m) {
        e0 e0Var = (e0) f124583c.a();
        e0Var.f124585b = new StaticLayout(charSequence, textPaint, (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)), c6747m.f124616b, 1.0f, 0.0f, false);
        e0Var.f124584a = c6747m;
        return e0Var;
    }

    public static void l(e0 e0Var) {
        f124583c.d(e0Var);
    }

    public static void n(List list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            l((e0) list.get(i7));
        }
        list.clear();
    }

    public final int a() {
        return this.f124584a.f124615a;
    }

    public final float b() {
        return this.f124585b.getHeight();
    }

    public final int c() {
        return this.f124584a.f124620f;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f124585b = null;
        this.f124584a = null;
    }

    public final int d() {
        return this.f124584a.f124617c;
    }

    public final int e() {
        return this.f124584a.f124619e;
    }

    public final int f() {
        return this.f124584a.f124618d;
    }

    public final float g() {
        return this.f124584a.f124618d + b() + this.f124584a.f124620f;
    }

    public final float h() {
        return this.f124584a.f124617c + j() + this.f124584a.f124619e;
    }

    public final StaticLayout i() {
        return this.f124585b;
    }

    public final float j() {
        return this.f124585b.getWidth();
    }

    private e0() {
    }
}
