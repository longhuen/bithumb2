package com.scichart.core.observable;

import com.scichart.core.framework.InterfaceC6830c;
import com.xshield.dc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class a<E> implements InterfaceC6830c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    EnumC0995a f125530c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f125528a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f125529b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f125531d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f125532e = -1;

    /* JADX INFO: renamed from: com.scichart.core.observable.a$a, reason: collision with other inner class name */
    public enum EnumC0995a {
        Add,
        Remove,
        Replace,
        Reset
    }

    public final EnumC0995a a() {
        return this.f125530c;
    }

    public final int b() {
        return this.f125532e;
    }

    public final List<E> c() {
        return this.f125529b;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f125528a.clear();
        this.f125529b.clear();
        this.f125530c = null;
        this.f125532e = -1;
        this.f125531d = -1;
    }

    public final int d() {
        return this.f125531d;
    }

    public final List<E> e() {
        return this.f125528a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f125531d == aVar.f125531d && this.f125532e == aVar.f125532e && this.f125528a.equals(aVar.f125528a) && this.f125529b.equals(aVar.f125529b) && this.f125530c == aVar.f125530c;
    }

    public int hashCode() {
        return (((((((this.f125528a.hashCode() * 31) + this.f125529b.hashCode()) * 31) + this.f125530c.hashCode()) * 31) + this.f125531d) * 31) + this.f125532e;
    }

    public String toString() {
        return dc.m985(-85740972) + this.f125528a + dc.m986(1246926880) + this.f125529b + dc.m991(-621282090) + this.f125530c + dc.m997(-719604755) + this.f125531d + dc.m997(-719604923) + this.f125532e + '}';
    }
}
