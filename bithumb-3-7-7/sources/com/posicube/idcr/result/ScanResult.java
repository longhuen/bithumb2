package com.posicube.idcr.result;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ScanResult {
    ResultCode code;
    boolean completed;
    long decodeTime;
    StringBuffer encryptionKey;
    Map<String, StringBuffer> resultMap;

    public ScanResult() {
        this.code = ResultCode.ERR_EXPIRED;
        this.completed = false;
        this.resultMap = new HashMap();
        this.decodeTime = 0L;
    }

    public void clearAllData() {
        StringBuffer stringBuffer = this.encryptionKey;
        if (stringBuffer != null) {
            stringBuffer.delete(0, stringBuffer.length());
        }
        Iterator<String> it = this.resultMap.keySet().iterator();
        while (it.hasNext()) {
            clearData(this.resultMap.get(it.next()));
        }
    }

    protected void clearData(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return;
        }
        int length = stringBuffer.length();
        for (int i7 = 0; i7 < length; i7++) {
            stringBuffer.setCharAt(i7, ' ');
        }
        stringBuffer.delete(0, length);
    }

    protected abstract void clearPrivacyData();

    public ResultCode getCode() {
        return this.code;
    }

    public long getDecodeTime() {
        return this.decodeTime;
    }

    public StringBuffer getEncryptionKey() {
        return this.encryptionKey;
    }

    public Map<String, StringBuffer> getResultMap() {
        return this.resultMap;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void setCode(ResultCode resultCode) {
        this.code = resultCode;
    }

    public void setCompleted(boolean z7) {
        this.completed = z7;
    }

    public void setDecodeTime(long j7) {
        this.decodeTime = j7;
    }

    public ScanResult(ResultCode resultCode) {
        this();
        this.code = resultCode;
    }
}
