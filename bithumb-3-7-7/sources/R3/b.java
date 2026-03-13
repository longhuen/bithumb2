package R3;

import com.xshield.dc;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f7188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f7189b;

    static {
        HashMap map = new HashMap();
        f7188a = map;
        HashMap map2 = new HashMap();
        f7189b = map2;
        map.put(-1, "The Play Store app is either not installed or not the official version.");
        map.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        map2.put(-1, "PLAY_STORE_NOT_FOUND");
        map2.put(-2, "INVALID_REQUEST");
    }

    public static String a(int i7) {
        Map map = f7188a;
        Integer numValueOf = Integer.valueOf(i7);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        String str = (String) map.get(numValueOf);
        String str2 = (String) f7189b.get(numValueOf);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 106 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(dc.m997(-719660475));
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }
}
