package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class I2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I2 f96527c = new I2(null, null, 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f96528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f96529b;

    public I2(Boolean bool, Boolean bool2, int i7) {
        EnumMap enumMap = new EnumMap(H2.class);
        this.f96528a = enumMap;
        enumMap.put(H2.AD_STORAGE, bool);
        enumMap.put(H2.ANALYTICS_STORAGE, bool2);
        this.f96529b = i7;
    }

    public static I2 b(Bundle bundle, int i7) {
        if (bundle == null) {
            return new I2(null, null, i7);
        }
        EnumMap enumMap = new EnumMap(H2.class);
        for (H2 h22 : H2.values()) {
            enumMap.put(h22, p(bundle.getString(h22.f96507a)));
        }
        return new I2(enumMap, i7);
    }

    public static I2 c(String str, int i7) {
        EnumMap enumMap = new EnumMap(H2.class);
        if (str != null) {
            int i8 = 0;
            while (true) {
                H2[] h2Arr = H2.f96505d;
                int length = h2Arr.length;
                if (i8 >= 2) {
                    break;
                }
                H2 h22 = h2Arr[i8];
                int i9 = i8 + 2;
                if (i9 < str.length()) {
                    char cCharAt = str.charAt(i9);
                    Boolean bool = null;
                    if (cCharAt != '-') {
                        if (cCharAt == '0') {
                            bool = Boolean.FALSE;
                        } else if (cCharAt == '1') {
                            bool = Boolean.TRUE;
                        }
                    }
                    enumMap.put(h22, bool);
                }
                i8++;
            }
        }
        return new I2(enumMap, i7);
    }

    public static String h(Bundle bundle) {
        String string;
        for (H2 h22 : H2.values()) {
            if (bundle.containsKey(h22.f96507a) && (string = bundle.getString(h22.f96507a)) != null && p(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean k(int i7, int i8) {
        return i7 <= i8;
    }

    static final int o(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    private static Boolean p(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final int a() {
        return this.f96529b;
    }

    public final I2 d(I2 i22) {
        EnumMap enumMap = new EnumMap(H2.class);
        for (H2 h22 : H2.values()) {
            Boolean boolValueOf = (Boolean) this.f96528a.get(h22);
            Boolean bool = (Boolean) i22.f96528a.get(h22);
            if (boolValueOf == null) {
                boolValueOf = bool;
            } else if (bool != null) {
                boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() && bool.booleanValue());
            }
            enumMap.put(h22, boolValueOf);
        }
        return new I2(enumMap, 100);
    }

    public final I2 e(I2 i22) {
        EnumMap enumMap = new EnumMap(H2.class);
        for (H2 h22 : H2.values()) {
            Boolean bool = (Boolean) this.f96528a.get(h22);
            if (bool == null) {
                bool = (Boolean) i22.f96528a.get(h22);
            }
            enumMap.put(h22, bool);
        }
        return new I2(enumMap, this.f96529b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof I2)) {
            return false;
        }
        I2 i22 = (I2) obj;
        for (H2 h22 : H2.values()) {
            if (o((Boolean) this.f96528a.get(h22)) != o((Boolean) i22.f96528a.get(h22))) {
                return false;
            }
        }
        return this.f96529b == i22.f96529b;
    }

    public final Boolean f() {
        return (Boolean) this.f96528a.get(H2.AD_STORAGE);
    }

    public final Boolean g() {
        return (Boolean) this.f96528a.get(H2.ANALYTICS_STORAGE);
    }

    public final int hashCode() {
        int iO = this.f96529b * 17;
        Iterator it = this.f96528a.values().iterator();
        while (it.hasNext()) {
            iO = (iO * 31) + o((Boolean) it.next());
        }
        return iO;
    }

    public final String i() {
        StringBuilder sb = new StringBuilder("G1");
        H2[] h2Arr = H2.f96505d;
        int length = h2Arr.length;
        for (int i7 = 0; i7 < 2; i7++) {
            Boolean bool = (Boolean) this.f96528a.get(h2Arr[i7]);
            sb.append(bool == null ? '-' : bool.booleanValue() ? '1' : '0');
        }
        return sb.toString();
    }

    public final boolean j(H2 h22) {
        Boolean bool = (Boolean) this.f96528a.get(h22);
        return bool == null || bool.booleanValue();
    }

    public final boolean l() {
        Iterator it = this.f96528a.values().iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean m(I2 i22) {
        return n(i22, (H2[]) this.f96528a.keySet().toArray(new H2[0]));
    }

    public final boolean n(I2 i22, H2... h2Arr) {
        for (H2 h22 : h2Arr) {
            Boolean bool = (Boolean) this.f96528a.get(h22);
            Boolean bool2 = (Boolean) i22.f96528a.get(h22);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("settings: source=");
        sb.append(this.f96529b);
        for (H2 h22 : H2.values()) {
            sb.append(", ");
            sb.append(h22.name());
            sb.append("=");
            Boolean bool = (Boolean) this.f96528a.get(h22);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                sb.append(true != bool.booleanValue() ? "denied" : "granted");
            }
        }
        return sb.toString();
    }

    public I2(EnumMap enumMap, int i7) {
        EnumMap enumMap2 = new EnumMap(H2.class);
        this.f96528a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f96529b = i7;
    }
}
