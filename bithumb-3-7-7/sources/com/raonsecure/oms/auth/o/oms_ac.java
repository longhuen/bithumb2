package com.raonsecure.oms.auth.o;

import com.raonsecure.oms.asm.o.oms_ug;
import com.raonsecure.oms.auth.utility.crypto.oms_la;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class oms_ac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f122475f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f122476u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f122477x;

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m666L() {
        return this.f122475f;
    }

    public byte[] m() {
        return this.f122477x;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_ug.L("\u0005\r0\u001c7\r%\r-\u0016*:!\u000b0Y\u001f\u0018\u00050\u0000D"));
        sbInsert.append(Arrays.toString(this.f122475f));
        sbInsert.append(oms_la.L("+Et\u0000vX"));
        sbInsert.append(this.f122476u);
        sbInsert.append(oms_ug.L("Ud\u001a!\u000b0D"));
        sbInsert.append(Arrays.toString(this.f122477x));
        sbInsert.append(oms_la.L("8"));
        return sbInsert.toString();
    }

    public int L() {
        return this.f122476u;
    }

    public void m(byte[] bArr) {
        this.f122477x = bArr;
    }

    public void L(byte[] bArr) {
        this.f122475f = bArr;
    }

    public void L(int i7) {
        this.f122476u = i7;
    }
}
