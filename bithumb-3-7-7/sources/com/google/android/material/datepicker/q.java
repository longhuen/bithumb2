package com.google.android.material.datepicker;

import androidx.annotation.P;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q f98383c = new q(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @P
    private final Long f98384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    private final TimeZone f98385b;

    private q(@P Long l7, @P TimeZone timeZone) {
        this.f98384a = l7;
        this.f98385b = timeZone;
    }

    static q a(long j7) {
        return new q(Long.valueOf(j7), null);
    }

    static q b(long j7, @P TimeZone timeZone) {
        return new q(Long.valueOf(j7), timeZone);
    }

    static q e() {
        return f98383c;
    }

    Calendar c() {
        return d(this.f98385b);
    }

    Calendar d(@P TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l7 = this.f98384a;
        if (l7 != null) {
            calendar.setTimeInMillis(l7.longValue());
        }
        return calendar;
    }
}
