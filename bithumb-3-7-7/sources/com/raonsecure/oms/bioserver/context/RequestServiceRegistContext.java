package com.raonsecure.oms.bioserver.context;

import com.raonsecure.oms.asm.o.oms_tl;
import com.raonsecure.oms.auth.o.oms_jb;

/* JADX INFO: loaded from: classes5.dex */
public class RequestServiceRegistContext extends oms_k {
    public static final String COMMAND_REG = "requestServiceRegist";
    private String bioData;
    private String deviceId;
    private String keyId;
    private String os = "1";
    private String trId;

    public String getBioData() {
        return this.bioData;
    }

    @Override // com.raonsecure.oms.bioserver.context.oms_k
    public String getCommand() {
        return "requestServiceRegist";
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public String getOs() {
        return this.os;
    }

    public String getTrId() {
        return this.trId;
    }

    public void setBioData(String str) {
        this.bioData = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setKeyId(String str) {
        this.keyId = str;
    }

    public void setTrId(String str) {
        this.trId = str;
    }

    public String toString() {
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_jb.L("tHWXC^R~C_PDEHtHADUYeBHYCURVEBK@GCB\u0010\u0001_C\\SHUYuHT[ONC\u007fCJO^R\n\n\rBHPDEHoI\u001b\n"));
        sbInsert.append(this.deviceId);
        sbInsert.append('\'');
        sbInsert.append(oms_tl.L("(ro7}\u001b`o#"));
        sbInsert.append(this.keyId);
        sbInsert.append('\'');
        sbInsert.append(oms_jb.L("\u0001\u0006OOBbLRL\u001b\n"));
        sbInsert.append(this.bioData);
        sbInsert.append('\'');
        sbInsert.append(oms_tl.L("~$&v\u001b`o#"));
        sbInsert.append(this.trId);
        sbInsert.append('\'');
        sbInsert.append(oms_jb.L("\n\rI^\u001b\n"));
        sbInsert.append(this.os);
        sbInsert.append('\'');
        sbInsert.append('}');
        return sbInsert.toString();
    }
}
