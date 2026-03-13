package com.raonsecure.oms.asm.o;

import com.raonsecure.oms.asm.context.LockStatusContext;
import com.raonsecure.oms.auth.o.oms_jb;

/* JADX INFO: loaded from: classes5.dex */
public class oms_bn {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private short f122260u;

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'J');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'l');
        }
        return new String(cArr);
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_jb.L("lu`eBHKOJ\u0006vGXREoCBH^\u0010"));
        sbInsert.append((int) this.f122260u);
        sbInsert.append(LockStatusContext.L("S"));
        return sbInsert.toString();
    }

    public short L() {
        return this.f122260u;
    }

    public void L(short s7) {
        this.f122260u = s7;
    }
}
