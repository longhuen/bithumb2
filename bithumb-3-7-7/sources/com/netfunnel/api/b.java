package com.netfunnel.api;

import androidx.constraintlayout.core.motion.utils.w;
import androidx.core.app.C1607o;
import androidx.core.view.E;

/* JADX INFO: loaded from: classes4.dex */
public enum b {
    None(0),
    Quitend(100),
    Quit(101),
    Wait(102),
    SystemBusy(104),
    NetworkBusy(105),
    DataFound(106),
    AlreadyData(107),
    DataNotFound(108),
    Running(110),
    Stopping(111),
    Stop(112),
    Braek(113),
    Success(200),
    Continue(201),
    ContinueDebug(202),
    TsBypass(300),
    TsBlock(301),
    TsIpBlock(302),
    TsExpressNumber(303),
    TsErrorNoUservice(500),
    TsErrorNoAction(w.e.f12870h),
    TsErrorAComplete(w.e.f12871i),
    TsErrorWrongServer(503),
    TsErrorTooRecreate(504),
    TsErrorNoKey(505),
    TsErrorInvalidID(w.e.f12875m),
    TsErrorInvalidKey(w.e.f12876n),
    TsErrorInvalidIdStr(w.e.f12877o),
    TsErrorDuplicate(w.e.f12878p),
    TsErrorDelAction(w.e.f12879q),
    TsErrorUserviceExist(C1607o.f17911u),
    TsErrorActionExist(512),
    TsErrorLicenseOver(E.f19071j),
    TsErrorSize(514),
    TsErrorNoUserAction(515),
    ErrorAuth(w.b.f12784i),
    ErrorNotFound(901),
    ErrorNoinit(w.b.f12786k),
    ErrorCode(w.b.f12787l),
    ErrorParam(w.b.f12788m),
    ErrorData(w.b.f12789n),
    ErrorUnknownType(w.b.f12790o),
    ErrorAlready(907),
    ErrorService(908),
    ErrorExecution(909),
    ErrorSock(920),
    ErrorSockSend(921),
    ErrorSockRecv(922),
    ErrorNotFoundLocalIP(925),
    ErrorSockConnect(926),
    ErrorNoConnect(927),
    ErrorSockData(com.google.zxing.pdf417.a.f104256b),
    ErrorIO(991),
    ErrorArunning(992),
    ErrorPermission(993),
    ErrorExpiredTime(994),
    ErrorOverCounter(995),
    ErrorSecurity(996),
    ErrorSystemStopping(997),
    ErrorNotSupport(998),
    ErrorSystem(999);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116452a;

    b(int i7) {
        this.f116452a = i7;
    }

    public static b a(int i7) {
        b[] bVarArrValues = values();
        for (int i8 = 0; i8 < bVarArrValues.length; i8++) {
            if (bVarArrValues[i8].c() == i7) {
                return bVarArrValues[i8];
            }
        }
        return None;
    }

    public static b b(String str) {
        try {
            return a(Integer.parseInt(str));
        } catch (Exception unused) {
            return ErrorData;
        }
    }

    public int c() {
        return this.f116452a;
    }
}
