package k2;

import com.xshield.dc;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: k2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C7274a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C1133a f138213a = new C1133a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f138214b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f138215c = 0;

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    public static final class C1133a {
        public /* synthetic */ C1133a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1133a() {
        }
    }

    public final boolean a(long j7, long j8) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone(dc.m998(2052196591)), Locale.KOREA);
        gregorianCalendar.setTime(new Date(j7));
        gregorianCalendar.add(5, 1);
        gregorianCalendar.set(11, 0);
        gregorianCalendar.set(12, 0);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis() < j8;
    }
}
