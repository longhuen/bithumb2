package v0;

import com.xshield.dc;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: v0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8251a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f160291a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f160292b = dc.m992(-874718037);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Map<String, String>> f160293c = null;

    private ArrayList<String> f(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.clear();
        int iIndexOf = str.indexOf("=");
        if (iIndexOf <= 0 || iIndexOf == str.length() - 1) {
            return null;
        }
        arrayList.add(str.substring(0, iIndexOf));
        arrayList.add(str.substring(iIndexOf + 1));
        return arrayList;
    }

    private boolean g(InputStream inputStream) {
        String strM990 = dc.m990(1113086457);
        this.f160293c = null;
        HashMap map = new HashMap();
        this.f160293c = map;
        map.clear();
        if (inputStream == null) {
            return false;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (true == line.startsWith("[")) {
                    HashMap map2 = new HashMap();
                    map2.clear();
                    String strSubstring = line.substring(1, line.indexOf("]"));
                    String line2 = bufferedReader.readLine();
                    while (line2.trim().length() > 0) {
                        ArrayList<String> arrayListF = f(line2);
                        if (arrayListF != null) {
                            for (int i7 = 0; i7 < arrayListF.size(); i7 += 2) {
                                map2.put(arrayListF.get(i7), arrayListF.get(i7 + 1));
                            }
                            arrayListF.clear();
                        }
                        line2 = bufferedReader.readLine();
                        if (line2 == null) {
                            break;
                        }
                    }
                    this.f160293c.put(strSubstring, map2);
                    line = line2;
                }
                if (line == null) {
                    break;
                }
                if (true == line.startsWith("<")) {
                    HashMap map3 = new HashMap();
                    map3.clear();
                    map3.put(line.substring(1, line.indexOf(strM990)), line.substring(line.indexOf(strM990) + 1, line.indexOf(">")));
                    this.f160293c.put("CRC", map3);
                }
            } catch (IOException unused) {
                return false;
            }
        }
        bufferedReader.close();
        inputStreamReader.close();
        return true;
    }

    public boolean a(InputStream inputStream) {
        boolean zG = g(inputStream);
        if (!zG) {
            this.f160293c = null;
        }
        return zG;
    }

    public int b(ArrayList<String> arrayList, String str) {
        Iterator<String> it = this.f160293c.get(str).keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return 0;
    }

    public int c(String str) {
        return this.f160293c.get(str).size();
    }

    public Map<String, Map<String, String>> d() {
        return this.f160293c;
    }

    public String e(String str, String str2) {
        Map<String, Map<String, String>> map = this.f160293c;
        if (map == null || map.get(str) == null) {
            return null;
        }
        return this.f160293c.get(str).get(str2);
    }
}
