package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.n;

/* JADX INFO: loaded from: classes6.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e[] f151484d;

    public b(Class cls, boolean z7, e[] eVarArr) {
        super(cls, null, z7);
        this.f151484d = eVarArr;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public synchronized n[] a() {
        n[] nVarArr;
        int length = this.f151484d.length;
        nVarArr = new n[length];
        for (int i7 = 0; i7 < length; i7++) {
            e eVar = this.f151484d[i7];
            nVarArr[i7] = g(eVar.f151485a, eVar.f151487c, eVar.f151486b, eVar.f151488d, eVar.f151489e);
        }
        return nVarArr;
    }
}
