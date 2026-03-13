package com.journeyapps.barcodescanner;

import androidx.annotation.NonNull;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class o implements Comparable<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f106406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f106407b;

    public o(int i7, int i8) {
        this.f106406a = i7;
        this.f106407b = i8;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull o oVar) {
        int i7 = this.f106407b * this.f106406a;
        int i8 = oVar.f106407b * oVar.f106406a;
        if (i8 < i7) {
            return 1;
        }
        return i8 > i7 ? -1 : 0;
    }

    public boolean b(o oVar) {
        return this.f106406a <= oVar.f106406a && this.f106407b <= oVar.f106407b;
    }

    public o c() {
        return new o(this.f106407b, this.f106406a);
    }

    public o d(int i7, int i8) {
        return new o((this.f106406a * i7) / i8, (this.f106407b * i7) / i8);
    }

    public o e(o oVar) {
        int i7 = this.f106406a;
        int i8 = oVar.f106407b;
        int i9 = i7 * i8;
        int i10 = oVar.f106406a;
        int i11 = this.f106407b;
        return i9 <= i10 * i11 ? new o(i10, (i11 * i10) / i7) : new o((i7 * i8) / i11, i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f106406a == oVar.f106406a && this.f106407b == oVar.f106407b;
    }

    public o f(o oVar) {
        int i7 = this.f106406a;
        int i8 = oVar.f106407b;
        int i9 = i7 * i8;
        int i10 = oVar.f106406a;
        int i11 = this.f106407b;
        return i9 >= i10 * i11 ? new o(i10, (i11 * i10) / i7) : new o((i7 * i8) / i11, i8);
    }

    public int hashCode() {
        return (this.f106406a * 31) + this.f106407b;
    }

    public String toString() {
        return this.f106406a + dc.m997(-720991755) + this.f106407b;
    }
}
