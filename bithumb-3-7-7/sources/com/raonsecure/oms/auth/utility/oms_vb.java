package com.raonsecure.oms.auth.utility;

import android.content.Context;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.oms.asm.context.LockStatusContext;
import com.raonsecure.oms.auth.o.oms_jb;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public class oms_vb {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f122985f = "PropertiesReader";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Context f122986u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Properties f122987x;

    public oms_vb(Context context) {
        OnePassLogger.d(f122985f, f122985f, oms_jb.L("^RLTY"));
        this.f122986u = context;
        this.f122987x = new Properties();
        OnePassLogger.d(f122985f, f122985f, LockStatusContext.L("k9j"));
    }

    public Properties L(String str) {
        OnePassLogger.d(f122985f, oms_jb.L("JCYv_I]C_RDC^"), LockStatusContext.L("}#o%z"));
        String strL = oms_jb.L("JCYv_I]C_RDC^");
        StringBuilder sbInsert = new StringBuilder().insert(0, LockStatusContext.L("\u0011g;k\u0019o:kwg$."));
        sbInsert.append(str);
        OnePassLogger.i(f122985f, strL, sbInsert.toString());
        try {
            this.f122987x.load(this.f122986u.getAssets().open(str));
        } catch (IOException e7) {
            String strL2 = oms_jb.L("JCYv_I]C_RDC^");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, LockStatusContext.L("k/m2~#g8`wg$."));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(f122985f, strL2, sbInsert2.toString());
        }
        OnePassLogger.d(f122985f, oms_jb.L("JCYv_I]C_RDC^"), LockStatusContext.L("k9j"));
        return this.f122987x;
    }
}
