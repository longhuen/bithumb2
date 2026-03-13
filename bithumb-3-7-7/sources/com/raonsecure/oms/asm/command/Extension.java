package com.raonsecure.oms.asm.command;

import com.raon.gson.GsonBuilder;
import com.raon.gson.JsonSyntaxException;
import com.raonsecure.oms.auth.utility.crypto.oms_a;
import com.raonsecure.oms.auth.utility.crypto.oms_za;

/* JADX INFO: loaded from: classes5.dex */
public class Extension {
    private String data;
    private boolean fail_if_unknown;
    private String id;

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static String m538L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '5');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 17);
        }
        return new String(cArr);
    }

    public String F() {
        return this.id;
    }

    public String j() {
        return new GsonBuilder().setPrettyPrinting().create().toJson(this);
    }

    public String m() {
        return this.data;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_za.L("\u00130\"-8;?'8h\r!2u"));
        sbInsert.append(this.id);
        sbInsert.append(oms_a.L("9uq4a4("));
        sbInsert.append(this.data);
        sbInsert.append(oms_za.L("zh0)?$\t!0\u0017#&=&9?8u"));
        sbInsert.append(this.fail_if_unknown);
        sbInsert.append(oms_a.L("H"));
        return sbInsert.toString();
    }

    public static Extension L(String str) throws Exception {
        try {
            return (Extension) new GsonBuilder().create().fromJson(str, Extension.class);
        } catch (JsonSyntaxException unused) {
            throw new Exception(oms_za.L("\u001c\u001b\u0019\u0006v뭰쟆얼얆h왲뤐걖h쟞위"));
        }
    }

    public void m(String str) {
        this.id = str;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public boolean m540L() {
        return this.fail_if_unknown;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public void m539L(String str) {
        this.data = str;
    }

    public void L(boolean z7) {
        this.fail_if_unknown = z7;
    }

    public String L() {
        return new GsonBuilder().create().toJson(this);
    }
}
