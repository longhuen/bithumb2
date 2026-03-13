package com.raonsecure.touchen.onepass.sdk.context;

import android.os.Parcel;
import android.os.Parcelable;
import com.raon.fido.client.asm.protocol.StatusCode;
import com.raon.fido.uaf.processor.RegReq;
import com.raon.fido.uaf.util.Base64URLHelper;
import com.raon.gson.JsonElement;
import com.raon.gson.JsonSyntaxException;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.touchen.onepass.sdk.common.op_ia;
import com.raonsecure.touchen.onepass.sdk.structs.op_b;

/* JADX INFO: loaded from: classes5.dex */
public class MultiSignDataContext implements op_b, Parcelable {
    private static final String CLASS_NAME = "MultiSignData";
    public static final Parcelable.Creator<MultiSignDataContext> CREATOR = new op_p();
    private String signReqDt;
    private String signReqId;
    private String signType;
    private String tranData;
    private String tranDataCharSet;
    private String tranType;
    private String viewTranData;

    public MultiSignDataContext() {
    }

    public static MultiSignDataContext fromJSON(String str) throws Exception {
        OnePassLogger.d(CLASS_NAME, StatusCode.c("B4K+n\u0015k\b"), RegReq.c("-^?X*"));
        String strC = StatusCode.c("B4K+n\u0015k\b");
        StringBuilder sbInsert = new StringBuilder().insert(0, RegReq.c("@-E0\n7Y~"));
        sbInsert.append(str);
        OnePassLogger.i(CLASS_NAME, strC, sbInsert.toString());
        try {
            MultiSignDataContext multiSignDataContext = (MultiSignDataContext) op_ia.f123148x.fromJson(str, MultiSignDataContext.class);
            OnePassLogger.d(CLASS_NAME, StatusCode.c("B4K+n\u0015k\b"), RegReq.c(";D:"));
            return multiSignDataContext;
        } catch (JsonSyntaxException e7) {
            String strC2 = StatusCode.c("B4K+n\u0015k\b");
            StringBuilder sbInsert2 = new StringBuilder().insert(0, RegReq.c("\u0014Y1D\rS0^?R\u001bR=O.^7E0\n7Y~"));
            sbInsert2.append(e7.getMessage());
            OnePassLogger.e(CLASS_NAME, strC2, sbInsert2.toString());
            OnePassLogger.d(CLASS_NAME, StatusCode.c("B4K+n\u0015k\b"), RegReq.c(";D:"));
            throw new Exception(e7.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getSignReqDt() {
        return this.signReqDt;
    }

    public byte[] getSignReqDtToByte() {
        String str = this.signReqDt;
        if (str == null) {
            return null;
        }
        return str.getBytes();
    }

    public String getSignReqId() {
        return this.signReqId;
    }

    public String getSignType() {
        return this.signType;
    }

    public String getTranData() {
        return this.tranData;
    }

    public String getTranDataCharSet() {
        return this.tranDataCharSet;
    }

    public byte[] getTranDataToByte() {
        return Base64URLHelper.c(this.tranData);
    }

    public String getTranType() {
        return this.tranType;
    }

    public String getViewTranData() {
        return this.viewTranData;
    }

    public void setSignReqDt(String str) {
        this.signReqDt = str;
    }

    public void setSignReqId(String str) {
        this.signReqId = str;
    }

    public void setSignType(String str) {
        this.signType = str;
    }

    public void setTranData(String str) {
        this.tranData = str;
    }

    public void setTranDataCharSet(String str) {
        this.tranDataCharSet = str;
    }

    public void setTranType(String str) {
        this.tranType = str;
    }

    public void setViewTranData(String str) {
        this.viewTranData = str;
    }

    public String toJSON() {
        return op_ia.f123148x.toJson(this);
    }

    public JsonElement toJsonObject() {
        return op_ia.f123148x.toJsonTree(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.signReqId);
        parcel.writeString(this.signType);
        parcel.writeString(this.signReqDt);
        parcel.writeString(this.tranType);
        parcel.writeString(this.tranDataCharSet);
        parcel.writeString(this.tranData);
        parcel.writeString(this.viewTranData);
    }

    protected MultiSignDataContext(Parcel parcel) {
        this.signReqId = parcel.readString();
        this.signType = parcel.readString();
        this.signReqDt = parcel.readString();
        this.tranType = parcel.readString();
        this.tranDataCharSet = parcel.readString();
        this.tranData = parcel.readString();
        this.viewTranData = parcel.readString();
    }
}
