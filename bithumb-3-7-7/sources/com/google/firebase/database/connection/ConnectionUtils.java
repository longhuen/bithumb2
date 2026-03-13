package com.google.firebase.database.connection;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectionUtils {
    public static void hardAssert(boolean z7) {
        hardAssert(z7, "", new Object[0]);
    }

    public static Long longFromObject(Object obj) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        return null;
    }

    public static String pathToString(List<String> list) {
        if (list.isEmpty()) {
            return RemoteSettings.FORWARD_SLASH_STRING;
        }
        StringBuilder sb = new StringBuilder();
        boolean z7 = true;
        for (String str : list) {
            if (!z7) {
                sb.append(RemoteSettings.FORWARD_SLASH_STRING);
            }
            sb.append(str);
            z7 = false;
        }
        return sb.toString();
    }

    public static List<String> stringToPath(String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(RemoteSettings.FORWARD_SLASH_STRING, -1);
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            if (!strArrSplit[i7].isEmpty()) {
                arrayList.add(strArrSplit[i7]);
            }
        }
        return arrayList;
    }

    public static void hardAssert(boolean z7, String str, Object... objArr) {
        if (z7) {
            return;
        }
        throw new AssertionError("hardAssert failed: " + String.format(str, objArr));
    }
}
