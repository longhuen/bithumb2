package org.apache.commons.lang3.time;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
abstract class e<F extends Format> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f151255c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<a, F> f151256a = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<a, String> f151257b = new ConcurrentHashMap(7);

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f151258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f151259b;

        public a(Object... objArr) {
            this.f151258a = objArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return Arrays.equals(this.f151258a, ((a) obj).f151258a);
            }
            return false;
        }

        public int hashCode() {
            if (this.f151259b == 0) {
                int iHashCode = 0;
                for (Object obj : this.f151258a) {
                    if (obj != null) {
                        iHashCode = (iHashCode * 7) + obj.hashCode();
                    }
                }
                this.f151259b = iHashCode;
            }
            return this.f151259b;
        }
    }

    e() {
    }

    protected abstract F a(String str, TimeZone timeZone, Locale locale);

    public F b(Integer num, Integer num2, TimeZone timeZone, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        a aVar = new a(num, num2, locale);
        String str = this.f151257b.get(aVar);
        if (str == null) {
            try {
                String pattern = ((SimpleDateFormat) (num == null ? DateFormat.getTimeInstance(num2.intValue(), locale) : num2 == null ? DateFormat.getDateInstance(num.intValue(), locale) : DateFormat.getDateTimeInstance(num.intValue(), num2.intValue(), locale))).toPattern();
                String strPutIfAbsent = this.f151257b.putIfAbsent(aVar, pattern);
                str = strPutIfAbsent != null ? strPutIfAbsent : pattern;
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException("No date time pattern for locale: " + locale);
            }
        }
        return (F) d(str, timeZone, locale);
    }

    public F c() {
        return (F) b(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }

    public F d(String str, TimeZone timeZone, Locale locale) {
        if (str == null) {
            throw new NullPointerException("pattern must not be null");
        }
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        a aVar = new a(str, timeZone, locale);
        F f7 = this.f151256a.get(aVar);
        if (f7 != null) {
            return f7;
        }
        F f8 = (F) a(str, timeZone, locale);
        F fPutIfAbsent = this.f151256a.putIfAbsent(aVar, f8);
        return fPutIfAbsent != null ? fPutIfAbsent : f8;
    }
}
