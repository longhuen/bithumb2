package com.google.firebase;

import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public class FirebaseError {

    @InterfaceC7851a
    public static final int ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL = 17012;

    @InterfaceC7851a
    public static final int ERROR_APP_NOT_AUTHORIZED = 17028;

    @InterfaceC7851a
    public static final int ERROR_CREDENTIAL_ALREADY_IN_USE = 17025;

    @InterfaceC7851a
    public static final int ERROR_CUSTOM_TOKEN_MISMATCH = 17002;

    @InterfaceC7851a
    public static final int ERROR_EMAIL_ALREADY_IN_USE = 17007;

    @InterfaceC7851a
    public static final int ERROR_INTERNAL_ERROR = 17499;

    @InterfaceC7851a
    public static final int ERROR_INVALID_API_KEY = 17023;

    @InterfaceC7851a
    public static final int ERROR_INVALID_CREDENTIAL = 17004;

    @InterfaceC7851a
    public static final int ERROR_INVALID_CUSTOM_TOKEN = 17000;

    @InterfaceC7851a
    public static final int ERROR_INVALID_EMAIL = 17008;

    @InterfaceC7851a
    public static final int ERROR_INVALID_USER_TOKEN = 17017;

    @InterfaceC7851a
    public static final int ERROR_NETWORK_REQUEST_FAILED = 17020;

    @InterfaceC7851a
    public static final int ERROR_NO_SIGNED_IN_USER = 17495;

    @InterfaceC7851a
    public static final int ERROR_NO_SUCH_PROVIDER = 17016;

    @InterfaceC7851a
    public static final int ERROR_OPERATION_NOT_ALLOWED = 17006;

    @InterfaceC7851a
    public static final int ERROR_PROVIDER_ALREADY_LINKED = 17015;

    @InterfaceC7851a
    public static final int ERROR_REQUIRES_RECENT_LOGIN = 17014;

    @InterfaceC7851a
    public static final int ERROR_TOO_MANY_REQUESTS = 17010;

    @InterfaceC7851a
    public static final int ERROR_USER_DISABLED = 17005;

    @InterfaceC7851a
    public static final int ERROR_USER_MISMATCH = 17024;

    @InterfaceC7851a
    public static final int ERROR_USER_NOT_FOUND = 17011;

    @InterfaceC7851a
    public static final int ERROR_USER_TOKEN_EXPIRED = 17021;

    @InterfaceC7851a
    public static final int ERROR_WEAK_PASSWORD = 17026;

    @InterfaceC7851a
    public static final int ERROR_WRONG_PASSWORD = 17009;
    private int errorCode;

    public FirebaseError(int i7) {
        this.errorCode = i7;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
