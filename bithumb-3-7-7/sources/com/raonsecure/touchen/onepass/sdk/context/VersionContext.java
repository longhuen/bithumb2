package com.raonsecure.touchen.onepass.sdk.context;

import com.raon.fido.uaf.application.DiscoveryData;
import com.raon.fido.uaf.protocol.Operation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class VersionContext implements op_c {
    private String oskind;
    private String version;

    public void setOskind(String str) {
        this.oskind = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toJSON() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Operation.c("O\nA\bM\u000bH"), DiscoveryData.c("JsNeUyRUTs_}"));
            jSONObject.put(Operation.c("\n_.E\u000bH"), this.oskind);
            jSONObject.put(DiscoveryData.c("UxOb]zP@YdO\u007fSx"), this.version);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
