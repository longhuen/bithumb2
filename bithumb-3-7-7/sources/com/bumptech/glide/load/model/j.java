package com.bumptech.glide.load.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import androidx.annotation.l0;
import com.xshield.dc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<i>> f92186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f92187d;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f92188d = "User-Agent";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f92189e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Map<String, List<i>> f92190f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f92191a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<i>> f92192b = f92190f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f92193c = true;

        static {
            String strG = g();
            f92189e = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put(f92188d, Collections.singletonList(new b(strG)));
            }
            f92190f = Collections.unmodifiableMap(map);
        }

        private Map<String, List<i>> d() {
            HashMap map = new HashMap(this.f92192b.size());
            for (Map.Entry<String, List<i>> entry : this.f92192b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f92191a) {
                this.f92191a = false;
                this.f92192b = d();
            }
        }

        private List<i> f(String str) {
            List<i> list = this.f92192b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f92192b.put(str, arrayList);
            return arrayList;
        }

        @l0
        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = property.charAt(i7);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public a a(@NonNull String str, @NonNull i iVar) {
            if (this.f92193c && f92188d.equalsIgnoreCase(str)) {
                return h(str, iVar);
            }
            e();
            f(str).add(iVar);
            return this;
        }

        public a b(@NonNull String str, @NonNull String str2) {
            return a(str, new b(str2));
        }

        public j c() {
            this.f92191a = true;
            return new j(this.f92192b);
        }

        public a h(@NonNull String str, @P i iVar) {
            e();
            if (iVar == null) {
                this.f92192b.remove(str);
            } else {
                List<i> listF = f(str);
                listF.clear();
                listF.add(iVar);
            }
            if (this.f92193c && f92188d.equalsIgnoreCase(str)) {
                this.f92193c = false;
            }
            return this;
        }

        public a i(@NonNull String str, @P String str2) {
            return h(str, str2 == null ? null : new b(str2));
        }
    }

    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final String f92194a;

        b(@NonNull String str) {
            this.f92194a = str;
        }

        @Override // com.bumptech.glide.load.model.i
        public String a() {
            return this.f92194a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f92194a.equals(((b) obj).f92194a);
            }
            return false;
        }

        public int hashCode() {
            return this.f92194a.hashCode();
        }

        public String toString() {
            return dc.m992(-874696749) + this.f92194a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f92186c = Collections.unmodifiableMap(map);
    }

    @NonNull
    private String a(@NonNull List<i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            String strA = list.get(i7).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i7 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f92186c.entrySet()) {
            String strA = a(entry.getValue());
            if (!TextUtils.isEmpty(strA)) {
                map.put(entry.getKey(), strA);
            }
        }
        return map;
    }

    @Override // com.bumptech.glide.load.model.h
    public Map<String, String> W() {
        if (this.f92187d == null) {
            synchronized (this) {
                try {
                    if (this.f92187d == null) {
                        this.f92187d = Collections.unmodifiableMap(b());
                    }
                } finally {
                }
            }
        }
        return this.f92187d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f92186c.equals(((j) obj).f92186c);
        }
        return false;
    }

    public int hashCode() {
        return this.f92186c.hashCode();
    }

    public String toString() {
        return dc.m996(-61918414) + this.f92186c + '}';
    }
}
