package com.softsecurity.transkey;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.EditText;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import kotlin.w0;

/* JADX INFO: loaded from: classes5.dex */
public class U {
    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        int i7 = 0;
        while (i7 < bArr.length) {
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.util.c.c("l"));
            sbInsert.append(Integer.toHexString(bArr[i7] & w0.f144910d));
            i7++;
            stringBuffer.append(sbInsert.toString().substring(r3.length() - 2));
        }
        return stringBuffer.toString();
    }

    public static float b(float f7, Context context) {
        return f7 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static int[][] c(LinkedHashMap<Integer, Integer> linkedHashMap) {
        if (linkedHashMap == null) {
            return (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 0);
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, linkedHashMap.size(), 2);
        int i7 = 0;
        for (Map.Entry<Integer, Integer> entry : linkedHashMap.entrySet()) {
            iArr[i7][0] = entry.getKey().intValue();
            i7++;
            iArr[i7][1] = entry.getValue().intValue();
        }
        return iArr;
    }

    public static float d(float f7, Context context) {
        return f7 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static byte[] e(byte[] bArr, int i7, int i8) {
        int i9 = i8 - i7;
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return bArr2;
    }

    public static byte[] f(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 * 2;
            bArr[i7] = (byte) Integer.parseInt(str.substring(i8, i8 + 2), 16);
        }
        return bArr;
    }

    private static /* synthetic */ int g(String str, Context context) {
        return context.getSharedPreferences(com.softsecurity.transkey.util.c.c("L\bS=O/J9X\u0003Q.D:"), 0).getInt(str, -1);
    }

    public static ArrayList<Integer> h(Context context) {
        ArrayList<Integer> arrayListK = k(com.softsecurity.transkey.util.c.c("E)L1X\u0003O)L>D."), context);
        return arrayListK == null ? new ArrayList<>() : arrayListK;
    }

    public static ArrayList<Integer> i(Context context, int i7) {
        ArrayList<Integer> arrayListK = i7 == g(com.softsecurity.transkey.util.c.c("8T1L%~/X1C3M\u0003R5[9"), context) ? k(C6919x.a("v,\u007f4k\u0006a \u007f;}5"), context) : null;
        return arrayListK == null ? new ArrayList<>() : arrayListK;
    }

    public static ArrayList<Integer> j(Context context) {
        ArrayList<Integer> arrayListK = k(C6919x.a("v,\u007f4k\u0006f<j-"), context);
        return arrayListK == null ? new ArrayList<>() : arrayListK;
    }

    public static ArrayList<Integer> k(String str, Context context) {
        StringTokenizer stringTokenizer = new StringTokenizer(context.getSharedPreferences(C6919x.a("\u007f\r`8|*y<k\u0006b+w?"), 0).getString(str, ""), com.softsecurity.transkey.util.c.c("p"));
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(Integer.valueOf(Integer.parseInt(stringTokenizer.nextToken())));
        }
        return arrayList;
    }

    public static void l(Context context, List<Integer> list) {
        o(com.softsecurity.transkey.util.c.c("E)L1X\u0003O)L>D."), context, list);
    }

    public static void m(Context context, List<Integer> list, int i7) {
        o(com.softsecurity.transkey.util.c.c("E)L1X\u0003R%L>N0"), context, list);
        p(C6919x.a("=g4\u007f M*k4p6~\u0006a0h<"), context, i7);
    }

    public static void n(Context context, List<Integer> list) {
        o(C6919x.a("v,\u007f4k\u0006f<j-"), context, list);
    }

    public static void o(String str, Context context, List<Integer> list) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(com.softsecurity.transkey.util.c.c("L\bS=O/J9X\u0003Q.D:"), 0);
        String string = "";
        for (Integer num : list) {
            StringBuilder sbInsert = new StringBuilder().insert(0, string);
            sbInsert.append(num);
            sbInsert.append(C6919x.a("u"));
            string = sbInsert.toString();
        }
        sharedPreferences.edit();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, string);
        editorEdit.commit();
    }

    public static void p(String str, Context context, int i7) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(C6919x.a("\u007f\r`8|*y<k\u0006b+w?"), 0).edit();
        editorEdit.putInt(str, i7);
        editorEdit.commit();
    }

    public static void q(EditText editText, String str) {
        int i7;
        if (editText == null || str == null) {
            return;
        }
        String lowerCase = str.toLowerCase();
        int length = lowerCase.length();
        if (lowerCase.endsWith(com.softsecurity.transkey.util.c.c("Q$"))) {
            length = lowerCase.indexOf(C6919x.a("b!"));
            i7 = 0;
        } else if (lowerCase.endsWith(com.softsecurity.transkey.util.c.c("E,"))) {
            length = lowerCase.indexOf(C6919x.a("v)"));
            i7 = 1;
        } else {
            if (lowerCase.endsWith(com.softsecurity.transkey.util.c.c("R,"))) {
                length = lowerCase.indexOf(C6919x.a("a)"));
            }
            i7 = 2;
        }
        float f7 = Float.parseFloat(lowerCase.substring(0, length));
        if (f7 > 0.0f) {
            editText.setTextSize(i7, f7);
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void r(Context context, int i7, int i8) {
        if (i7 < -1) {
            i7 = -1;
        }
        if (i7 > 255) {
            i7 = 255;
        }
        if (i8 < 0) {
            i8 = 0;
        }
        Vibrator vibrator = (Vibrator) context.getSystemService(C6919x.a("d0p+s-}+"));
        if (vibrator == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createOneShot(i8, i7));
        } else {
            vibrator.vibrate(i7);
        }
    }
}
