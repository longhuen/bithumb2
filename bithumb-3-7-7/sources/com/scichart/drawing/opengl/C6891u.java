package com.scichart.drawing.opengl;

import android.graphics.Rect;
import android.graphics.Typeface;
import com.scichart.drawing.common.InterfaceC6870l;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6891u implements InterfaceC6870l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f125966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f125967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C6883l f125968c;

    public C6891u(C6883l c6883l, float f7) {
        this.f125966a = f7;
        this.f125968c = c6883l;
        this.f125967b = c6883l.L(f7);
    }

    @Override // com.scichart.drawing.common.InterfaceC6870l
    public Typeface M1() {
        return this.f125968c.f125947c;
    }

    @Override // com.scichart.drawing.common.InterfaceC6870l
    public void a2(String str, Rect rect) {
        this.f125968c.O(str, this.f125967b, rect);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6891u.class != obj.getClass()) {
            return false;
        }
        C6891u c6891u = (C6891u) obj;
        return Float.compare(c6891u.f125967b, this.f125967b) == 0 && this.f125968c.equals(c6891u.f125968c);
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        this.f125968c.h();
    }

    public int hashCode() {
        float f7 = this.f125967b;
        return ((f7 != 0.0f ? Float.floatToIntBits(f7) : 0) * 31) + this.f125968c.hashCode();
    }

    @Override // com.scichart.drawing.common.InterfaceC6870l
    public float kc() {
        return this.f125966a;
    }
}
