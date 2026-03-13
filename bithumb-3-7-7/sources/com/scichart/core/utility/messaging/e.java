package com.scichart.core.utility.messaging;

import com.scichart.core.utility.p;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String f125583b = "LoggedMessage";

    protected e(Object obj) {
        super(obj);
        p.b().f(f125583b, dc.m986(1246925200), getClass().getName(), obj.getClass().getName());
    }
}
