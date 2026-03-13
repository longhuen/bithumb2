package com.raonsecure.common.logger;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public class RSLogger {
    private static Context mContext;
    private static OPLoggerManager mOPLoggerManager;
    private static RSLogger mRsLoger;
    private static String mTag;

    public static RSLogger getInstance(String str) {
        if (mRsLoger == null) {
            mRsLoger = new RSLogger();
        }
        mOPLoggerManager = OPLoggerManager.getInstance(str);
        mTag = str;
        return mRsLoger;
    }

    public static String m(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'r');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'P');
        }
        return new String(cArr);
    }

    public void a(String str, String str2, String str3) {
        OnePassLogger.a(mTag, str, str2, str3);
    }

    public void d(String str, String str2, String str3) {
        OnePassLogger.d(mTag, str, str2, str3);
    }

    public void e(String str, String str2, String str3) {
        OnePassLogger.e(mTag, str, str2, str3);
    }

    public void i(String str, String str2, String str3) {
        OnePassLogger.i(mTag, str, str2, str3);
    }

    public void printHex(String str, String str2, String str3, byte[] bArr) {
        OnePassLogger.printHex(mTag, str, str2, str3, bArr);
    }

    public void sendLogFile(Handler handler) {
        mOPLoggerManager.sendLogFile(handler);
    }

    public void setConstraint(boolean z7) {
        mOPLoggerManager.setConstraint(z7);
    }

    public void setInitEmail(String str, int i7, String str2, String str3, String str4, String str5) {
        mOPLoggerManager.setInitEMailLog(str, i7, str2, str3, str4, str5);
    }

    public void setInitServer(int i7, String str, String str2, String str3, String str4, String str5, String str6) {
        mOPLoggerManager.setInitServerLog(i7, str, str2, str3, str4, str5, str6);
    }

    public void setIsWritableLog(boolean z7) {
        OPLoggerManager.SetIsWritableLog(z7, mTag);
    }

    public void setTag(String str) {
        mTag = str;
    }

    public void v(String str) {
        OnePassLogger.v(mTag, str);
    }

    public void w(String str, String str2, String str3) {
        OnePassLogger.w(mTag, str, str2, str3);
    }

    public static RSLogger getInstance(Context context, String str) {
        if (mRsLoger == null) {
            mRsLoger = new RSLogger();
        }
        mOPLoggerManager = OPLoggerManager.getInstance(context, str);
        mContext = context;
        mTag = str;
        return mRsLoger;
    }
}
