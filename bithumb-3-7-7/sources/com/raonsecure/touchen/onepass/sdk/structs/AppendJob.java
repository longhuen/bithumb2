package com.raonsecure.touchen.onepass.sdk.structs;

import com.raon.gson.JsonSyntaxException;
import com.raonsecure.common.context.data.AdditionalCertInfoContext;
import com.raonsecure.common.context.data.AdditionalIssueInfoContext;
import com.raonsecure.common.context.data.MultiSignDataContext;
import com.raonsecure.touchen.onepass.sdk.common.op_ia;
import com.raonsecure.touchen.onepass.sdk.context.IdentityConfirmationContext;
import com.raonsecure.touchen.onepass.sdk.context.InfoSecureChannelContext;

/* JADX INFO: loaded from: classes5.dex */
public class AppendJob implements op_b {
    private AdditionalCertInfoContext[] certInfo;
    private IdentityConfirmationContext icInfo;
    private AdditionalIssueInfoContext issueInfo;
    private String job;
    private MultiSignDataContext[] multiSignData;
    private String order;
    private InfoSecureChannelContext secureChannel;
    private String transaction;
    private String[] transactionList;

    public static AppendJob fromJSON(String str) throws JsonSyntaxException {
        return (AppendJob) op_ia.f123148x.fromJson(str, AppendJob.class);
    }

    public AdditionalCertInfoContext[] getCertInfo() {
        return this.certInfo;
    }

    public IdentityConfirmationContext getIcInfo() {
        return this.icInfo;
    }

    public AdditionalIssueInfoContext getIssueInfo() {
        return this.issueInfo;
    }

    public String getJob() {
        return this.job;
    }

    public MultiSignDataContext[] getMultiSignData() {
        return this.multiSignData;
    }

    public String getOrder() {
        return this.order;
    }

    public InfoSecureChannelContext getSecureChannel() {
        return this.secureChannel;
    }

    public String getTransaction() {
        return this.transaction;
    }

    public String[] getTransactionList() {
        return this.transactionList;
    }

    public void setCertInfo(AdditionalCertInfoContext[] additionalCertInfoContextArr) {
        this.certInfo = additionalCertInfoContextArr;
    }

    public void setIcInfo(IdentityConfirmationContext identityConfirmationContext) {
        this.icInfo = identityConfirmationContext;
    }

    public void setIssueInfo(AdditionalIssueInfoContext additionalIssueInfoContext) {
        this.issueInfo = additionalIssueInfoContext;
    }

    public void setJob(String str) {
        this.job = str;
    }

    public void setMultiSignData(MultiSignDataContext[] multiSignDataContextArr) {
        this.multiSignData = multiSignDataContextArr;
    }

    public void setOrder(String str) {
        this.order = str;
    }

    public void setSecureChannel(InfoSecureChannelContext infoSecureChannelContext) {
        this.secureChannel = infoSecureChannelContext;
    }

    public void setTransaction(String str) {
        this.transaction = str;
    }

    public void setTransactionList(String[] strArr) {
        this.transactionList = strArr;
    }
}
