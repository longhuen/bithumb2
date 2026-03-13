package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class h implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f151044b = 5947847346149275958L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f151045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f151046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f151047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f151048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f151049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final Map<String, h> f151050h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<f> f151051a = Collections.synchronizedSet(new HashSet());

    static {
        h hVar = new h(null);
        f151045c = hVar;
        h hVar2 = new h("a-zA-Z");
        f151046d = hVar2;
        h hVar3 = new h("a-z");
        f151047e = hVar3;
        h hVar4 = new h("A-Z");
        f151048f = hVar4;
        h hVar5 = new h("0-9");
        f151049g = hVar5;
        Map<String, h> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        f151050h = mapSynchronizedMap;
        mapSynchronizedMap.put(null, hVar);
        mapSynchronizedMap.put("", hVar);
        mapSynchronizedMap.put("a-zA-Z", hVar2);
        mapSynchronizedMap.put("A-Za-z", hVar2);
        mapSynchronizedMap.put("a-z", hVar3);
        mapSynchronizedMap.put("A-Z", hVar4);
        mapSynchronizedMap.put("0-9", hVar5);
    }

    protected h(String... strArr) {
        for (String str : strArr) {
            a(str);
        }
    }

    public static h d(String... strArr) {
        h hVar;
        if (strArr == null) {
            return null;
        }
        return (strArr.length != 1 || (hVar = f151050h.get(strArr[0])) == null) ? new h(strArr) : hVar;
    }

    protected void a(String str) {
        if (str == null) {
            return;
        }
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            int i8 = length - i7;
            if (i8 >= 4 && str.charAt(i7) == '^' && str.charAt(i7 + 2) == '-') {
                this.f151051a.add(f.y(str.charAt(i7 + 1), str.charAt(i7 + 3)));
                i7 += 4;
            } else if (i8 >= 3 && str.charAt(i7 + 1) == '-') {
                this.f151051a.add(f.r(str.charAt(i7), str.charAt(i7 + 2)));
                i7 += 3;
            } else if (i8 < 2 || str.charAt(i7) != '^') {
                this.f151051a.add(f.q(str.charAt(i7)));
                i7++;
            } else {
                this.f151051a.add(f.v(str.charAt(i7 + 1)));
                i7 += 2;
            }
        }
    }

    public boolean b(char c7) {
        Iterator<f> it = this.f151051a.iterator();
        while (it.hasNext()) {
            if (it.next().j(c7)) {
                return true;
            }
        }
        return false;
    }

    f[] c() {
        Set<f> set = this.f151051a;
        return (f[]) set.toArray(new f[set.size()]);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return this.f151051a.equals(((h) obj).f151051a);
        }
        return false;
    }

    public int hashCode() {
        return this.f151051a.hashCode() + 89;
    }

    public String toString() {
        return this.f151051a.toString();
    }
}
