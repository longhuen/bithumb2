package com.google.zxing.client.android;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f103537a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f103538b = Pattern.compile(",");

    private e() {
    }

    public static Map<com.google.zxing.d, Object> a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.d.class);
        for (com.google.zxing.d dVar : com.google.zxing.d.values()) {
            if (dVar != com.google.zxing.d.CHARACTER_SET && dVar != com.google.zxing.d.NEED_RESULT_POINT_CALLBACK && dVar != com.google.zxing.d.POSSIBLE_FORMATS) {
                String strName = dVar.name();
                if (extras.containsKey(strName)) {
                    if (dVar.a().equals(Void.class)) {
                        enumMap.put(dVar, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (dVar.a().isInstance(obj)) {
                            enumMap.put(dVar, obj);
                        } else {
                            Log.w(f103537a, "Ignoring hint " + dVar + " because it is not assignable from " + obj);
                        }
                    }
                }
            }
        }
        Log.i(f103537a, "Hints from the Intent: " + enumMap);
        return enumMap;
    }

    static Map<com.google.zxing.d, ?> b(Uri uri) {
        String strSubstring;
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null || encodedQuery.isEmpty()) {
            return null;
        }
        Map<String, String> mapC = c(encodedQuery);
        EnumMap enumMap = new EnumMap(com.google.zxing.d.class);
        for (com.google.zxing.d dVar : com.google.zxing.d.values()) {
            if (dVar != com.google.zxing.d.CHARACTER_SET && dVar != com.google.zxing.d.NEED_RESULT_POINT_CALLBACK && dVar != com.google.zxing.d.POSSIBLE_FORMATS && (strSubstring = mapC.get(dVar.name())) != null) {
                if (dVar.a().equals(Object.class)) {
                    enumMap.put(dVar, strSubstring);
                } else if (dVar.a().equals(Void.class)) {
                    enumMap.put(dVar, Boolean.TRUE);
                } else if (dVar.a().equals(String.class)) {
                    enumMap.put(dVar, strSubstring);
                } else if (dVar.a().equals(Boolean.class)) {
                    if (strSubstring.isEmpty()) {
                        enumMap.put(dVar, Boolean.TRUE);
                    } else if ("0".equals(strSubstring) || "false".equalsIgnoreCase(strSubstring) || "no".equalsIgnoreCase(strSubstring)) {
                        enumMap.put(dVar, Boolean.FALSE);
                    } else {
                        enumMap.put(dVar, Boolean.TRUE);
                    }
                } else if (dVar.a().equals(int[].class)) {
                    if (!strSubstring.isEmpty() && strSubstring.charAt(strSubstring.length() - 1) == ',') {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    String[] strArrSplit = f103538b.split(strSubstring);
                    int[] iArr = new int[strArrSplit.length];
                    for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                        try {
                            iArr[i7] = Integer.parseInt(strArrSplit[i7]);
                        } catch (NumberFormatException unused) {
                            Log.w(f103537a, "Skipping array of integers hint " + dVar + " due to invalid numeric value: '" + strArrSplit[i7] + '\'');
                            iArr = null;
                        }
                    }
                    if (iArr != null) {
                        enumMap.put(dVar, iArr);
                    }
                } else {
                    Log.w(f103537a, "Unsupported hint type '" + dVar + "' of type " + dVar.a());
                }
            }
        }
        Log.i(f103537a, "Hints from the URI: " + enumMap);
        return enumMap;
    }

    private static Map<String, String> c(String str) {
        String strDecode;
        HashMap map = new HashMap();
        int i7 = 0;
        while (true) {
            if (i7 >= str.length()) {
                break;
            }
            if (str.charAt(i7) == '&') {
                i7++;
            } else {
                int iIndexOf = str.indexOf(38, i7);
                int iIndexOf2 = str.indexOf(61, i7);
                String strDecode2 = "";
                if (iIndexOf < 0) {
                    if (iIndexOf2 < 0) {
                        strDecode = Uri.decode(str.substring(i7).replace('+', ' '));
                    } else {
                        String strDecode3 = Uri.decode(str.substring(i7, iIndexOf2).replace('+', ' '));
                        strDecode2 = Uri.decode(str.substring(iIndexOf2 + 1).replace('+', ' '));
                        strDecode = strDecode3;
                    }
                    if (!map.containsKey(strDecode)) {
                        map.put(strDecode, strDecode2);
                    }
                } else {
                    if (iIndexOf2 < 0 || iIndexOf2 > iIndexOf) {
                        String strDecode4 = Uri.decode(str.substring(i7, iIndexOf).replace('+', ' '));
                        if (!map.containsKey(strDecode4)) {
                            map.put(strDecode4, "");
                        }
                    } else {
                        String strDecode5 = Uri.decode(str.substring(i7, iIndexOf2).replace('+', ' '));
                        String strDecode6 = Uri.decode(str.substring(iIndexOf2 + 1, iIndexOf).replace('+', ' '));
                        if (!map.containsKey(strDecode5)) {
                            map.put(strDecode5, strDecode6);
                        }
                    }
                    i7 = iIndexOf + 1;
                }
            }
        }
        return map;
    }
}
