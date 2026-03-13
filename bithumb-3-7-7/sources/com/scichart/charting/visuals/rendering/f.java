package com.scichart.charting.visuals.rendering;

import com.scichart.charting.visuals.axes.D;
import com.scichart.core.framework.AbstractC6828a;
import com.scichart.core.utility.p;
import com.scichart.core.utility.r;
import com.xshield.dc;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends AbstractC6828a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f125358a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f125359b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f125360c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f125361d = new CopyOnWriteArraySet();

    private String O(List list) {
        this.f125358a.setLength(0);
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            StringBuilder sb = this.f125358a;
            sb.append((String) list.get(i7));
            sb.append(dc.m985(-84042868));
        }
        return this.f125358a.toString();
    }

    private void e0() {
        Iterator it = this.f125361d.iterator();
        while (it.hasNext()) {
            ((D) it.next()).N();
        }
    }

    private void j0() {
        String strO = O(this.f125359b);
        if (!r.b(strO)) {
            p.b().d(dc.m998(2052027823), strO, new Object[0]);
        }
        String strO2 = O(this.f125360c);
        if (r.b(strO2)) {
            return;
        }
        p.b().c(dc.m991(-621403050), strO2, new Object[0]);
    }

    public void E(String str) {
        this.f125360c.add(str);
    }

    public void L(String str) {
        this.f125359b.add(str);
    }

    public final List<String> V() {
        return this.f125360c;
    }

    public final List<String> X() {
        return this.f125359b;
    }

    public final void b0(D d7) {
        if (d7 != null) {
            this.f125361d.add(d7);
        }
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        e0();
        j0();
    }
}
