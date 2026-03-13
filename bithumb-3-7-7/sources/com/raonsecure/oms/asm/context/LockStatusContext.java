package com.raonsecure.oms.asm.context;

import android.os.Bundle;
import com.raonsecure.oms.asm.utility.oms_yc;

/* JADX INFO: loaded from: classes5.dex */
public class LockStatusContext {
    public static final String PROTOCOL_LIMITTARGET = "limitTarget";
    public static final String PROTOCOL_LOCALFAILALLOWCNT = "localFailAllowCnt";
    public static final String PROTOCOL_LOCALFAILCNT = "localFailCnt";
    public static final String PROTOCOL_LOCALFAILLOCKTIME = "localFailLockTime";
    public static final String PROTOCOL_LOCALFAILTYPE = "localFailType";
    public static final String PROTOCOL_LOCKDT = "lockDt";
    public static final String PROTOCOL_LOCKSTATUS = "lockStatus";
    private int limitTarget;
    private int localFailType = -1;
    private int localFailAllowCnt = -1;
    private int localFailCnt = -1;
    private int lockStatus = -1;
    private String lockDt = "0";
    private String localFailLockTime = "0";

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 14);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'W');
        }
        return new String(cArr);
    }

    public static LockStatusContext fromJSON(String str) {
        return (LockStatusContext) oms_yc.f122375u.fromJson(str, LockStatusContext.class);
    }

    public int getLimitTarget() {
        return this.limitTarget;
    }

    public int getLocalFailAllowCnt() {
        return this.localFailAllowCnt;
    }

    public int getLocalFailCnt() {
        return this.localFailCnt;
    }

    public String getLocalFailLockTime() {
        return this.localFailLockTime;
    }

    public int getLocalFailType() {
        return this.localFailType;
    }

    public String getLockDt() {
        return this.lockDt;
    }

    public int getLockStatus() {
        return this.lockStatus;
    }

    public void setLimitTarget(int i7) {
        this.limitTarget = i7;
    }

    public void setLocalFailAllowCnt(int i7) {
        this.localFailAllowCnt = i7;
    }

    public void setLocalFailCnt(int i7) {
        this.localFailCnt = i7;
    }

    public void setLocalFailLockTime(String str) {
        this.localFailLockTime = str;
    }

    public void setLocalFailType(int i7) {
        this.localFailType = i7;
    }

    public void setLockDt(String str) {
        this.lockDt = str;
    }

    public void setLockStatus(int i7) {
        this.lockStatus = i7;
    }

    public Bundle toBundle(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("limitTarget", String.valueOf(this.limitTarget));
        bundle.putString("localFailType", String.valueOf(this.localFailType));
        bundle.putString("localFailAllowCnt", String.valueOf(this.localFailAllowCnt));
        bundle.putString("localFailCnt", String.valueOf(this.localFailCnt));
        bundle.putString("lockStatus", String.valueOf(this.lockStatus));
        bundle.putString("lockDt", this.lockDt);
        bundle.putString("localFailLockTime", this.localFailLockTime);
        return bundle;
    }

    public String toJSON() {
        return oms_yc.f122375u.toJson(this);
    }
}
