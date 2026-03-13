package com.raonsecure.license;

import android.util.Log;
import org.apache.commons.lang3.k;

/* JADX INFO: loaded from: classes4.dex */
public final class RSLLog {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static /* synthetic */ boolean f122201H = false;
    public static final String LOGKEY = "RSL";
    private static /* synthetic */ RSLLog anyValidIdentifierName = new RSLLog();

    private /* synthetic */ RSLLog() {
    }

    private static /* synthetic */ char anyValidIdentifierName(int i7, int i8) {
        if (i7 >= i8 || i7 < 0 || i8 < 2 || i8 > 36) {
            return (char) 0;
        }
        return (char) (i7 < 10 ? i7 + 48 : i7 + 87);
    }

    public static void d(String str, String str2) {
        if (f122201H) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f122201H) {
            Log.e(str, str2);
        }
    }

    public static RSLLog getInstance() {
        return anyValidIdentifierName;
    }

    public static void i(String str, String str2) {
        if (f122201H) {
            Log.i(str, str2);
        }
    }

    public static boolean isFLAG() {
        return f122201H;
    }

    public static void printHex(String str, byte[] bArr) {
        if (f122201H) {
            if (bArr == null) {
                StringBuilder sbInsert = new StringBuilder().insert(0, d.C("\n)o"));
                sbInsert.append(str);
                sbInsert.append(d.C("i)]gD|@)]z\u0014gAeX(\u0015"));
                Log.i(LOGKEY, sbInsert.toString());
            }
            if (str != null) {
                StringBuilder sbInsert2 = new StringBuilder().insert(0, d.C("\n)o"));
                sbInsert2.append(str);
                sbInsert2.append(d.C("T\u0014"));
                sbInsert2.append(bArr.length);
                sbInsert2.append(d.C("kM}Q"));
                Log.i(LOGKEY, sbInsert2.toString());
                anyValidIdentifierName(bArr);
            }
        }
    }

    public static void printStackTrace(Exception exc) {
        printStackTrace(null, exc);
    }

    public static void setFLAG(boolean z7) {
        f122201H = z7;
    }

    public static void v(String str, String str2) {
        if (f122201H) {
            Log.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (f122201H) {
            Log.w(str, str2);
        }
    }

    private static /* synthetic */ boolean anyValidIdentifierName(char c7) {
        if (c7 <= 159) {
            return c7 <= 31 || c7 >= 127;
        }
        return false;
    }

    public static void printStackTrace(String str, Exception exc) {
        String string;
        if (f122201H) {
            if (str == null) {
                string = "";
            } else {
                StringBuilder sbInsert = new StringBuilder().insert(0, d.C("o"));
                sbInsert.append(str);
                sbInsert.append(d.C("T\u0014"));
                string = sbInsert.toString();
            }
            StringBuilder sbInsert2 = new StringBuilder().insert(0, string);
            sbInsert2.append(d.C("JU|GlP)Vp\u0014"));
            sbInsert2.append(exc.toString());
            sbInsert2.append(d.C("3\u0014"));
            sbInsert2.append(exc.getMessage());
            Log.i(LOGKEY, sbInsert2.toString());
            StackTraceElement[] stackTrace = exc.getStackTrace();
            int length = stackTrace.length;
            int i7 = 0;
            while (i7 < length) {
                StackTraceElement stackTraceElement = stackTrace[i7];
                StringBuilder sbInsert3 = new StringBuilder().insert(0, string);
                sbInsert3.append(d.C("\u0000U}\u0014"));
                sbInsert3.append(stackTraceElement.getClassName());
                sbInsert3.append(d.C("\u001a"));
                sbInsert3.append(stackTraceElement.getMethodName());
                sbInsert3.append(d.C("\u001c"));
                sbInsert3.append(stackTraceElement.getFileName());
                sbInsert3.append(d.C("\u000e"));
                sbInsert3.append(stackTraceElement.getLineNumber());
                i7++;
                sbInsert3.append(d.C("\u001d"));
                Log.i(LOGKEY, sbInsert3.toString());
            }
        }
    }

    private static /* synthetic */ void anyValidIdentifierName(byte[] bArr) {
        if (f122201H) {
            int length = bArr.length;
            int i7 = length / 16;
            Log.i(LOGKEY, d.C("\n)\u00049\u00149\u0005)\u0004;\u00149\u0007)\u0004=\u00149\u0001)\u0004?\u00149\u0003)\u00041\u00149\r)\u00059\u00148\u0005)\u0005;\u00148\u0007)\u0005=\u00148\u0001)\u0014)\u00149\u0005;\u0007=\u0001?\u00031\rhVjPlR"));
            Log.i(LOGKEY, d.C("\n)\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t4\t)\u0014)\u00144\t4\t4\t4\t4\t4\t4\t4\t"));
            int i8 = 0;
            while (i8 <= i7) {
                StringBuffer stringBuffer = new StringBuffer(83);
                int i9 = i8 * 16;
                int i10 = 16;
                int iMin = Math.min(16, length - i9);
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = i9 + i11;
                    char cAnyValidIdentifierName = anyValidIdentifierName((bArr[i12] >> 4) & 15, 16);
                    char cAnyValidIdentifierName2 = anyValidIdentifierName(bArr[i12] & 15, 16);
                    stringBuffer.append(Character.toUpperCase(cAnyValidIdentifierName));
                    stringBuffer.append(Character.toUpperCase(cAnyValidIdentifierName2));
                    i11++;
                    stringBuffer.append(':');
                }
                while (i10 >= iMin) {
                    i10--;
                    stringBuffer.append(d.C("\u0014)\u0014"));
                }
                for (int i13 = 0; i13 < iMin; i13++) {
                    int i14 = i9 + i13;
                    if (anyValidIdentifierName((char) bArr[i14])) {
                        stringBuffer.append(k.f151057a);
                    } else {
                        stringBuffer.append((char) bArr[i14]);
                    }
                }
                StringBuilder sbInsert = new StringBuilder().insert(0, d.C("7\u0014"));
                i8++;
                sbInsert.append((Object) stringBuffer);
                Log.i(LOGKEY, sbInsert.toString());
            }
        }
    }

    public static void v(String str) {
        v(LOGKEY, str);
    }
}
