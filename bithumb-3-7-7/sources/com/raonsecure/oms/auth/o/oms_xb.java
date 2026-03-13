package com.raonsecure.oms.auth.o;

import com.raonsecure.oms.asm.o.oms_qn;
import com.raonsecure.oms.asm.o.oms_tl;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class oms_xb {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f122574f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f122575o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f122576s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f122577u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f122578v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f122579x;

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m730L() {
        return this.f122577u;
    }

    public byte[] j() {
        return this.f122576s;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public byte[] m731m() {
        return this.f122575o;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_qn.L("4.\u0001364\u001b=\u001c<U\u0000\u0014:\u001c?H"));
        sbInsert.append(Arrays.toString(this.f122577u));
        sbInsert.append(oms_tl.L("(rq!a R7v;b+9"));
        sbInsert.append(this.f122579x);
        sbInsert.append(oms_qn.L("wU/\u001a0\u0010592\u0013>!2\u0018>H"));
        sbInsert.append(this.f122574f);
        sbInsert.append(oms_tl.L("(rt3w!G=`79"));
        sbInsert.append(Arrays.toString(this.f122575o));
        sbInsert.append(oms_qn.L("wU/\u001a0\u001056)\u0010:\u00012\u001a5!2\u0018>H"));
        sbInsert.append(this.f122578v);
        sbInsert.append(oms_tl.L("(rp=o7j\u0004e>q79"));
        sbInsert.append(Arrays.toString(this.f122576s));
        sbInsert.append(oms_qn.L("("));
        return sbInsert.toString();
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public long m729L() {
        return this.f122578v;
    }

    public void j(byte[] bArr) {
        this.f122576s = bArr;
    }

    public int m() {
        return this.f122579x;
    }

    public int L() {
        return this.f122574f;
    }

    public void m(byte[] bArr) {
        this.f122577u = bArr;
    }

    public void L(byte[] bArr) {
        this.f122575o = bArr;
    }

    public void m(int i7) {
        this.f122579x = i7;
    }

    public void L(long j7) {
        this.f122578v = j7;
    }

    public void L(int i7) {
        this.f122574f = i7;
    }
}
