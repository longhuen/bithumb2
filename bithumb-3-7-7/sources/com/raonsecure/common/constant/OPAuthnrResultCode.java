package com.raonsecure.common.constant;

/* JADX INFO: loaded from: classes4.dex */
public class OPAuthnrResultCode {
    public static final String PAT_ERR_AUTHFAIL = "EPAT100";
    public static final String PAT_ERR_AUTHFINISH = "EPAT108";
    public static final String PAT_ERR_AUTHINPUT = "EPAT106";
    public static final String PAT_ERR_AUTHSTART = "EPAT107";
    public static final String PAT_ERR_COMPARE = "EPAT101";
    public static final String PAT_ERR_HIDEMSG = "EPAT199";
    public static final String PAT_ERR_REGINPUT = "EPAT104";
    public static final String PAT_ERR_REGREINPUT = "EPAT105";
    public static final String PAT_ERR_TOOSHORT = "EPAT102";
    public static final String PAT_ERR_TOOSIMPLE = "EPAT103";
    public static final String PAT_ERR_UNKNOWN = "EPAT999";
    public static final String PIN_ERR_AUTHFAIL = "EPIN100";
    public static final String PIN_ERR_AUTHFINISH = "EPIN108";
    public static final String PIN_ERR_AUTHINPUT = "EPIN106";
    public static final String PIN_ERR_AUTHSTART = "EPIN107";
    public static final String PIN_ERR_COMPARE = "EPIN101";
    public static final String PIN_ERR_CONSECUTIVENUMBER = "EPIN102";
    public static final String PIN_ERR_HIDEMSG = "EPIN199";
    public static final String PIN_ERR_REGINPUT = "EPIN104";
    public static final String PIN_ERR_REGREINPUT = "EPIN105";
    public static final String PIN_ERR_REPEATEDNUMBER = "EPIN103";
    public static final String PIN_ERR_UNKNOWN = "EPIN999";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f122089f = "EPIN";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f122090x = "EPAT";

    public static String m(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'E');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 18);
        }
        return new String(cArr);
    }
}
