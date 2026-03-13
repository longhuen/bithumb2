package com.raonsecure.touchen.onepass.sdk.context;

import com.raon.fido.uaf.auth.crypto.SignatureVerifier;
import com.raon.fido.uaf.metadata.VerificationMethodDescriptor;
import com.raonsecure.common.property.OPProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class OnePassContext implements op_c {
    public static final String param_resultcode = "resultCode";
    public static final String result_ok = "000";
    private String loginId;
    private String sessionKey;
    private String siteId;
    private String svcId;
    private String svcTrId;
    final String command = "trResultConfirm";
    final String bizReqType = OPProperty.JOB_APP;

    public String getSessionKey() {
        return this.sessionKey;
    }

    public void setLoginId(String str) {
        this.loginId = str;
    }

    public void setSessionKey(String str) {
        this.sessionKey = str;
    }

    public void setSiteId(String str) {
        this.siteId = str;
    }

    public void setSvcId(String str) {
        this.svcId = str;
    }

    public void setSvcTrId(String str) {
        this.svcTrId = str;
    }

    public String toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SignatureVerifier.c("TJZHVKS"), "trResultConfirm");
            jSONObject.put(VerificationMethodDescriptor.m309c("\bb\u0010Y\u000fz>r\u001an"), OPProperty.JOB_APP);
            jSONObject.put(SignatureVerifier.c("DSTqElS"), this.svcTrId);
            jSONObject.put(VerificationMethodDescriptor.m309c("\u0019b\u001en#o"), this.siteId);
            jSONObject.put(SignatureVerifier.c("DSTlS"), this.svcId);
            jSONObject.put(VerificationMethodDescriptor.m309c("g\u0005l\u0003e#o"), this.loginId);
            jSONObject.put("sessionKey", this.sessionKey);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
