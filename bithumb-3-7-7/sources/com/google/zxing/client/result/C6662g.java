package com.google.zxing.client.result;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.zxing.client.result.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6662g extends q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f103678m = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long[] f103679n = {604800000, org.apache.commons.lang3.time.b.f151197d, org.apache.commons.lang3.time.b.f151196c, 60000, 1000};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pattern f103680o = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f103681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Date f103682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f103683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Date f103684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f103685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f103686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f103687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String[] f103688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f103689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f103690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final double f103691l;

    public C6662g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d7, double d8) {
        super(r.CALENDAR);
        this.f103681b = str;
        try {
            Date dateS = s(str2);
            this.f103682c = dateS;
            if (str3 == null) {
                long jT = t(str4);
                this.f103684e = jT < 0 ? null : new Date(dateS.getTime() + jT);
            } else {
                try {
                    this.f103684e = s(str3);
                } catch (ParseException e7) {
                    throw new IllegalArgumentException(e7.toString());
                }
            }
            boolean z7 = false;
            this.f103683d = str2.length() == 8;
            if (str3 != null && str3.length() == 8) {
                z7 = true;
            }
            this.f103685f = z7;
            this.f103686g = str5;
            this.f103687h = str6;
            this.f103688i = strArr;
            this.f103689j = str7;
            this.f103690k = d7;
            this.f103691l = d8;
        } catch (ParseException e8) {
            throw new IllegalArgumentException(e8.toString());
        }
    }

    private static DateFormat e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    private static DateFormat f() {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH);
    }

    private static String g(boolean z7, Date date) {
        if (date == null) {
            return null;
        }
        return (z7 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(date);
    }

    private static Date s(String str) throws ParseException {
        if (!f103680o.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            return e().parse(str);
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return f().parse(str);
        }
        Date date = f().parse(str.substring(0, 15));
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        long time = date.getTime() + ((long) gregorianCalendar.get(15));
        gregorianCalendar.setTime(new Date(time));
        return new Date(time + ((long) gregorianCalendar.get(16)));
    }

    private static long t(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f103678m.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j7 = 0;
        int i7 = 0;
        while (true) {
            long[] jArr = f103679n;
            if (i7 >= jArr.length) {
                return j7;
            }
            int i8 = i7 + 1;
            String strGroup = matcher.group(i8);
            if (strGroup != null) {
                j7 += jArr[i7] * ((long) Integer.parseInt(strGroup));
            }
            i7 = i8;
        }
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(100);
        q.c(this.f103681b, sb);
        q.c(g(this.f103683d, this.f103682c), sb);
        q.c(g(this.f103685f, this.f103684e), sb);
        q.c(this.f103686g, sb);
        q.c(this.f103687h, sb);
        q.d(this.f103688i, sb);
        q.c(this.f103689j, sb);
        return sb.toString();
    }

    public String[] h() {
        return this.f103688i;
    }

    public String i() {
        return this.f103689j;
    }

    public Date j() {
        return this.f103684e;
    }

    public double k() {
        return this.f103690k;
    }

    public String l() {
        return this.f103686g;
    }

    public double m() {
        return this.f103691l;
    }

    public String n() {
        return this.f103687h;
    }

    public Date o() {
        return this.f103682c;
    }

    public String p() {
        return this.f103681b;
    }

    public boolean q() {
        return this.f103685f;
    }

    public boolean r() {
        return this.f103683d;
    }
}
