package org.spongycastle.util;

import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes6.dex */
public class IPAddress {
    private static boolean isMaskValue(String str, int i7) {
        try {
            int i8 = Integer.parseInt(str);
            return i8 >= 0 && i8 <= i7;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean isValid(String str) {
        return isValidIPv4(str) || isValidIPv6(str);
    }

    public static boolean isValidIPv4(String str) {
        int iIndexOf;
        int i7;
        if (str.length() == 0) {
            return false;
        }
        String str2 = str + ".";
        int i8 = 0;
        int i9 = 0;
        while (i8 < str2.length() && (iIndexOf = str2.indexOf(46, i8)) > i8) {
            if (i9 == 4) {
                return false;
            }
            try {
                i7 = Integer.parseInt(str2.substring(i8, iIndexOf));
            } catch (NumberFormatException unused) {
            }
            if (i7 < 0 || i7 > 255) {
                return false;
            }
            i8 = iIndexOf + 1;
            i9++;
        }
        return i9 == 4;
    }

    public static boolean isValidIPv4WithNetmask(String str) {
        int iIndexOf = str.indexOf(RemoteSettings.FORWARD_SLASH_STRING);
        String strSubstring = str.substring(iIndexOf + 1);
        if (iIndexOf <= 0 || !isValidIPv4(str.substring(0, iIndexOf))) {
            return false;
        }
        return isValidIPv4(strSubstring) || isMaskValue(strSubstring, 32);
    }

    public static boolean isValidIPv6(String str) {
        int iIndexOf;
        int i7;
        if (str.length() == 0) {
            return false;
        }
        String str2 = str + ":";
        int i8 = 0;
        int i9 = 0;
        boolean z7 = false;
        while (i8 < str2.length() && (iIndexOf = str2.indexOf(58, i8)) >= i8) {
            if (i9 == 8) {
                return false;
            }
            if (i8 != iIndexOf) {
                String strSubstring = str2.substring(i8, iIndexOf);
                if (iIndexOf != str2.length() - 1 || strSubstring.indexOf(46) <= 0) {
                    try {
                        i7 = Integer.parseInt(str2.substring(i8, iIndexOf), 16);
                    } catch (NumberFormatException unused) {
                    }
                    if (i7 < 0 || i7 > 65535) {
                        return false;
                    }
                } else {
                    if (!isValidIPv4(strSubstring)) {
                        return false;
                    }
                    i9++;
                }
            } else {
                if (iIndexOf != 1 && iIndexOf != str2.length() - 1 && z7) {
                    return false;
                }
                z7 = true;
            }
            i8 = iIndexOf + 1;
            i9++;
        }
        return i9 == 8 || z7;
    }

    public static boolean isValidIPv6WithNetmask(String str) {
        int iIndexOf = str.indexOf(RemoteSettings.FORWARD_SLASH_STRING);
        String strSubstring = str.substring(iIndexOf + 1);
        if (iIndexOf <= 0 || !isValidIPv6(str.substring(0, iIndexOf))) {
            return false;
        }
        return isValidIPv6(strSubstring) || isMaskValue(strSubstring, 128);
    }

    public static boolean isValidWithNetMask(String str) {
        return isValidIPv4WithNetmask(str) || isValidIPv6WithNetmask(str);
    }
}
