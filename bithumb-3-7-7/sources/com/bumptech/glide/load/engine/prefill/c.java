package com.bumptech.glide.load.engine.prefill;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<d, Integer> f92084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f92085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92087d;

    public c(Map<d, Integer> map) {
        this.f92084a = map;
        this.f92085b = new ArrayList(map.keySet());
        Iterator<Integer> it = map.values().iterator();
        while (it.hasNext()) {
            this.f92086c += it.next().intValue();
        }
    }

    public int a() {
        return this.f92086c;
    }

    public boolean b() {
        return this.f92086c == 0;
    }

    public d c() {
        d dVar = this.f92085b.get(this.f92087d);
        Integer num = this.f92084a.get(dVar);
        if (num.intValue() == 1) {
            this.f92084a.remove(dVar);
            this.f92085b.remove(this.f92087d);
        } else {
            this.f92084a.put(dVar, Integer.valueOf(num.intValue() - 1));
        }
        this.f92086c--;
        this.f92087d = this.f92085b.isEmpty() ? 0 : (this.f92087d + 1) % this.f92085b.size();
        return dVar;
    }
}
