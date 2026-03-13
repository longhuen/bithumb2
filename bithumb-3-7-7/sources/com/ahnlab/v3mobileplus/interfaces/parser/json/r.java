package com.ahnlab.v3mobileplus.interfaces.parser.json;

import com.btckorea.bithumb.native_.presentation.wallet.fragment.WalletHistoryDepositDetailFragment;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
class r {
    r() {
    }

    private static boolean a(String str, int i7) {
        return i7 < str.length() && str.charAt(i7) >= '0' && str.charAt(i7) <= '9';
    }

    private static boolean b(String str) {
        return str.indexOf(46) > -1 || str.indexOf(101) > -1 || str.indexOf(69) > -1 || "-0".equals(str);
    }

    static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return d(str, str.charAt(0) == '-' ? 1 : 0);
    }

    private static boolean d(String str, int i7) {
        if (i7 >= str.length()) {
            return false;
        }
        if (str.charAt(i7) == '.') {
            i7++;
        }
        return a(str, i7);
    }

    private static String e(String str) {
        if (str.equals(WalletHistoryDepositDetailFragment.f84427V4)) {
            return str;
        }
        int i7 = str.charAt(0) == '-' ? 1 : 0;
        for (int i8 = i7; i8 < str.length(); i8++) {
            if (str.charAt(i8) != '0') {
                return i7 != 0 ? WalletHistoryDepositDetailFragment.f84427V4.concat(str.substring(i8)) : str.substring(i8);
            }
        }
        return i7 != 0 ? "-0" : "0";
    }

    static Number f(String str) throws NumberFormatException {
        String str2;
        if (str.startsWith(".")) {
            str2 = "0" + str;
        } else {
            str2 = str;
        }
        if (str2.startsWith("-.")) {
            str2 = "-0." + str2.substring(2);
        }
        char cCharAt = str2.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            throw new NumberFormatException("val [" + str + "] is not a valid number.");
        }
        if (b(str2)) {
            try {
                try {
                    BigDecimal bigDecimal = new BigDecimal(str2);
                    return (cCharAt == '-' && BigDecimal.ZERO.compareTo(bigDecimal) == 0) ? Double.valueOf(-0.0d) : bigDecimal;
                } catch (NumberFormatException unused) {
                    throw new NumberFormatException("val [" + str + "] is not a valid number.");
                }
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            } catch (NumberFormatException unused2) {
                Double dValueOf = Double.valueOf(str2);
                if (!dValueOf.isNaN() && !dValueOf.isInfinite()) {
                    return dValueOf;
                }
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        String strE = e(str);
        char cCharAt2 = strE.charAt(0);
        if (cCharAt2 == '0' && strE.length() > 1) {
            char cCharAt3 = strE.charAt(1);
            if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        } else if (cCharAt2 == '-' && strE.length() > 2) {
            char cCharAt4 = strE.charAt(1);
            char cCharAt5 = strE.charAt(2);
            if (cCharAt4 == '0' && cCharAt5 >= '0' && cCharAt5 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        BigInteger bigInteger = new BigInteger(strE);
        return bigInteger.bitLength() <= 31 ? Integer.valueOf(bigInteger.intValue()) : bigInteger.bitLength() <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
    }
}
