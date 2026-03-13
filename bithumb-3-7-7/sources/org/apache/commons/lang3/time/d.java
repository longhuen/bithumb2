package org.apache.commons.lang3.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang3.v;

/* JADX INFO: loaded from: classes6.dex */
public class d extends Format {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f151221f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f151222g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f151223h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f151224i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f151225j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final org.apache.commons.lang3.time.e<d> f151226k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static ConcurrentMap<h, String> f151227l = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f151228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f151229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Locale f151230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient e[] f151231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f151232e;

    static class a extends org.apache.commons.lang3.time.e<d> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.lang3.time.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public d a(String str, TimeZone timeZone, Locale locale) {
            return new d(str, timeZone, locale);
        }
    }

    private static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f151233a;

        b(char c7) {
            this.f151233a = c7;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 1;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f151233a);
        }
    }

    private interface c extends e {
        void c(StringBuffer stringBuffer, int i7);
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.d$d, reason: collision with other inner class name */
    private static class C1398d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f151234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f151235b;

        C1398d(int i7, int i8) {
            if (i8 < 3) {
                throw new IllegalArgumentException();
            }
            this.f151234a = i7;
            this.f151235b = i8;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 4;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(this.f151234a));
        }

        @Override // org.apache.commons.lang3.time.d.c
        public final void c(StringBuffer stringBuffer, int i7) {
            int length;
            if (i7 < 100) {
                int i8 = this.f151235b;
                while (true) {
                    i8--;
                    if (i8 < 2) {
                        stringBuffer.append((char) ((i7 / 10) + 48));
                        stringBuffer.append((char) ((i7 % 10) + 48));
                        return;
                    }
                    stringBuffer.append('0');
                }
            } else {
                if (i7 < 1000) {
                    length = 3;
                } else {
                    v.k(i7 > -1, "Negative values should not be possible", i7);
                    length = Integer.toString(i7).length();
                }
                int i9 = this.f151235b;
                while (true) {
                    i9--;
                    if (i9 < length) {
                        stringBuffer.append(Integer.toString(i7));
                        return;
                    }
                    stringBuffer.append('0');
                }
            }
        }
    }

    private interface e {
        int a();

        void b(StringBuffer stringBuffer, Calendar calendar);
    }

    private static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f151236a;

        f(String str) {
            this.f151236a = str;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return this.f151236a.length();
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f151236a);
        }
    }

    private static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f151237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f151238b;

        g(int i7, String[] strArr) {
            this.f151237a = i7;
            this.f151238b = strArr;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            int length = this.f151238b.length;
            int i7 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return i7;
                }
                int length2 = this.f151238b[length].length();
                if (length2 > i7) {
                    i7 = length2;
                }
            }
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            stringBuffer.append(this.f151238b[calendar.get(this.f151237a)]);
        }
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeZone f151239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f151240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Locale f151241c;

        h(TimeZone timeZone, boolean z7, int i7, Locale locale) {
            this.f151239a = timeZone;
            this.f151240b = z7 ? i7 | Integer.MIN_VALUE : i7;
            this.f151241c = locale;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f151239a.equals(hVar.f151239a) && this.f151240b == hVar.f151240b && this.f151241c.equals(hVar.f151241c);
        }

        public int hashCode() {
            return (((this.f151240b * 31) + this.f151241c.hashCode()) * 31) + this.f151239a.hashCode();
        }
    }

    private static class i implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TimeZone f151242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f151243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f151244c;

        i(TimeZone timeZone, Locale locale, int i7) {
            this.f151242a = timeZone;
            this.f151243b = d.F(timeZone, false, i7, locale);
            this.f151244c = d.F(timeZone, true, i7, locale);
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return Math.max(this.f151243b.length(), this.f151244c.length());
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            if (!this.f151242a.useDaylightTime() || calendar.get(16) == 0) {
                stringBuffer.append(this.f151243b);
            } else {
                stringBuffer.append(this.f151244c);
            }
        }
    }

    private static class j implements e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final j f151245b = new j(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final j f151246c = new j(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f151247a;

        j(boolean z7) {
            this.f151247a = z7;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 5;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            int i7 = calendar.get(15) + calendar.get(16);
            if (i7 < 0) {
                stringBuffer.append('-');
                i7 = -i7;
            } else {
                stringBuffer.append('+');
            }
            int i8 = i7 / 3600000;
            stringBuffer.append((char) ((i8 / 10) + 48));
            stringBuffer.append((char) ((i8 % 10) + 48));
            if (this.f151247a) {
                stringBuffer.append(':');
            }
            int i9 = (i7 / 60000) - (i8 * 60);
            stringBuffer.append((char) ((i9 / 10) + 48));
            stringBuffer.append((char) ((i9 % 10) + 48));
        }
    }

    private static class k implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f151248a;

        k(c cVar) {
            this.f151248a = cVar;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return this.f151248a.a();
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            int leastMaximum = calendar.get(10);
            if (leastMaximum == 0) {
                leastMaximum = calendar.getLeastMaximum(10) + 1;
            }
            this.f151248a.c(stringBuffer, leastMaximum);
        }

        @Override // org.apache.commons.lang3.time.d.c
        public void c(StringBuffer stringBuffer, int i7) {
            this.f151248a.c(stringBuffer, i7);
        }
    }

    private static class l implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f151249a;

        l(c cVar) {
            this.f151249a = cVar;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return this.f151249a.a();
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            int maximum = calendar.get(11);
            if (maximum == 0) {
                maximum = calendar.getMaximum(11) + 1;
            }
            this.f151249a.c(stringBuffer, maximum);
        }

        @Override // org.apache.commons.lang3.time.d.c
        public void c(StringBuffer stringBuffer, int i7) {
            this.f151249a.c(stringBuffer, i7);
        }
    }

    private static class m implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f151250a = new m();

        m() {
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(2) + 1);
        }

        @Override // org.apache.commons.lang3.time.d.c
        public final void c(StringBuffer stringBuffer, int i7) {
            stringBuffer.append((char) ((i7 / 10) + 48));
            stringBuffer.append((char) ((i7 % 10) + 48));
        }
    }

    private static class n implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f151251a;

        n(int i7) {
            this.f151251a = i7;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(this.f151251a));
        }

        @Override // org.apache.commons.lang3.time.d.c
        public final void c(StringBuffer stringBuffer, int i7) {
            if (i7 >= 100) {
                stringBuffer.append(Integer.toString(i7));
            } else {
                stringBuffer.append((char) ((i7 / 10) + 48));
                stringBuffer.append((char) ((i7 % 10) + 48));
            }
        }
    }

    private static class o implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f151252a = new o();

        o() {
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(1) % 100);
        }

        @Override // org.apache.commons.lang3.time.d.c
        public final void c(StringBuffer stringBuffer, int i7) {
            stringBuffer.append((char) ((i7 / 10) + 48));
            stringBuffer.append((char) ((i7 % 10) + 48));
        }
    }

    private static class p implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f151253a = new p();

        p() {
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(2) + 1);
        }

        @Override // org.apache.commons.lang3.time.d.c
        public final void c(StringBuffer stringBuffer, int i7) {
            if (i7 < 10) {
                stringBuffer.append((char) (i7 + 48));
            } else {
                stringBuffer.append((char) ((i7 / 10) + 48));
                stringBuffer.append((char) ((i7 % 10) + 48));
            }
        }
    }

    private static class q implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f151254a;

        q(int i7) {
            this.f151254a = i7;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public int a() {
            return 4;
        }

        @Override // org.apache.commons.lang3.time.d.e
        public void b(StringBuffer stringBuffer, Calendar calendar) {
            c(stringBuffer, calendar.get(this.f151254a));
        }

        @Override // org.apache.commons.lang3.time.d.c
        public final void c(StringBuffer stringBuffer, int i7) {
            if (i7 < 10) {
                stringBuffer.append((char) (i7 + 48));
            } else if (i7 >= 100) {
                stringBuffer.append(Integer.toString(i7));
            } else {
                stringBuffer.append((char) ((i7 / 10) + 48));
                stringBuffer.append((char) ((i7 % 10) + 48));
            }
        }
    }

    protected d(String str, TimeZone timeZone, Locale locale) {
        this.f151228a = str;
        this.f151229b = timeZone;
        this.f151230c = locale;
        G();
    }

    public static d A(int i7, TimeZone timeZone) {
        return (d) f151226k.b(null, Integer.valueOf(i7), timeZone, null);
    }

    public static d D(int i7, TimeZone timeZone, Locale locale) {
        return (d) f151226k.b(null, Integer.valueOf(i7), timeZone, locale);
    }

    static String F(TimeZone timeZone, boolean z7, int i7, Locale locale) {
        h hVar = new h(timeZone, z7, i7, locale);
        String str = f151227l.get(hVar);
        if (str != null) {
            return str;
        }
        String displayName = timeZone.getDisplayName(z7, i7, locale);
        String strPutIfAbsent = f151227l.putIfAbsent(hVar, displayName);
        return strPutIfAbsent != null ? strPutIfAbsent : displayName;
    }

    private void G() {
        List<e> listH = H();
        e[] eVarArr = (e[]) listH.toArray(new e[listH.size()]);
        this.f151231d = eVarArr;
        int length = eVarArr.length;
        int iA = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.f151232e = iA;
                return;
            }
            iA += this.f151231d[length].a();
        }
    }

    private void J(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        G();
    }

    public static d h(int i7) {
        return (d) f151226k.b(Integer.valueOf(i7), null, null, null);
    }

    public static d i(int i7, Locale locale) {
        return (d) f151226k.b(Integer.valueOf(i7), null, null, locale);
    }

    public static d j(int i7, TimeZone timeZone) {
        return (d) f151226k.b(Integer.valueOf(i7), null, timeZone, null);
    }

    public static d k(int i7, TimeZone timeZone, Locale locale) {
        return (d) f151226k.b(Integer.valueOf(i7), null, timeZone, locale);
    }

    public static d l(int i7, int i8) {
        return (d) f151226k.b(Integer.valueOf(i7), Integer.valueOf(i8), null, null);
    }

    public static d m(int i7, int i8, Locale locale) {
        return (d) f151226k.b(Integer.valueOf(i7), Integer.valueOf(i8), null, locale);
    }

    public static d n(int i7, int i8, TimeZone timeZone) {
        return o(i7, i8, timeZone, null);
    }

    public static d o(int i7, int i8, TimeZone timeZone, Locale locale) {
        return (d) f151226k.b(Integer.valueOf(i7), Integer.valueOf(i8), timeZone, locale);
    }

    public static d p() {
        return (d) f151226k.b(3, 3, null, null);
    }

    public static d q(String str) {
        return (d) f151226k.d(str, null, null);
    }

    public static d r(String str, Locale locale) {
        return (d) f151226k.d(str, null, locale);
    }

    public static d s(String str, TimeZone timeZone) {
        return (d) f151226k.d(str, timeZone, null);
    }

    public static d t(String str, TimeZone timeZone, Locale locale) {
        return (d) f151226k.d(str, timeZone, locale);
    }

    public static d x(int i7) {
        return (d) f151226k.b(null, Integer.valueOf(i7), null, null);
    }

    public static d z(int i7, Locale locale) {
        return (d) f151226k.b(null, Integer.valueOf(i7), null, locale);
    }

    public TimeZone E() {
        return this.f151229b;
    }

    protected List<e> H() {
        int i7;
        e eVarK;
        e iVar;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.f151230c);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.f151228a.length();
        int i8 = 0;
        while (i8 < length) {
            int[] iArr = {i8};
            String strI = I(this.f151228a, iArr);
            int i9 = iArr[0];
            int length2 = strI.length();
            if (length2 == 0) {
                return arrayList;
            }
            char cCharAt = strI.charAt(0);
            if (cCharAt != 'y') {
                if (cCharAt != 'z') {
                    switch (cCharAt) {
                        case '\'':
                            String strSubstring = strI.substring(1);
                            eVarK = strSubstring.length() == 1 ? new b(strSubstring.charAt(0)) : new f(strSubstring);
                            i7 = 1;
                            arrayList.add(eVarK);
                            i8 = i9 + i7;
                            break;
                        case 'K':
                            iVar = K(10, length2);
                            break;
                        case 'M':
                            iVar = length2 < 4 ? length2 != 3 ? length2 != 2 ? p.f151253a : m.f151250a : new g(2, shortMonths) : new g(2, months);
                            break;
                        case 'S':
                            iVar = K(14, length2);
                            break;
                        case 'W':
                            iVar = K(4, length2);
                            break;
                        case 'Z':
                            iVar = length2 != 1 ? j.f151245b : j.f151246c;
                            break;
                        case 'a':
                            iVar = new g(9, amPmStrings);
                            break;
                        case 'd':
                            iVar = K(5, length2);
                            break;
                        case 'h':
                            iVar = new k(K(10, length2));
                            break;
                        case 'k':
                            iVar = new l(K(11, length2));
                            break;
                        case 'm':
                            iVar = K(12, length2);
                            break;
                        case 's':
                            iVar = K(13, length2);
                            break;
                        case 'w':
                            iVar = K(3, length2);
                            break;
                        default:
                            switch (cCharAt) {
                                case 'D':
                                    iVar = K(6, length2);
                                    break;
                                case 'E':
                                    iVar = new g(7, length2 < 4 ? shortWeekdays : weekdays);
                                    break;
                                case 'F':
                                    iVar = K(8, length2);
                                    break;
                                case 'G':
                                    iVar = new g(0, eras);
                                    break;
                                case 'H':
                                    iVar = K(11, length2);
                                    break;
                                default:
                                    throw new IllegalArgumentException("Illegal pattern component: " + strI);
                            }
                            break;
                    }
                } else {
                    iVar = length2 >= 4 ? new i(this.f151229b, this.f151230c, 1) : new i(this.f151229b, this.f151230c, 0);
                }
            } else if (length2 == 2) {
                iVar = o.f151252a;
            } else {
                if (length2 < 4) {
                    i7 = 1;
                    length2 = 4;
                } else {
                    i7 = 1;
                }
                eVarK = K(i7, length2);
                arrayList.add(eVarK);
                i8 = i9 + i7;
            }
            eVarK = iVar;
            i7 = 1;
            arrayList.add(eVarK);
            i8 = i9 + i7;
        }
        return arrayList;
    }

    protected String I(String str, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int i7 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i7);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb.append('\'');
            boolean z7 = false;
            while (i7 < length) {
                char cCharAt2 = str.charAt(i7);
                if (cCharAt2 != '\'') {
                    if (!z7 && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i7--;
                        break;
                    }
                    sb.append(cCharAt2);
                } else {
                    int i8 = i7 + 1;
                    if (i8 >= length || str.charAt(i8) != '\'') {
                        z7 = !z7;
                    } else {
                        sb.append(cCharAt2);
                        i7 = i8;
                    }
                }
                i7++;
            }
        } else {
            sb.append(cCharAt);
            while (true) {
                int i9 = i7 + 1;
                if (i9 >= length || str.charAt(i9) != cCharAt) {
                    break;
                }
                sb.append(cCharAt);
                i7 = i9;
            }
        }
        iArr[0] = i7;
        return sb.toString();
    }

    protected c K(int i7, int i8) {
        return i8 != 1 ? i8 != 2 ? new C1398d(i7, i8) : new n(i7) : new q(i7);
    }

    protected StringBuffer a(Calendar calendar, StringBuffer stringBuffer) {
        for (e eVar : this.f151231d) {
            eVar.b(stringBuffer, calendar);
        }
        return stringBuffer;
    }

    public String b(long j7) {
        return d(new Date(j7));
    }

    public String c(Calendar calendar) {
        return f(calendar, new StringBuffer(this.f151232e)).toString();
    }

    public String d(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f151229b, this.f151230c);
        gregorianCalendar.setTime(date);
        return a(gregorianCalendar, new StringBuffer(this.f151232e)).toString();
    }

    public StringBuffer e(long j7, StringBuffer stringBuffer) {
        return g(new Date(j7), stringBuffer);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f151228a.equals(dVar.f151228a) && this.f151229b.equals(dVar.f151229b) && this.f151230c.equals(dVar.f151230c);
    }

    public StringBuffer f(Calendar calendar, StringBuffer stringBuffer) {
        return a(calendar, stringBuffer);
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (obj instanceof Date) {
            return g((Date) obj, stringBuffer);
        }
        if (obj instanceof Calendar) {
            return f((Calendar) obj, stringBuffer);
        }
        if (obj instanceof Long) {
            return e(((Long) obj).longValue(), stringBuffer);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown class: ");
        sb.append(obj == null ? "<null>" : obj.getClass().getName());
        throw new IllegalArgumentException(sb.toString());
    }

    public StringBuffer g(Date date, StringBuffer stringBuffer) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(this.f151229b, this.f151230c);
        gregorianCalendar.setTime(date);
        return a(gregorianCalendar, stringBuffer);
    }

    public int hashCode() {
        return this.f151228a.hashCode() + ((this.f151229b.hashCode() + (this.f151230c.hashCode() * 13)) * 13);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        parsePosition.setIndex(0);
        parsePosition.setErrorIndex(0);
        return null;
    }

    public String toString() {
        return "FastDateFormat[" + this.f151228a + "]";
    }

    public Locale u() {
        return this.f151230c;
    }

    public int v() {
        return this.f151232e;
    }

    public String w() {
        return this.f151228a;
    }
}
