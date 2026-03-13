package com.raonsecure.oms.asm.o;

import com.btckorea.bithumb.native_.domain.model.orderbook.format.option.FormatStringOption;
import com.raonsecure.oms.asm.context.FailAuthContext;
import com.raonsecure.oms.asm.n.oms_el;

/* JADX INFO: loaded from: classes5.dex */
public class oms_og {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f122289c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f122290f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f122291o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f122292s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f122293u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f122294v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f122295x;

    public String C() {
        return this.f122290f;
    }

    public String F() {
        return this.f122292s;
    }

    public long L() {
        return this.f122293u;
    }

    public String M() {
        return this.f122291o;
    }

    public String j() {
        return this.f122295x;
    }

    public String m() {
        return this.f122294v;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, FailAuthContext.L("I#|/h2~4R(});\u001dZ\u0007R\u0002&"));
        sbInsert.append(this.f122290f);
        sbInsert.append(oms_el.m550L("Tg\u001b&\u0014+\u001d51#E"));
        sbInsert.append(this.f122294v);
        sbInsert.append(FailAuthContext.L("j;6~4h)u'R\"&"));
        sbInsert.append(this.f122289c);
        sbInsert.append(oms_el.m550L("kX&\b71#E"));
        sbInsert.append(this.f122292s);
        sbInsert.append(FailAuthContext.L("j;-~?S'u\"w#&"));
        sbInsert.append(this.f122295x);
        sbInsert.append(oms_el.m550L("kX,\u001d>1#E"));
        sbInsert.append(this.f122291o);
        sbInsert.append(FailAuthContext.L("7fx3i4~(o\u0012r+~\u0015o'v6&"));
        sbInsert.append(this.f122293u);
        sbInsert.append(oms_el.m550L(FormatStringOption.SIGN_PERCENTAGE));
        return sbInsert.toString();
    }

    public void C(String str) {
        this.f122292s = str;
    }

    public void F(String str) {
        this.f122289c = str;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public String m563L() {
        return this.f122289c;
    }

    public void M(String str) {
        this.f122290f = str;
    }

    public void j(String str) {
        this.f122294v = str;
    }

    public void m(String str) {
        this.f122291o = str;
    }

    public void L(long j7) {
        this.f122293u = j7;
    }

    public void L(String str) {
        this.f122295x = str;
    }
}
