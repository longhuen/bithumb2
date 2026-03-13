package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.o;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f106311e = "h";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o f106312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f106313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f106314c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f106315d = new i();

    public h(int i7) {
        this.f106313b = i7;
    }

    public o a(List<o> list, boolean z7) {
        return this.f106315d.b(list, b(z7));
    }

    public o b(boolean z7) {
        o oVar = this.f106312a;
        if (oVar == null) {
            return null;
        }
        return z7 ? oVar.c() : oVar;
    }

    public m c() {
        return this.f106315d;
    }

    public int d() {
        return this.f106313b;
    }

    public o e() {
        return this.f106312a;
    }

    public Rect f(o oVar) {
        return this.f106315d.d(oVar, this.f106312a);
    }

    public void g(m mVar) {
        this.f106315d = mVar;
    }

    public h(int i7, o oVar) {
        this.f106313b = i7;
        this.f106312a = oVar;
    }
}
