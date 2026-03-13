package com.raonsecure.oms.auth.o;

import com.raonsecure.oms.asm.context.LockStatusContext;
import com.raonsecure.oms.auth.n.oms_fb;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class oms_qb {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f122550f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f122551s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private short f122552u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private short f122553v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private short f122554x;

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m720L() {
        return this.f122551s;
    }

    public short j() {
        return this.f122553v;
    }

    public short m() {
        return this.f122554x;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_fb.L("(\"\u0014/\u001d7\u001dc#\u00029\n<~"));
        sbInsert.append(Arrays.toString(this.f122551s));
        sbInsert.append(LockStatusContext.L("{.$k&3"));
        sbInsert.append(this.f122550f);
        sbInsert.append(oms_fb.L("Tc\n~"));
        sbInsert.append((int) this.f122552u);
        sbInsert.append(LockStatusContext.L("{.03"));
        sbInsert.append((int) this.f122554x);
        sbInsert.append(oms_fb.L("Tc\u001a~"));
        sbInsert.append((int) this.f122553v);
        sbInsert.append(LockStatusContext.L("S"));
        return sbInsert.toString();
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public short m719L() {
        return this.f122552u;
    }

    public void j(short s7) {
        this.f122552u = s7;
    }

    public void m(short s7) {
        this.f122553v = s7;
    }

    public int L() {
        return this.f122550f;
    }

    public void L(byte[] bArr) {
        this.f122551s = bArr;
    }

    public void L(short s7) {
        this.f122554x = s7;
    }

    public void L(int i7) {
        this.f122550f = i7;
    }
}
