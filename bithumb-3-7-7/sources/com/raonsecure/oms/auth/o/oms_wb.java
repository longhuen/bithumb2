package com.raonsecure.oms.auth.o;

import com.raonsecure.oms.asm.command.Extension;
import com.raonsecure.oms.auth.utility.crypto.oms_a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class oms_wb {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f122565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f122566c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f122567f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f122568o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f122569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f122570s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f122571u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte f122572v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f122573x;

    public byte C() {
        return this.f122569r;
    }

    public byte F() {
        return this.f122570s;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m726L() {
        return this.f122566c;
    }

    public byte j() {
        return this.f122572v;
    }

    public byte m() {
        return this.f122567f;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, Extension.m538L("A{V\u0015JtP|U\b"));
        sbInsert.append(Arrays.toString(this.f122566c));
        sbInsert.append(oms_a.L("y5&p$("));
        sbInsert.append(this.f122571u);
        sbInsert.append(Extension.m538L("=\u0015f\\uAy\b"));
        sbInsert.append(this.f122565b);
        sbInsert.append(oms_a.L("9u}0|2}!("));
        sbInsert.append(this.f122568o);
        sbInsert.append(Extension.m538L("\u00191WxAUPaAy\b"));
        sbInsert.append((int) this.f122567f);
        sbInsert.append(oms_a.L("y56z9z'A,e0("));
        sbInsert.append((int) this.f122572v);
        sbInsert.append(Extension.m538L("=\u0015rZ|EcPbFxZ\u007f\b"));
        sbInsert.append((int) this.f122570s);
        sbInsert.append(oms_a.L("9us<y!p'("));
        sbInsert.append((int) this.f122569r);
        sbInsert.append(Extension.m538L("=\u0015x[ePcYpVt\b"));
        sbInsert.append((int) this.f122573x);
        sbInsert.append(oms_a.L("H"));
        return sbInsert.toString();
    }

    public void C(byte b7) {
        this.f122569r = b7;
    }

    public void F(byte b7) {
        this.f122570s = b7;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public int m725L() {
        return this.f122568o;
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public int m727j() {
        return this.f122571u;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public int m728m() {
        return this.f122565b;
    }

    public byte L() {
        return this.f122573x;
    }

    public void j(byte b7) {
        this.f122572v = b7;
    }

    public void m(byte b7) {
        this.f122567f = b7;
    }

    public void L(byte[] bArr) {
        this.f122566c = bArr;
    }

    public void j(int i7) {
        this.f122571u = i7;
    }

    public void m(int i7) {
        this.f122568o = i7;
    }

    public void L(byte b7) {
        this.f122573x = b7;
    }

    public void L(int i7) {
        this.f122565b = i7;
    }
}
