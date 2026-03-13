package com.raonsecure.oms.asm.context;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.raonsecure.common.http.RaonHttpRequest;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.oms.asm.ASMConst;
import com.raonsecure.oms.auth.utility.crypto.oms_ha;

/* JADX INFO: loaded from: classes5.dex */
public class LocalFailCountContext {
    private static final String CLASS_NAME = "LocalFailCount";

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '/');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'h');
        }
        return new String(cArr);
    }

    public void sendToServerFailAuth(Context context, Bundle bundle, Handler handler) {
        OnePassLogger.d(CLASS_NAME, oms_ha.L("\u0015m\bl2g5m\u0014~\u0003z i\u000fd'}\u0012`"), LockStatusContext.L("}#o%z"));
        if (bundle == null) {
            OnePassLogger.w(CLASS_NAME, oms_ha.L("\u0015m\bl2g5m\u0014~\u0003z i\u000fd'}\u0012`"), LockStatusContext.L("o3j\u001e`1awg$.9{;b"));
            OnePassLogger.d(CLASS_NAME, oms_ha.L("\u0015m\bl2g5m\u0014~\u0003z i\u000fd'}\u0012`"), LockStatusContext.L("k9j"));
            return;
        }
        FailAuthContext failAuthContext = new FailAuthContext();
        failAuthContext.setTrId(bundle.getString("transaction_id"));
        failAuthContext.setJob(bundle.getString("job"));
        failAuthContext.setDeviceMac(bundle.getString("device_id"));
        failAuthContext.setPackageNm(bundle.getString("packageNm"));
        failAuthContext.setAaid(bundle.getString("aaid"));
        failAuthContext.setResultCode(241);
        failAuthContext.setResultMsg(oms_ha.L("즢햁F줙F올뤾갈F바삻햀싓닀늂&"));
        failAuthContext.setReflectFlag(LockStatusContext.L("@"));
        RaonHttpRequest.response(context, bundle.getString(ASMConst.ADDINFO_KEY_SERVICEURL), "reportLocalAuthFail", failAuthContext.toJSON(), handler);
        OnePassLogger.d(CLASS_NAME, oms_ha.L("\u0015m\bl2g5m\u0014~\u0003z i\u000fd'}\u0012`"), LockStatusContext.L("k9j"));
    }
}
