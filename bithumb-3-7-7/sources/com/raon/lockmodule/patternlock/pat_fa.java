package com.raon.lockmodule.patternlock;

import com.raon.lockmodule.api.PatternManager;
import com.raon.lockmodule.core.pat_ha;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public final class pat_fa {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f121989i = 14;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final int f121990o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f121991q;

    private /* synthetic */ pat_fa(int i7, int i8) {
        this.f121990o = i7;
        this.f121991q = i8;
    }

    public int H() {
        return this.f121991q;
    }

    public int M() {
        return this.f121990o;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, PatternManager.H(dc.m991(-621354242)));
        sbInsert.append(this.f121990o);
        sbInsert.append(pat_ha.M(dc.m986(1247000952)));
        sbInsert.append(this.f121991q);
        sbInsert.append(PatternManager.H(dc.m991(-621613842)));
        return sbInsert.toString();
    }

    public static pat_fa H(int i7, int i8) {
        return new pat_fa(i7, i8);
    }

    /* JADX INFO: renamed from: H, reason: collision with other method in class */
    public char[] m485H() {
        return new char[]{'(', 'r', 'o', 'w', '=', (char) (this.f121990o + 48), ',', 'c', 'l', 'm', 'n', '=', (char) (this.f121991q + 48), ')'};
    }
}
