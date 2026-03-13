package com.raonsecure.touchen.onepass.sdk.context;

import com.raon.fido.uaf.processor.AuthPubKey;
import com.raon.gson.JsonSyntaxException;
import com.raonsecure.common.logger.OnePassLogger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class CustomDataResContext implements op_c {
    private static final String CLASS_NAME = "CustomDataResContext";
    private String resultCode;
    private String resultData;
    private String resultMsg;

    public static CustomDataResContext fromJSON(String str) throws Exception {
        OnePassLogger.d(CLASS_NAME, AuthPubKey.c("=>4!\u0011\u001f\u0014\u0002"), AuthPubKey.c("?/-)8"));
        String strC = AuthPubKey.c("=>4!\u0011\u001f\u0014\u0002");
        StringBuilder sbInsert = new StringBuilder().insert(0, AuthPubKey.c("1?4\"{%(l"));
        sbInsert.append(str);
        OnePassLogger.i(CLASS_NAME, strC, sbInsert.toString());
        try {
            CustomDataResContext customDataResContext = new CustomDataResContext();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("resultCode")) {
                customDataResContext.setResultCode(jSONObject.getString("resultCode"));
            }
            if (jSONObject.has("resultMsg")) {
                customDataResContext.setResultMsg(jSONObject.getString("resultMsg"));
            }
            if (jSONObject.has("resultData")) {
                customDataResContext.setResultData(jSONObject.getString("resultData"));
            }
            OnePassLogger.d(CLASS_NAME, AuthPubKey.c("=>4!\u0011\u001f\u0014\u0002"), AuthPubKey.c(")5("));
            return customDataResContext;
        } catch (JsonSyntaxException e7) {
            String strC2 = AuthPubKey.c("=>4!\u0011\u001f\u0014\u0002");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, AuthPubKey.c("\u0006(#5\u001f\"\"/-#\t#/></%4\"{%(l"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(CLASS_NAME, strC2, sbInsert2.toString());
            OnePassLogger.d(CLASS_NAME, AuthPubKey.c("=>4!\u0011\u001f\u0014\u0002"), AuthPubKey.c(")5("));
            throw new Exception(e7.getMessage());
        }
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public String getResultData() {
        return this.resultData;
    }

    public String getResultDataByName(String str) {
        String string;
        String strC = AuthPubKey.c("+>8\t)(978\u001f-/-\u00195\u0015-6)");
        StringBuilder sbInsert = new StringBuilder().insert(0, AuthPubKey.c("5-6){%(l"));
        sbInsert.append(str);
        OnePassLogger.i(CLASS_NAME, strC, sbInsert.toString());
        try {
            string = new JSONObject(this.resultData).getString(str);
        } catch (Exception e7) {
            String strC2 = AuthPubKey.c("+>8\t)(978\u001f-/-\u00195\u0015-6)");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, AuthPubKey.c(")#/></%4\"{%(l"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(CLASS_NAME, strC2, sbInsert2.toString());
            String strC3 = AuthPubKey.c("+>8\t)(978\u001f-/-\u00195\u0015-6)");
            StringBuilder sbInsert3 = new StringBuilder().insert(0, AuthPubKey.c("5-6){%(l"));
            sbInsert3.append(str);
            OnePassLogger.e(CLASS_NAME, strC3, sbInsert3.toString());
            string = null;
        }
        OnePassLogger.d(CLASS_NAME, AuthPubKey.c("+>8\t)(978\u001f-/-\u00195\u0015-6)"), AuthPubKey.c(")5("));
        return string;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public void setResultCode(String str) {
        this.resultCode = str;
    }

    public void setResultData(String str) {
        this.resultData = str;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }
}
