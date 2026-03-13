package com.raonsecure.oms.auth.utility.crypto;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.raonsecure.oms.asm.context.LocalFailCountContext;
import com.raonsecure.oms.auth.o.oms_db;

/* JADX INFO: loaded from: classes5.dex */
public class oms_t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static oms_t f122874f = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f122875s = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f122876u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static byte f122877v = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f122878x = 1;

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static int m786L() {
        return 0;
    }

    public static byte m() {
        return (byte) 75;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static oms_t m787L() {
        if (f122874f == null) {
            f122874f = new oms_t();
        }
        return f122874f;
    }

    public static void L(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(LocalFailCountContext.L("_\u0000@\u0006J"));
        String line1Number = telephonyManager.getLine1Number();
        f122876u = line1Number;
        if (line1Number == null || line1Number.equals(LocalFailCountContext.L("\u001e]\u001a]\u001aZ\u001eP\u001e[\u001a")) || f122876u.equals(LocalFailCountContext.L("\u001e]\u001a]\u001aZ\u001e]\u001a]\u001b"))) {
            f122876u = "01066363671";
        }
        if (f122876u.startsWith(LocalFailCountContext.L("\u0004P\u001d"))) {
            f122876u = f122876u.replace(LocalFailCountContext.L("\u0004P\u001d"), "0");
        }
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (networkOperatorName.indexOf(LocalFailCountContext.L("|#{")) != -1) {
            f122877v = (byte) 83;
        } else if (networkOperatorName.indexOf(LocalFailCountContext.L("@\u0004C\rG")) == -1 && (networkOperatorName.indexOf(LocalFailCountContext.L("|#{")) != -1 || networkOperatorName.indexOf(LocalFailCountContext.L("#{")) == -1)) {
            if (networkOperatorName.indexOf(LocalFailCountContext.L("$h")) != -1) {
                f122877v = (byte) 76;
            } else {
                f122877v = (byte) 76;
            }
        } else {
            f122877v = (byte) 75;
        }
        StringBuilder sbInsert = new StringBuilder().insert(0, LocalFailCountContext.L("\u001bJ\u001c\u007f\u0000@\u0006J!A\u000e@H\u0001F\u0001F\u0001F\u0001Ft"));
        sbInsert.append((int) f122877v);
        sbInsert.append(LocalFailCountContext.L("5t"));
        sbInsert.append(f122876u);
        sbInsert.append(LocalFailCountContext.L("5t"));
        sbInsert.append(telephonyManager.getNetworkOperator());
        sbInsert.append(LocalFailCountContext.L("5t"));
        sbInsert.append(telephonyManager.getNetworkOperatorName());
        sbInsert.append(LocalFailCountContext.L(oms_db.f122482u));
        oms_va.m(sbInsert.toString());
    }

    public static byte L() {
        return f122877v;
    }

    public static void L(String str, Context context) {
        String networkOperatorName = ((TelephonyManager) context.getSystemService(LocalFailCountContext.L("_\u0000@\u0006J"))).getNetworkOperatorName();
        if (networkOperatorName.indexOf(LocalFailCountContext.L("|#{")) != -1) {
            f122877v = (byte) 83;
        } else if (networkOperatorName.indexOf(LocalFailCountContext.L("@\u0004C\rG")) == -1 && (networkOperatorName.indexOf(LocalFailCountContext.L("|#{")) != -1 || networkOperatorName.indexOf(LocalFailCountContext.L("#{")) == -1)) {
            if (networkOperatorName.indexOf(LocalFailCountContext.L("$h")) != -1) {
                f122877v = (byte) 76;
            } else {
                f122877v = (byte) 76;
            }
        } else {
            f122877v = (byte) 75;
        }
        f122876u = str;
        StringBuilder sbInsert = new StringBuilder().insert(0, LocalFailCountContext.L("\u001bJ\u001c\u007f\u0000@\u0006J&Z\u0005M\r]H\u0001F\u0001F\u0001F\u0001Ft"));
        sbInsert.append((int) f122877v);
        sbInsert.append(LocalFailCountContext.L("5t"));
        sbInsert.append(f122876u);
        sbInsert.append(LocalFailCountContext.L(oms_db.f122482u));
        oms_va.m(sbInsert.toString());
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static String m788L() {
        return f122876u;
    }
}
