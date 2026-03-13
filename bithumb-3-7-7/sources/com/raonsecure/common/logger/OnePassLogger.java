package com.raonsecure.common.logger;

import android.util.Log;
import com.raonsecure.common.pat_t;
import org.apache.commons.lang3.k;
import org.apache.log4j.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class OnePassLogger {
    static final String TAG = "OnePass";
    private static Logger mLogger;

    public static void SetLogger() {
        mLogger = Logger.getLogger(OPLoggerProperty.LOGGER_NAME);
    }

    public static void a(String str) {
        if (OPLoggerManager.GetIsWritableLog()) {
            while (str.length() > 0) {
                if (str.length() <= 4000) {
                    Log.println(7, TAG, str);
                    if (OPLoggerManager.GetIsCollectLog()) {
                        mLogger.fatal(str);
                        return;
                    }
                    return;
                }
                Log.println(7, TAG, str.substring(0, 4000));
                str = str.substring(4000);
                if (OPLoggerManager.GetIsCollectLog()) {
                    mLogger.fatal(str);
                }
            }
        }
    }

    public static String buildLogMsg(String str, String str2, String str3) {
        return str + RSLogger.m("RnR") + str2 + pat_t.m("\u0015}") + RSLogger.m("RjR") + str3;
    }

    public static void d(String str, String str2, String str3) {
        if (OPLoggerManager.GetIsWritableLog()) {
            while (true) {
                if (str3.length() > 0) {
                    if (str3.length() <= 4000) {
                        Log.d(TAG, buildLogMsg(str, str2, str3));
                        break;
                    } else {
                        Log.d(TAG, buildLogMsg(str, str2, str3.substring(0, 4000)));
                        str3 = str3.substring(4000);
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.debug(buildLogMsg(str, str2, str3));
        }
    }

    public static void e(String str, String str2, String str3) {
        if (OPLoggerManager.GetIsWritableLog()) {
            while (true) {
                if (str3.length() > 0) {
                    if (str3.length() <= 4000) {
                        Log.e(TAG, buildLogMsg(str, str2, str3));
                        break;
                    } else {
                        Log.e(TAG, buildLogMsg(str, str2, str3.substring(0, 4000)));
                        str3 = str3.substring(4000);
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.error(buildLogMsg(str, str2, str3));
        }
    }

    public static char forDigit(int i7, int i8) {
        if (i7 >= i8 || i7 < 0 || i8 < 2 || i8 > 36) {
            return (char) 0;
        }
        return (char) (i7 < 10 ? i7 + 48 : i7 + 87);
    }

    public static void i(String str, String str2, String str3) {
        if (OPLoggerManager.GetIsWritableLog()) {
            while (true) {
                if (str3.length() > 0) {
                    if (str3.length() <= 4000) {
                        Log.i(TAG, buildLogMsg(str, str2, str3));
                        break;
                    } else {
                        Log.i(TAG, buildLogMsg(str, str2, str3.substring(0, 4000)));
                        str3 = str3.substring(4000);
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.info(buildLogMsg(str, str2, str3));
        }
    }

    public static boolean isISOControl(char c7) {
        if (c7 <= 159) {
            return c7 <= 31 || c7 >= 127;
        }
        return false;
    }

    public static void printHex(String str, String str2, String str3, byte[] bArr) {
        if (OPLoggerManager.GetIsWritableLog()) {
            StringBuilder sbInsert = new StringBuilder().insert(0, RSLogger.m(")"));
            sbInsert.append(str3);
            sbInsert.append(pat_t.m("`t"));
            sbInsert.append(bArr.length);
            sbInsert.append(RSLogger.m("R2\u000b$\u0017"));
            String strBuildLogMsg = buildLogMsg(str, str2, sbInsert.toString());
            Log.i(TAG, strBuildLogMsg);
            if (OPLoggerManager.GetIsCollectLog()) {
                mLogger.info(strBuildLogMsg);
            }
            printHex(bArr);
        }
    }

    public static void v(String str) {
        if (OPLoggerManager.GetIsWritableLog()) {
            Log.v(TAG, str);
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.trace(str);
        }
    }

    public static void w(String str, String str2, String str3) {
        if (OPLoggerManager.GetIsWritableLog()) {
            while (true) {
                if (str3.length() > 0) {
                    if (str3.length() <= 4000) {
                        Log.w(TAG, buildLogMsg(str, str2, str3));
                        break;
                    } else {
                        Log.w(TAG, buildLogMsg(str, str2, str3.substring(0, 4000)));
                        str3 = str3.substring(4000);
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.warn(buildLogMsg(str, str2, str3));
        }
    }

    public static void v(String str, String str2) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            Log.v(str, str2);
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.trace(str2);
        }
    }

    public static void printHex(String str, String str2, String str3, String str4, byte[] bArr) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m("\u000f"));
            sbInsert.append(str4);
            sbInsert.append(RSLogger.m("\rR"));
            sbInsert.append(bArr.length);
            sbInsert.append(pat_t.m("t_-I1"));
            String strBuildLogMsg = buildLogMsg(str2, str3, sbInsert.toString());
            Log.i(str, strBuildLogMsg);
            if (OPLoggerManager.GetIsCollectLog()) {
                mLogger.info(strBuildLogMsg);
            }
            printHex(bArr);
        }
    }

    public static void d(String str, String str2, String str3, String str4) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            while (true) {
                if (str4.length() > 0) {
                    if (str4.length() > 4000) {
                        Log.d(str, buildLogMsg(str2, str3, str4.substring(0, 4000)));
                        str4 = str4.substring(4000);
                    } else {
                        Log.d(str, buildLogMsg(str2, str3, str4));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.debug(buildLogMsg(str2, str3, str4));
        }
    }

    public static void e(String str, String str2, String str3, String str4) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            while (true) {
                if (str4.length() > 0) {
                    if (str4.length() > 4000) {
                        Log.e(str, buildLogMsg(str2, str3, str4.substring(0, 4000)));
                        str4 = str4.substring(4000);
                    } else {
                        Log.e(str, buildLogMsg(str2, str3, str4));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.error(buildLogMsg(str2, str3, str4));
        }
    }

    public static void i(String str, String str2, String str3, String str4) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            while (true) {
                if (str4.length() > 0) {
                    if (str4.length() > 4000) {
                        Log.i(str, buildLogMsg(str2, str3, str4.substring(0, 4000)));
                        str4 = str4.substring(4000);
                    } else {
                        Log.i(str, buildLogMsg(str2, str3, str4));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.info(buildLogMsg(str2, str3, str4));
        }
    }

    public static void w(String str, String str2, String str3, String str4) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            while (true) {
                if (str4.length() > 0) {
                    if (str4.length() > 4000) {
                        Log.w(str, buildLogMsg(str2, str3, str4.substring(0, 4000)));
                        str4 = str4.substring(4000);
                    } else {
                        Log.w(str, buildLogMsg(str2, str3, str4));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.warn(buildLogMsg(str2, str3, str4));
        }
    }

    public static void a(String str, String str2, String str3) {
        if (OPLoggerManager.GetIsWritableLog()) {
            while (true) {
                if (str3.length() > 0) {
                    if (str3.length() > 4000) {
                        Log.println(7, TAG, buildLogMsg(str, str2, str3.substring(0, 4000)));
                        str3 = str3.substring(4000);
                    } else {
                        Log.println(7, TAG, buildLogMsg(str, str2, str3));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.fatal(str3);
        }
    }

    public static void printHex(byte[] bArr) {
        int length = bArr.length;
        int i7 = length / 16;
        Log.i(TAG, RSLogger.m("LpB`R`CpBbR`ApBdR`GpBfR`EpBhR`KpC`RaCpCbRaApCdRaGpRpR`CbAdGfEhK1\u00103\u00165\u0014"));
        Log.i(TAG, pat_t.m("j\u001di\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u001dt\u001dt\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i"));
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.info(RSLogger.m("LpB`R`CpBbR`ApBdR`GpBfR`EpBhR`KpC`RaCpCbRaApCdRaGpRpR`CbAdGfEhK1\u00103\u00165\u0014"));
            mLogger.info(pat_t.m("j\u001di\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u001dt\u001dt\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i\u0000i"));
        }
        for (int i8 = 0; i8 <= i7; i8++) {
            StringBuffer stringBuffer = new StringBuffer(83);
            int i9 = i8 * 16;
            int i10 = 16;
            int iMin = Math.min(16, length - i9);
            int i11 = 0;
            while (i11 < iMin) {
                int i12 = i9 + i11;
                char cForDigit = forDigit((bArr[i12] >> 4) & 15, 16);
                char cForDigit2 = forDigit(bArr[i12] & 15, 16);
                stringBuffer.append(Character.toUpperCase(cForDigit));
                stringBuffer.append(Character.toUpperCase(cForDigit2));
                i11++;
                stringBuffer.append(':');
            }
            while (i10 >= iMin) {
                i10--;
                stringBuffer.append(RSLogger.m("RpR"));
            }
            for (int i13 = 0; i13 < iMin; i13++) {
                int i14 = i9 + i13;
                if (isISOControl((char) bArr[i14])) {
                    stringBuffer.append(k.f151057a);
                } else {
                    stringBuffer.append((char) bArr[i14]);
                }
            }
            StringBuilder sbInsert = new StringBuilder().insert(0, pat_t.m("\u0003t"));
            sbInsert.append((Object) stringBuffer);
            Log.i(TAG, sbInsert.toString());
            if (OPLoggerManager.GetIsCollectLog()) {
                Logger logger = mLogger;
                StringBuilder sbInsert2 = new StringBuilder().insert(0, RSLogger.m("nR"));
                sbInsert2.append((Object) stringBuffer);
                logger.info(sbInsert2.toString());
            }
        }
    }

    public static void a(String str, String str2, String str3, String str4) {
        if (OPLoggerManager.GetIsWritableLog(str)) {
            while (true) {
                if (str4.length() > 0) {
                    if (str4.length() > 4000) {
                        Log.println(7, str, buildLogMsg(str2, str3, str4.substring(0, 4000)));
                        str4 = str4.substring(4000);
                    } else {
                        Log.println(7, str, buildLogMsg(str2, str3, str4));
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.fatal(str4);
        }
    }

    public static void printHex(String str, byte[] bArr) {
        int length = bArr.length;
        int i7 = length / 16;
        Log.i(str, pat_t.m("j\u001dd\rt\re\u001dd\u000ft\rg\u001dd\tt\ra\u001dd\u000bt\rc\u001dd\u0005t\rm\u001de\rt\fe\u001de\u000ft\fg\u001de\tt\fa\u001dt\u001dt\re\u000fg\ta\u000bc\u0005m\\6^0X2"));
        Log.i(str, RSLogger.m("LpOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOpRpRmOmOmOmOmOmOmOmO"));
        if (OPLoggerManager.GetIsCollectLog()) {
            mLogger.info(pat_t.m("j\u001dd\rt\re\u001dd\u000ft\rg\u001dd\tt\ra\u001dd\u000bt\rc\u001dd\u0005t\rm\u001de\rt\fe\u001de\u000ft\fg\u001de\tt\fa\u001dt\u001dt\re\u000fg\ta\u000bc\u0005m\\6^0X2"));
            mLogger.info(RSLogger.m("LpOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOmOpRpRmOmOmOmOmOmOmOmO"));
        }
        for (int i8 = 0; i8 <= i7; i8++) {
            StringBuffer stringBuffer = new StringBuffer(83);
            int i9 = i8 * 16;
            int i10 = 16;
            int iMin = Math.min(16, length - i9);
            int i11 = 0;
            while (i11 < iMin) {
                int i12 = i9 + i11;
                char cForDigit = forDigit((bArr[i12] >> 4) & 15, 16);
                char cForDigit2 = forDigit(bArr[i12] & 15, 16);
                stringBuffer.append(Character.toUpperCase(cForDigit));
                stringBuffer.append(Character.toUpperCase(cForDigit2));
                i11++;
                stringBuffer.append(':');
            }
            while (i10 >= iMin) {
                i10--;
                stringBuffer.append(pat_t.m("t\u001dt"));
            }
            for (int i13 = 0; i13 < iMin; i13++) {
                int i14 = i9 + i13;
                if (isISOControl((char) bArr[i14])) {
                    stringBuffer.append(k.f151057a);
                } else {
                    stringBuffer.append((char) bArr[i14]);
                }
            }
            StringBuilder sbInsert = new StringBuilder().insert(0, RSLogger.m("nR"));
            sbInsert.append((Object) stringBuffer);
            Log.i(str, sbInsert.toString());
            if (OPLoggerManager.GetIsCollectLog()) {
                Logger logger = mLogger;
                StringBuilder sbInsert2 = new StringBuilder().insert(0, pat_t.m("\u0003t"));
                sbInsert2.append((Object) stringBuffer);
                logger.info(sbInsert2.toString());
            }
        }
    }
}
