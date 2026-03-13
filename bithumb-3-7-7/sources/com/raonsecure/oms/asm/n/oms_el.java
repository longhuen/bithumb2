package com.raonsecure.oms.asm.n;

import com.raon.fido.i.oms_ih;
import com.raon.fido.n.o.oms_em;
import com.raon.fido.n.oms_ok;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.oms.asm.command.Extension;
import com.raonsecure.oms.auth.utility.crypto.oms_o;

/* JADX INFO: loaded from: classes5.dex */
public class oms_el {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f122239u = "SDReadWriter";

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static String m550L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'x');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'G');
        }
        return new String(cArr);
    }

    static boolean L(String str, oms_ih oms_ihVar) {
        OnePassLogger.d(f122239u, oms_o.L("\u0004\"\u0017#?$\u0019)?)\u0002(;\"\u0002&\u0012&\u0002&"), Extension.m538L("FeTcA"));
        String strL = oms_o.L("\u0004\"\u0017#?$\u0019)?)\u0002(;\"\u0002&\u0012&\u0002&");
        StringBuilder sbInsert = new StringBuilder().insert(0, Extension.m538L("w\\}P_T|P1\\b\u0015"));
        sbInsert.append(str);
        OnePassLogger.i(f122239u, strL, sbInsert.toString());
        byte[] bArrM = oms_em.m(str);
        if (bArrM == null) {
            OnePassLogger.w(f122239u, oms_o.L("\u0004\"\u0017#?$\u0019)?)\u0002(;\"\u0002&\u0012&\u0002&"), Extension.m538L("앱읥콭1팹읭\u0015읬긅1싑팹핝"));
            OnePassLogger.d(f122239u, oms_o.L("\u0004\"\u0017#?$\u0019)?)\u0002(;\"\u0002&\u0012&\u0002&"), Extension.m538L("P\u007fQ"));
            return false;
        }
        String strL2 = oms_ok.L(bArrM);
        StringBuilder sbInsert2 = new StringBuilder().insert(0, oms_o.L("\u0012&\u0002&L.\u001b&\u0011\"Y7\u0018 M%\u00174\u0013qBk"));
        sbInsert2.append(strL2);
        oms_ihVar.m162L(sbInsert2.toString());
        OnePassLogger.d(f122239u, Extension.m538L("cPpQXV~[X[eZ\\PeTuTeT"), oms_o.L("\"\u0018#"));
        return true;
    }

    static oms_ih L(String str) {
        OnePassLogger.d(f122239u, oms_o.L("\u0004\"\u0017#;\"\u0002&\u0012&\u0002&"), Extension.m538L("FeTcA"));
        String strL = oms_o.L("\u0004\"\u0017#;\"\u0002&\u0012&\u0002&");
        StringBuilder sbInsert = new StringBuilder().insert(0, Extension.m538L("w\\}P_T|P1\\b\u0015"));
        sbInsert.append(str);
        OnePassLogger.i(f122239u, strL, sbInsert.toString());
        String strL2 = oms_em.L(str, "UTF-8");
        oms_ih oms_ihVarL = null;
        if (strL2 == null) {
            OnePassLogger.w(f122239u, oms_o.L("\u0004\"\u0017#;\"\u0002&\u0012&\u0002&"), Extension.m538L("멡탑덅읥탵1팹읭\u0015읬긅1싑팹핝"));
            OnePassLogger.d(f122239u, oms_o.L("\u0004\"\u0017#;\"\u0002&\u0012&\u0002&"), Extension.m538L("P\u007fQ"));
            return null;
        }
        try {
            oms_ihVarL = oms_ih.L(strL2);
        } catch (Exception e7) {
            String strL3 = oms_o.L("\u0004\"\u0017#;\"\u0002&\u0012&\u0002&");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, Extension.m538L("PiVtEe\\~[1\\b\u0015"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(f122239u, strL3, sbInsert2.toString());
        }
        OnePassLogger.d(f122239u, oms_o.L("\u0004\"\u0017#;\"\u0002&\u0012&\u0002&"), Extension.m538L("P\u007fQ"));
        return oms_ihVarL;
    }

    static boolean L(String str, String str2) {
        OnePassLogger.d(f122239u, oms_o.L("0\u0004.\u0002\";\"\u0002&\u0012&\u0002&"), Extension.m538L("FeTcA"));
        String strL = oms_o.L("0\u0004.\u0002\";\"\u0002&\u0012&\u0002&");
        StringBuilder sbInsert = new StringBuilder().insert(0, Extension.m538L("|PeTuTeT1\\b\u0015"));
        sbInsert.append(str);
        OnePassLogger.i(f122239u, strL, sbInsert.toString());
        String strL2 = oms_o.L("0\u0004.\u0002\";\"\u0002&\u0012&\u0002&");
        StringBuilder sbInsert2 = new StringBuilder().insert(0, Extension.m538L("w\\}P_T|P1\\b\u0015"));
        sbInsert2.append(str2);
        OnePassLogger.i(f122239u, strL2, sbInsert2.toString());
        if (!oms_em.m(str, str2, "UTF-8")) {
            OnePassLogger.w(f122239u, oms_o.L("0\u0004.\u0002\";\"\u0002&\u0012&\u0002&"), Extension.m538L("멡탑덅읥탵1팹읭\u0015쓡긅1싑팹핝"));
            OnePassLogger.d(f122239u, oms_o.L("0\u0004.\u0002\";\"\u0002&\u0012&\u0002&"), Extension.m538L("P\u007fQ"));
            return false;
        }
        OnePassLogger.d(f122239u, oms_o.L("0\u0004.\u0002\";\"\u0002&\u0012&\u0002&"), Extension.m538L("P\u007fQ"));
        return true;
    }

    static boolean L(byte[] bArr, String str) {
        OnePassLogger.d(f122239u, oms_o.L("\u00015\u001f3\u0013\u0010\u0004&\u0006\f\u0013>"), Extension.m538L("FeTcA"));
        String strL = oms_o.L("\u00015\u001f3\u0013\u0010\u0004&\u0006\f\u0013>");
        StringBuilder sbInsert = new StringBuilder().insert(0, Extension.m538L("w\\}P_T|P1\\b\u0015"));
        sbInsert.append(str);
        OnePassLogger.i(f122239u, strL, sbInsert.toString());
        if (!oms_em.L(bArr, str)) {
            OnePassLogger.w(f122239u, oms_o.L("\u00015\u001f3\u0013\u0010\u0004&\u0006\f\u0013>"), Extension.m538L("fGpE1^tL1쓅긡\u0015싵팝"));
            OnePassLogger.d(f122239u, oms_o.L("\u00015\u001f3\u0013\u0010\u0004&\u0006\f\u0013>"), Extension.m538L("P\u007fQ"));
            return false;
        }
        OnePassLogger.d(f122239u, oms_o.L("\u00015\u001f3\u0013\u0010\u0004&\u0006\f\u0013>"), Extension.m538L("P\u007fQ"));
        return true;
    }
}
