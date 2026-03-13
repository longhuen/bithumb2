package org.apache.commons.lang3.time;

import com.btckorea.bithumb.native_.utils.D;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f151184a = TimeZone.getTimeZone("GMT");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f151185b = d.q(D.f86345G0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f151186c = d.q("yyyy-MM-dd'T'HH:mm:ssZZ");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f151187d = d.q("yyyy-MM-dd");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f151188e = d.q("yyyy-MM-ddZZ");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f151189f = d.q("'T'HH:mm:ss");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f151190g = d.q("'T'HH:mm:ssZZ");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f151191h = d.q("HH:mm:ss");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f151192i = d.q("HH:mm:ssZZ");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f151193j = d.r("EEE, dd MMM yyyy HH:mm:ss Z", Locale.US);

    public static String a(long j7, String str) {
        return l(new Date(j7), str, null, null);
    }

    public static String b(long j7, String str, Locale locale) {
        return l(new Date(j7), str, null, locale);
    }

    public static String c(long j7, String str, TimeZone timeZone) {
        return l(new Date(j7), str, timeZone, null);
    }

    public static String d(long j7, String str, TimeZone timeZone, Locale locale) {
        return l(new Date(j7), str, timeZone, locale);
    }

    public static String e(Calendar calendar, String str) {
        return h(calendar, str, null, null);
    }

    public static String f(Calendar calendar, String str, Locale locale) {
        return h(calendar, str, null, locale);
    }

    public static String g(Calendar calendar, String str, TimeZone timeZone) {
        return h(calendar, str, timeZone, null);
    }

    public static String h(Calendar calendar, String str, TimeZone timeZone, Locale locale) {
        return d.t(str, timeZone, locale).c(calendar);
    }

    public static String i(Date date, String str) {
        return l(date, str, null, null);
    }

    public static String j(Date date, String str, Locale locale) {
        return l(date, str, null, locale);
    }

    public static String k(Date date, String str, TimeZone timeZone) {
        return l(date, str, timeZone, null);
    }

    public static String l(Date date, String str, TimeZone timeZone, Locale locale) {
        return d.t(str, timeZone, locale).d(date);
    }

    public static String m(long j7, String str) {
        return l(new Date(j7), str, f151184a, null);
    }

    public static String n(long j7, String str, Locale locale) {
        return l(new Date(j7), str, f151184a, locale);
    }

    public static String o(Date date, String str) {
        return l(date, str, f151184a, null);
    }

    public static String p(Date date, String str, Locale locale) {
        return l(date, str, f151184a, locale);
    }
}
