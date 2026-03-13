package com.netfunnel.api;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    None(0),
    CHK_ENTER(5002),
    ALIVE_NOTICE(5003),
    SET_COMPLETE(5004),
    GET_TID_CHK_ENTER(5101),
    INIT(5105),
    STOP(5106);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116461a;

    c(int i7) {
        this.f116461a = i7;
    }

    public static c a(int i7) {
        c[] cVarArrValues = values();
        for (int i8 = 0; i8 < cVarArrValues.length; i8++) {
            if (cVarArrValues[i8].c() == i7) {
                return cVarArrValues[i8];
            }
        }
        return None;
    }

    public static c b(String str) {
        try {
            return a(Integer.parseInt(str));
        } catch (Exception unused) {
            return None;
        }
    }

    public int c() {
        return this.f116461a;
    }
}
