package com.scichart.charting.visuals.annotations;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.scichart.core.framework.InterfaceC6830c;
import com.xshield.dc;

/* JADX INFO: renamed from: com.scichart.charting.visuals.annotations.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C6713d implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f124393a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f124394b = new PointF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f124395c = new Point();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f124396d = new Rect();

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f124393a.set(Float.NaN, Float.NaN);
        this.f124394b.set(Float.NaN, Float.NaN);
        this.f124395c.set(0, 0);
        this.f124396d.setEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6713d.class != obj.getClass()) {
            return false;
        }
        C6713d c6713d = (C6713d) obj;
        return this.f124393a.equals(c6713d.f124393a) && this.f124394b.equals(c6713d.f124394b) && this.f124395c.equals(c6713d.f124395c) && this.f124396d.equals(c6713d.f124396d);
    }

    public int hashCode() {
        return (((((this.f124393a.hashCode() * 31) + this.f124394b.hashCode()) * 31) + this.f124395c.hashCode()) * 31) + this.f124396d.hashCode();
    }

    public String toString() {
        return dc.m985(-85840676) + this.f124393a + dc.m992(-876490845) + this.f124394b + dc.m998(2052010551) + this.f124395c + dc.m996(-61664334) + this.f124396d + '}';
    }
}
