package com.raonsecure.oms.asm.command;

import com.btckorea.bithumb.native_.utils.ga4.C5339a;
import com.raon.gson.GsonBuilder;
import com.raon.gson.JsonSyntaxException;
import com.raonsecure.oms.asm.o.oms_bo;

/* JADX INFO: loaded from: classes5.dex */
public class DeregisterIn {
    private String appID;
    private String keyID;

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static String m536L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 24);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'g');
        }
        return new String(cArr);
    }

    public String F() {
        return this.keyID;
    }

    public String j() {
        return this.appID;
    }

    public void m(String str) {
        this.keyID = str;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, m536L("#}\u0015}\u0000q\u0014l\u0002j.vGC\u0006h\u0017Q#%"));
        sbInsert.append(this.appID);
        sbInsert.append(oms_bo.L("\u001cs[6I\u001atn"));
        sbInsert.append(this.keyID);
        sbInsert.append(m536L(C5339a.f86938J0));
        return sbInsert.toString();
    }

    public static DeregisterIn L(String str) throws Exception {
        try {
            return (DeregisterIn) new GsonBuilder().create().fromJson(str, DeregisterIn.class);
        } catch (JsonSyntaxException unused) {
            throw new Exception(oms_bo.L("z\u0000\u007f\u001d\u0010뭫잠얧엠s옔뤋갰s잸윟"));
        }
    }

    public String m() {
        return new GsonBuilder().setPrettyPrinting().create().toJson(this);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public void m537L(String str) {
        this.appID = str;
    }

    public String L() {
        return new GsonBuilder().create().toJson(this);
    }
}
