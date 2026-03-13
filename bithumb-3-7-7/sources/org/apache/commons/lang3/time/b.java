package org.apache.commons.lang3.time;

import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f151194a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f151195b = 60000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f151196c = 3600000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f151197d = 86400000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f151198e = 1001;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[][] f151199f = {new int[]{14}, new int[]{13}, new int[]{12}, new int[]{11, 10}, new int[]{5, 5, 9}, new int[]{2, 1001}, new int[]{1}, new int[]{0}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f151200g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f151201h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f151202i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f151203j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f151204k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f151205l = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f151206m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f151207n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f151208o = 2;

    static class a implements Iterator<Calendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f151209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f151210b;

        a(Calendar calendar, Calendar calendar2) {
            this.f151209a = calendar2;
            this.f151210b = calendar;
            calendar.add(5, -1);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Calendar next() {
            if (this.f151210b.equals(this.f151209a)) {
                throw new NoSuchElementException();
            }
            this.f151210b.add(5, 1);
            return (Calendar) this.f151210b.clone();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f151210b.before(this.f151209a);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static boolean A(Date date, Date date2) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return z(calendar, calendar2);
    }

    public static boolean B(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return calendar.getTime().getTime() == calendar2.getTime().getTime();
    }

    public static boolean C(Date date, Date date2) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return date.getTime() == date2.getTime();
    }

    public static boolean D(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return calendar.get(14) == calendar2.get(14) && calendar.get(13) == calendar2.get(13) && calendar.get(12) == calendar2.get(12) && calendar.get(11) == calendar2.get(11) && calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1) && calendar.get(0) == calendar2.get(0) && calendar.getClass() == calendar2.getClass();
    }

    public static Iterator<?> E(Object obj, int i7) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return G((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return F((Calendar) obj, i7);
        }
        throw new ClassCastException("Could not iterate based on " + obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[LOOP:0: B:29:0x0077->B:31:0x007d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[LOOP:1: B:32:0x0081->B:34:0x0087, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Iterator<java.util.Calendar> F(java.util.Calendar r8, int r9) {
        /*
            if (r8 == 0) goto L91
            r0 = -1
            r1 = 5
            r2 = 2
            r3 = 1
            r4 = 7
            switch(r9) {
                case 1: goto L42;
                case 2: goto L42;
                case 3: goto L42;
                case 4: goto L42;
                case 5: goto L26;
                case 6: goto L26;
                default: goto La;
            }
        La:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "The range style "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = " is not valid."
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r8.<init>(r9)
            throw r8
        L26:
            java.util.Calendar r8 = X(r8, r2)
            java.lang.Object r5 = r8.clone()
            java.util.Calendar r5 = (java.util.Calendar) r5
            r5.add(r2, r3)
            r5.add(r1, r0)
            r6 = 6
            if (r9 != r6) goto L3d
            r6 = r5
            r5 = r8
        L3b:
            r8 = 1
            goto L67
        L3d:
            r6 = r5
            r2 = 1
            r5 = r8
            r8 = 7
            goto L67
        L42:
            java.util.Calendar r5 = X(r8, r1)
            java.util.Calendar r6 = X(r8, r1)
            if (r9 == r2) goto L3b
            r2 = 3
            if (r9 == r2) goto L61
            r7 = 4
            if (r9 == r7) goto L55
            r8 = 7
            r2 = 1
            goto L67
        L55:
            int r9 = r8.get(r4)
            int r9 = r9 - r2
            int r8 = r8.get(r4)
            int r8 = r8 + r2
            r2 = r9
            goto L67
        L61:
            int r2 = r8.get(r4)
            int r8 = r2 + (-1)
        L67:
            if (r2 >= r3) goto L6b
            int r2 = r2 + 7
        L6b:
            if (r2 <= r4) goto L6f
            int r2 = r2 + (-7)
        L6f:
            if (r8 >= r3) goto L73
            int r8 = r8 + 7
        L73:
            if (r8 <= r4) goto L77
            int r8 = r8 + (-7)
        L77:
            int r9 = r5.get(r4)
            if (r9 == r2) goto L81
            r5.add(r1, r0)
            goto L77
        L81:
            int r9 = r6.get(r4)
            if (r9 == r8) goto L8b
            r6.add(r1, r3)
            goto L81
        L8b:
            org.apache.commons.lang3.time.b$a r8 = new org.apache.commons.lang3.time.b$a
            r8.<init>(r5, r6)
            return r8
        L91:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "The date must not be null"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.b.F(java.util.Calendar, int):java.util.Iterator");
    }

    public static Iterator<Calendar> G(Date date, int i7) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return F(calendar, i7);
    }

    private static void H(Calendar calendar, int i7, int i8) {
        int i9;
        boolean z7;
        char c7;
        if (calendar.get(1) > 280000000) {
            throw new ArithmeticException("Calendar value too large for accurate calculations");
        }
        if (i7 == 14) {
            return;
        }
        Date time = calendar.getTime();
        long time2 = time.getTime();
        int i10 = calendar.get(14);
        if (i8 == 0 || i10 < 500) {
            time2 -= (long) i10;
        }
        boolean z8 = i7 == 13;
        int i11 = calendar.get(13);
        if (!z8 && (i8 == 0 || i11 < 30)) {
            time2 -= ((long) i11) * 1000;
        }
        if (i7 == 12) {
            z8 = true;
        }
        int i12 = calendar.get(12);
        if (!z8 && (i8 == 0 || i12 < 30)) {
            time2 -= ((long) i12) * 60000;
        }
        if (time.getTime() != time2) {
            time.setTime(time2);
            calendar.setTime(time);
        }
        boolean z9 = false;
        for (int[] iArr : f151199f) {
            for (int i13 : iArr) {
                if (i13 == i7) {
                    if (i8 == 2 || (i8 == 1 && z9)) {
                        if (i7 == 1001) {
                            if (calendar.get(5) == 1) {
                                calendar.add(5, 15);
                                return;
                            } else {
                                calendar.add(5, -15);
                                calendar.add(2, 1);
                                return;
                            }
                        }
                        if (i7 != 9) {
                            calendar.add(iArr[0], 1);
                            return;
                        } else if (calendar.get(11) == 0) {
                            calendar.add(11, 12);
                            return;
                        } else {
                            calendar.add(11, -12);
                            calendar.add(5, 1);
                            return;
                        }
                    }
                    return;
                }
            }
            if (i7 != 9) {
                if (i7 == 1001 && iArr[0] == 5) {
                    int i14 = calendar.get(5);
                    int i15 = i14 - 1;
                    i9 = i15 >= 15 ? i14 - 16 : i15;
                    z9 = i9 > 7;
                    z7 = true;
                }
                i9 = 0;
                z7 = false;
            } else {
                if (iArr[0] == 11) {
                    int i16 = calendar.get(11);
                    if (i16 >= 12) {
                        i16 -= 12;
                    }
                    int i17 = i16;
                    z9 = i17 >= 6;
                    i9 = i17;
                    z7 = true;
                }
                i9 = 0;
                z7 = false;
            }
            if (z7) {
                c7 = 0;
            } else {
                c7 = 0;
                int actualMinimum = calendar.getActualMinimum(iArr[0]);
                int actualMaximum = calendar.getActualMaximum(iArr[0]);
                int i18 = calendar.get(iArr[0]) - actualMinimum;
                z9 = i18 > (actualMaximum - actualMinimum) / 2;
                i9 = i18;
            }
            if (i9 != 0) {
                int i19 = iArr[c7];
                calendar.set(i19, calendar.get(i19) - i9);
            }
        }
        throw new IllegalArgumentException("The field " + i7 + " is not supported");
    }

    public static Date I(String str, String... strArr) throws ParseException {
        return K(str, strArr, true);
    }

    public static Date J(String str, String... strArr) throws ParseException {
        return K(str, strArr, false);
    }

    private static Date K(String str, String[] strArr, boolean z7) throws ParseException {
        if (str == null || strArr == null) {
            throw new IllegalArgumentException("Date and Patterns must not be null");
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
        simpleDateFormat.setLenient(z7);
        ParsePosition parsePosition = new ParsePosition(0);
        for (String str2 : strArr) {
            simpleDateFormat.applyPattern(str2.endsWith("ZZ") ? str2.substring(0, str2.length() - 1) : str2);
            parsePosition.setIndex(0);
            String strReplaceAll = str2.endsWith("ZZ") ? str.replaceAll("([-+][0-9][0-9]):([0-9][0-9])$", "$1$2") : str;
            Date date = simpleDateFormat.parse(strReplaceAll, parsePosition);
            if (date != null && parsePosition.getIndex() == strReplaceAll.length()) {
                return date;
            }
        }
        throw new ParseException("Unable to parse the date: " + str, -1);
    }

    public static Calendar L(Calendar calendar, int i7) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        H(calendar2, i7, 1);
        return calendar2;
    }

    public static Date M(Object obj, int i7) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return N((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return L((Calendar) obj, i7).getTime();
        }
        throw new ClassCastException("Could not round " + obj);
    }

    public static Date N(Date date, int i7) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        H(calendar, i7, 1);
        return calendar.getTime();
    }

    private static Date O(Date date, int i7, int i8) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        calendar.setTime(date);
        calendar.set(i7, i8);
        return calendar.getTime();
    }

    public static Date P(Date date, int i7) {
        return O(date, 5, i7);
    }

    public static Date Q(Date date, int i7) {
        return O(date, 11, i7);
    }

    public static Date R(Date date, int i7) {
        return O(date, 14, i7);
    }

    public static Date S(Date date, int i7) {
        return O(date, 12, i7);
    }

    public static Date T(Date date, int i7) {
        return O(date, 2, i7);
    }

    public static Date U(Date date, int i7) {
        return O(date, 13, i7);
    }

    public static Date V(Date date, int i7) {
        return O(date, 1, i7);
    }

    public static Calendar W(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static Calendar X(Calendar calendar, int i7) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        H(calendar2, i7, 0);
        return calendar2;
    }

    public static Date Y(Object obj, int i7) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return Z((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return X((Calendar) obj, i7).getTime();
        }
        throw new ClassCastException("Could not truncate " + obj);
    }

    public static Date Z(Date date, int i7) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        H(calendar, i7, 0);
        return calendar.getTime();
    }

    private static Date a(Date date, int i7, int i8) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(i7, i8);
        return calendar.getTime();
    }

    public static int a0(Calendar calendar, Calendar calendar2, int i7) {
        return X(calendar, i7).compareTo(X(calendar2, i7));
    }

    public static Date b(Date date, int i7) {
        return a(date, 5, i7);
    }

    public static int b0(Date date, Date date2, int i7) {
        return Z(date, i7).compareTo(Z(date2, i7));
    }

    public static Date c(Date date, int i7) {
        return a(date, 11, i7);
    }

    public static boolean c0(Calendar calendar, Calendar calendar2, int i7) {
        return a0(calendar, calendar2, i7) == 0;
    }

    public static Date d(Date date, int i7) {
        return a(date, 14, i7);
    }

    public static boolean d0(Date date, Date date2, int i7) {
        return b0(date, date2, i7) == 0;
    }

    public static Date e(Date date, int i7) {
        return a(date, 12, i7);
    }

    public static Date f(Date date, int i7) {
        return a(date, 2, i7);
    }

    public static Date g(Date date, int i7) {
        return a(date, 13, i7);
    }

    public static Date h(Date date, int i7) {
        return a(date, 3, i7);
    }

    public static Date i(Date date, int i7) {
        return a(date, 1, i7);
    }

    public static Calendar j(Calendar calendar, int i7) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar2 = (Calendar) calendar.clone();
        H(calendar2, i7, 2);
        return calendar2;
    }

    public static Date k(Object obj, int i7) {
        if (obj == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        if (obj instanceof Date) {
            return l((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return j((Calendar) obj, i7).getTime();
        }
        throw new ClassCastException("Could not find ceiling of for type: " + obj.getClass());
    }

    public static Date l(Date date, int i7) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        H(calendar, i7, 2);
        return calendar.getTime();
    }

    private static long m(Calendar calendar, int i7, int i8) {
        if (calendar == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        long jY = y(i8);
        long j7 = i7 != 1 ? i7 != 2 ? 0L : (((long) calendar.get(5)) * f151197d) / jY : (((long) calendar.get(6)) * f151197d) / jY;
        if (i7 == 1 || i7 == 2 || i7 == 5 || i7 == 6) {
            j7 += (((long) calendar.get(11)) * f151196c) / jY;
        } else {
            switch (i7) {
                case 11:
                    break;
                case 12:
                    j7 += (((long) calendar.get(13)) * 1000) / jY;
                case 13:
                    return j7 + (((long) calendar.get(14)) / jY);
                case 14:
                    return j7;
                default:
                    throw new IllegalArgumentException("The fragment " + i7 + " is not supported");
            }
        }
        j7 += (((long) calendar.get(12)) * 60000) / jY;
        j7 += (((long) calendar.get(13)) * 1000) / jY;
        return j7 + (((long) calendar.get(14)) / jY);
    }

    private static long n(Date date, int i7, int i8) {
        if (date == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return m(calendar, i7, i8);
    }

    public static long o(Calendar calendar, int i7) {
        return m(calendar, i7, 6);
    }

    public static long p(Date date, int i7) {
        return n(date, i7, 6);
    }

    public static long q(Calendar calendar, int i7) {
        return m(calendar, i7, 11);
    }

    public static long r(Date date, int i7) {
        return n(date, i7, 11);
    }

    public static long s(Calendar calendar, int i7) {
        return m(calendar, i7, 14);
    }

    public static long t(Date date, int i7) {
        return n(date, i7, 14);
    }

    public static long u(Calendar calendar, int i7) {
        return m(calendar, i7, 12);
    }

    public static long v(Date date, int i7) {
        return n(date, i7, 12);
    }

    public static long w(Calendar calendar, int i7) {
        return m(calendar, i7, 13);
    }

    public static long x(Date date, int i7) {
        return n(date, i7, 13);
    }

    private static long y(int i7) {
        if (i7 == 5 || i7 == 6) {
            return f151197d;
        }
        switch (i7) {
            case 11:
                return f151196c;
            case 12:
                return 60000L;
            case 13:
                return 1000L;
            case 14:
                return 1L;
            default:
                throw new IllegalArgumentException("The unit " + i7 + " cannot be represented is milleseconds");
        }
    }

    public static boolean z(Calendar calendar, Calendar calendar2) {
        if (calendar == null || calendar2 == null) {
            throw new IllegalArgumentException("The date must not be null");
        }
        return calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }
}
