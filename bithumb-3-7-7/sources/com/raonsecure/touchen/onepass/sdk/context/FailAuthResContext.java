package com.raonsecure.touchen.onepass.sdk.context;

import com.raon.fido.uaf.auth.crypto.SignatureVerifier;
import com.raon.fido.uaf.protocol.Operation;
import com.raonsecure.common.logger.OnePassLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class FailAuthResContext implements op_c {
    private static final String CLASS_NAME = "FailAuthResContext";
    private String resultCode;
    private String resultData;
    private String resultMsg;

    public static FailAuthResContext fromJSON(String str) throws JSONException {
        FailAuthResContext failAuthResContext = new FailAuthResContext();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("resultCode")) {
            failAuthResContext.setResultCode(jSONObject.getString("resultCode"));
        }
        if (jSONObject.has("resultMsg")) {
            failAuthResContext.setResultMsg(jSONObject.getString("resultMsg"));
        }
        if (jSONObject.has("resultData")) {
            failAuthResContext.setResultData(jSONObject.getString("resultData"));
        }
        return failAuthResContext;
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public String getResultData() {
        return this.resultData;
    }

    public String getResultDataByName(String str) {
        String string;
        OnePassLogger.d(CLASS_NAME, SignatureVerifier.c("P@CwRVBICaVQVgNkVHR"), Operation.c("_\u0011M\u0017X"));
        try {
            string = new JSONObject(this.resultData).getString(str);
        } catch (Exception e7) {
            String strC = SignatureVerifier.c("P@CwRVBICaVQVgNkVHR");
            StringBuilder sbInsert = new StringBuilder().insert(0, Operation.c("I\u001dO\u0000\\\u0011E\nBEE\u0016\f"));
            sbInsert.append(e7.getMessage());
            OnePassLogger.e(CLASS_NAME, strC, sbInsert.toString());
            String strC2 = SignatureVerifier.c("P@CwRVBICaVQVgNkVHR");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, Operation.c("\u000bM\bIEE\u0016\f"));
            sbInsert2.append(str);
            OnePassLogger.e(CLASS_NAME, strC2, sbInsert2.toString());
            string = null;
        }
        OnePassLogger.d(CLASS_NAME, SignatureVerifier.c("P@CwRVBICaVQVgNkVHR"), Operation.c("I\u000bH"));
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
