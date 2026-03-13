package com.scichart.core.utility;

import com.xshield.dc;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f125551h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f125555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean[] f125545b = {true, false, false, true, false, false, true, false, false, true, false, false, true};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean[] f125546c = {true, false, false, false, false, false, true, false, false, false, false, false, true};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f125547d = c.g(1.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f125548e = c.d(6.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f125549f = c.d(3.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f125550g = c.d(1.0d);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Date f125553j = new Date(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f125552i = 315555177599999L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Date f125554k = new Date(f125552i);

    public d() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone(dc.m997(-719340459)), Locale.getDefault());
        this.f125555a = gregorianCalendar;
        gregorianCalendar.clear();
    }

    private static void b(Calendar calendar, int i7, int i8) {
        while (i8 > 11) {
            i8 -= 12;
            i7++;
        }
        calendar.clear();
        calendar.set(i7, i8, 1);
    }

    private static void f(Calendar calendar, long j7) {
        double d7 = j7;
        long j8 = f125547d;
        if (f.a(d7, j8)) {
            long j9 = j7 / j8;
            if (calendar.get(5) == 1 && calendar.get(2) == 0 && f.a(calendar.get(1), j9)) {
                return;
            }
            int iK = (int) f.k(calendar.get(1) + 1, j9);
            calendar.clear();
            calendar.set(iK, 0, 1);
            return;
        }
        if (f.a(d7, f125548e)) {
            if (calendar.get(5) == 1 && f125546c[calendar.get(2)]) {
                return;
            }
            b(calendar, calendar.get(1), calendar.get(2) < 6 ? 6 : 12);
            return;
        }
        if (!f.a(d7, f125549f)) {
            if (f.a(d7, f125550g)) {
                if (calendar.get(5) != 1) {
                    b(calendar, calendar.get(1), (int) f.k(calendar.get(2) + 1, (int) (j7 / r2)));
                    return;
                }
                return;
            } else {
                long jK = (long) f.k(calendar.getTimeInMillis(), d7);
                calendar.clear();
                calendar.setTimeInMillis(jK);
                return;
            }
        }
        if (calendar.get(5) == 1 && f125545b[calendar.get(2)]) {
            return;
        }
        if (calendar.get(2) < 3) {
            i = 3;
        } else if (calendar.get(2) < 6) {
            i = 6;
        } else if (calendar.get(2) < 9) {
            i = 9;
        }
        b(calendar, calendar.get(1), i);
    }

    public long a(long j7, long j8) {
        double d7 = j8;
        long j9 = f125547d;
        if (f.a(d7, j9)) {
            try {
                this.f125555a.setTimeInMillis(j7);
                this.f125555a.add(1, (int) (j8 / j9));
                return this.f125555a.getTimeInMillis();
            } finally {
            }
        }
        long j10 = f125550g;
        if (!f.a(d7, j10)) {
            return j7 + j8;
        }
        try {
            this.f125555a.setTimeInMillis(j7);
            this.f125555a.add(2, (int) (j8 / j10));
            return this.f125555a.getTimeInMillis();
        } finally {
        }
    }

    public boolean c(long j7, long j8) {
        return j7 + j8 < f125552i;
    }

    public boolean d(long j7, long j8) {
        try {
            this.f125555a.setTimeInMillis(j7);
            boolean z7 = true;
            if ((j8 % f125547d != 0 || this.f125555a.get(5) != 1 || this.f125555a.get(2) != 0) && (j8 % f125550g != 0 || this.f125555a.get(5) != 1)) {
                f(this.f125555a, j8);
                if (j7 != this.f125555a.getTimeInMillis()) {
                    z7 = false;
                }
            }
            return z7;
        } finally {
            this.f125555a.clear();
        }
    }

    public long e(long j7, long j8) {
        try {
            this.f125555a.setTimeInMillis(j7);
            f(this.f125555a, j8);
            return this.f125555a.getTimeInMillis();
        } finally {
            this.f125555a.clear();
        }
    }
}
