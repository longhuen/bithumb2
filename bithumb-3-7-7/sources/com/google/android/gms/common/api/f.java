package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.zxing.client.android.g;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f94353a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f94354b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f94355c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final int f94356d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f94357e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f94358f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f94359g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f94360h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f94361i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f94362j = 10;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f94363k = 13;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f94364l = 14;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f94365m = 15;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f94366n = 16;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f94367o = 17;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f94368p = 19;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f94369q = 20;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f94370r = 21;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f94371s = 22;

    @InterfaceC7851a
    protected f() {
    }

    @NonNull
    public static String a(int i7) {
        switch (i7) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                return "unknown status code: " + i7;
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return g.a.f103563n;
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }
}
