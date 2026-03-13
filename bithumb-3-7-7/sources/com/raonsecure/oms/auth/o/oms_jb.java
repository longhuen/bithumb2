package com.raonsecure.oms.auth.o;

import com.raonsecure.oms.asm.o.oms_ug;
import com.raonsecure.oms.asm.utility.oms_pc;
import java.util.Arrays;
import kotlin.text.S;

/* JADX INFO: loaded from: classes5.dex */
public class oms_jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f122492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f122493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f122494c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private short f122495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short f122496f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private short f122497i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f122498o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private short f122499q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f122500r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f122501s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f122502t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f122503u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f122504v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f122505w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f122506x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private short f122507y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private short f122508z;

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '-');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ S.f144675d);
        }
        return new String(cArr);
    }

    public short C() {
        return this.f122507y;
    }

    /* JADX INFO: renamed from: F, reason: collision with other method in class */
    public byte[] m674F() {
        return this.f122498o;
    }

    public short I() {
        return this.f122495e;
    }

    public short M() {
        return this.f122508z;
    }

    /* JADX INFO: renamed from: j, reason: collision with other method in class */
    public byte[] m679j() {
        return this.f122506x;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public byte[] m683m() {
        return this.f122504v;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_pc.L("\u0016\u001d#\u00002\u0006#\u00014\t#\u0007%H\f)\u0016!\u0013U"));
        sbInsert.append(Arrays.toString(this.f122504v));
        sbInsert.append(oms_ug.L("Ud\u00181\r,\u001c*\r-\u001a%\r+\u000b\r\u0017 \u001c<D"));
        sbInsert.append((int) this.f122500r);
        sbInsert.append(oms_pc.L("{H6\u001c#\r$\u001c\u0007\u001a>\u001e\u001c\r.U"));
        sbInsert.append(Arrays.toString(this.f122506x));
        sbInsert.append(oms_ug.L("hY3\u000b%\t\u000f\u001c=D"));
        sbInsert.append(Arrays.toString(this.f122492a));
        sbInsert.append(oms_pc.L("Dw\u001a2\u000f\u0014\u0007\"\u0006#\r%U"));
        sbInsert.append(this.f122494c);
        sbInsert.append(oms_ug.L("Ud\u00181\r,\u001c*\r-\u001a%\r+\u000b\u0012\u001c6\n-\u0016*D"));
        sbInsert.append((int) this.f122497i);
        sbInsert.append(oms_pc.L("{H6\u001d#\u00002\u0006#\u00014\t#\u0007%<.\u00182U"));
        sbInsert.append((int) this.f122496f);
        sbInsert.append(oms_ug.L("hY)\u0018<2!\u0000\f\u0018*\u001d(\u001c7D"));
        sbInsert.append((int) this.f122501s);
        sbInsert.append(oms_pc.L("Dw\u001d$\r%>2\u001a>\u000e>\u000b6\u001c>\u00079U"));
        sbInsert.append(this.f122505w);
        sbInsert.append(oms_ug.L("hY/\u001c=)6\u00160\u001c'\r-\u0016*D"));
        sbInsert.append((int) this.f122508z);
        sbInsert.append(oms_pc.L("{H:\t#\u000b?\r%8%\u0007#\r4\u001c>\u00079U"));
        sbInsert.append((int) this.f122495e);
        sbInsert.append(oms_ug.L("hY\u0010:\u0000\u00107\t(\u0018=D"));
        sbInsert.append((int) this.f122499q);
        sbInsert.append(oms_pc.L("{H6\u001d#\u00002\u0006#\u00014\t#\u00018\u0006\u0016\u00040U"));
        sbInsert.append((int) this.f122493b);
        sbInsert.append(oms_ug.L("hY4\f&\u0015-\u001a\u000f\u001c=8(\u001e\u0005\u0017 <*\u001a+\u001d-\u0017#D"));
        sbInsert.append((int) this.f122507y);
        sbInsert.append(oms_pc.L("{H4\u00079\u001c2\u0006#<.\u00182U"));
        sbInsert.append(Arrays.toString(this.f122498o));
        sbInsert.append(oms_ug.L("hY%\r0\u001c7\r%\r-\u0016*?1\u0015(D"));
        sbInsert.append(this.f122503u);
        sbInsert.append(oms_pc.L("Dw\t#\u001c2\u001b#\t#\u00018\u0006\u0004\u001d%\u001a8\u000f6\u001c2U"));
        sbInsert.append(this.f122502t);
        sbInsert.append(oms_ug.L("$"));
        return sbInsert.toString();
    }

    public void C(short s7) {
        this.f122508z = s7;
    }

    public short F() {
        return this.f122499q;
    }

    public void I(short s7) {
        this.f122499q = s7;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public short m676L() {
        return this.f122497i;
    }

    public void M(short s7) {
        this.f122493b = s7;
    }

    public short j() {
        return this.f122496f;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public short m681m() {
        return this.f122493b;
    }

    public void F(short s7) {
        this.f122507y = s7;
    }

    public byte L() {
        return this.f122501s;
    }

    public void j(byte[] bArr) {
        this.f122506x = bArr;
    }

    public byte m() {
        return this.f122500r;
    }

    public void F(byte[] bArr) {
        this.f122492a = bArr;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public int m675L() {
        return this.f122494c;
    }

    public void j(short s7) {
        this.f122497i = s7;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public int m680m() {
        return this.f122505w;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m678L() {
        return this.f122492a;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public boolean m682m() {
        return this.f122502t;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public boolean m677L() {
        return this.f122503u;
    }

    public void m(boolean z7) {
        this.f122502t = z7;
    }

    public void L(byte[] bArr) {
        this.f122504v = bArr;
    }

    public void m(byte b7) {
        this.f122500r = b7;
    }

    public void L(boolean z7) {
        this.f122503u = z7;
    }

    public void m(short s7) {
        this.f122496f = s7;
    }

    public void L(short s7) {
        this.f122495e = s7;
    }

    public void m(byte[] bArr) {
        this.f122498o = bArr;
    }

    public void L(byte b7) {
        this.f122501s = b7;
    }

    public void m(int i7) {
        this.f122505w = i7;
    }

    public void L(int i7) {
        this.f122494c = i7;
    }
}
