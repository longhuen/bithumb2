package com.raonsecure.oms.bioserver.context;

import com.raonsecure.oms.asm.api.dialog.ui.pin.NewPinCustomView;
import com.raonsecure.oms.asm.utility.Base64URLHelper;
import com.raonsecure.oms.asm.utility.oms_yc;
import com.raonsecure.oms.bioserver.oms_s;
import org.json.JSONObject;
import org.spongycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes5.dex */
public abstract class oms_k {
    public final String COMMAND = "command";
    public final String ENC_DATA = NewPinCustomView.ENC_DATA;
    public final String ENC_KEY = "encKey";

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ ',');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ Matrix.MATRIX_TYPE_RANDOM_REGULAR);
        }
        return new String(cArr);
    }

    public abstract String getCommand();

    public String toJSON() {
        try {
            String json = oms_yc.f122375u.toJson(this);
            byte[] bArrL = oms_s.L(16);
            byte[] bArrL2 = oms_s.L(bArrL, json.getBytes());
            byte[] bArrL3 = oms_s.L(bArrL);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("command", getCommand());
            jSONObject.put(NewPinCustomView.ENC_DATA, Base64URLHelper.encodeToString(bArrL2));
            jSONObject.put("encKey", Base64URLHelper.encodeToString(bArrL3));
            return jSONObject.toString();
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
