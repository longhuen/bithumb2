package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.commons.lang3.t;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f151211a = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S'S'";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object f151212b = "y";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f151213c = "M";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Object f151214d = "d";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Object f151215e = "H";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Object f151216f = "m";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Object f151217g = "s";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final Object f151218h = "S";

    static String a(a[] aVarArr, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z7) {
        StringBuffer stringBuffer = new StringBuffer();
        int i14 = i13;
        boolean z8 = false;
        for (a aVar : aVarArr) {
            Object objC = aVar.c();
            int iB = aVar.b();
            if (objC instanceof StringBuffer) {
                stringBuffer.append(objC.toString());
            } else {
                if (objC == f151212b) {
                    String string = Integer.toString(i7);
                    if (z7) {
                        string = t.E0(string, iB, '0');
                    }
                    stringBuffer.append(string);
                } else if (objC == f151213c) {
                    String string2 = Integer.toString(i8);
                    if (z7) {
                        string2 = t.E0(string2, iB, '0');
                    }
                    stringBuffer.append(string2);
                } else if (objC == f151214d) {
                    String string3 = Integer.toString(i9);
                    if (z7) {
                        string3 = t.E0(string3, iB, '0');
                    }
                    stringBuffer.append(string3);
                } else if (objC == f151215e) {
                    String string4 = Integer.toString(i10);
                    if (z7) {
                        string4 = t.E0(string4, iB, '0');
                    }
                    stringBuffer.append(string4);
                } else if (objC == f151216f) {
                    String string5 = Integer.toString(i11);
                    if (z7) {
                        string5 = t.E0(string5, iB, '0');
                    }
                    stringBuffer.append(string5);
                } else if (objC == f151217g) {
                    String string6 = Integer.toString(i12);
                    if (z7) {
                        string6 = t.E0(string6, iB, '0');
                    }
                    stringBuffer.append(string6);
                    z8 = true;
                } else if (objC == f151218h) {
                    if (z8) {
                        i14 += 1000;
                        String string7 = Integer.toString(i14);
                        if (z7) {
                            string7 = t.E0(string7, iB, '0');
                        }
                        stringBuffer.append(string7.substring(1));
                    } else {
                        String string8 = Integer.toString(i14);
                        if (z7) {
                            string8 = t.E0(string8, iB, '0');
                        }
                        stringBuffer.append(string8);
                    }
                }
                z8 = false;
            }
        }
        return stringBuffer.toString();
    }

    public static String b(long j7, String str) {
        return c(j7, str, true);
    }

    public static String c(long j7, String str, boolean z7) {
        int i7;
        int i8;
        int i9;
        int i10;
        a[] aVarArrJ = j(str);
        if (a.a(aVarArrJ, f151214d)) {
            int i11 = (int) (j7 / b.f151197d);
            j7 -= ((long) i11) * b.f151197d;
            i7 = i11;
        } else {
            i7 = 0;
        }
        if (a.a(aVarArrJ, f151215e)) {
            int i12 = (int) (j7 / b.f151196c);
            j7 -= ((long) i12) * b.f151196c;
            i8 = i12;
        } else {
            i8 = 0;
        }
        if (a.a(aVarArrJ, f151216f)) {
            int i13 = (int) (j7 / 60000);
            j7 -= ((long) i13) * 60000;
            i9 = i13;
        } else {
            i9 = 0;
        }
        if (a.a(aVarArrJ, f151217g)) {
            int i14 = (int) (j7 / 1000);
            j7 -= ((long) i14) * 1000;
            i10 = i14;
        } else {
            i10 = 0;
        }
        return a(aVarArrJ, 0, 0, i7, i8, i9, i10, a.a(aVarArrJ, f151218h) ? (int) j7 : 0, z7);
    }

    public static String d(long j7) {
        return b(j7, "H:mm:ss.SSS");
    }

    public static String e(long j7) {
        return c(j7, f151211a, false);
    }

    public static String f(long j7, boolean z7, boolean z8) {
        String strB = b(j7, "d' days 'H' hours 'm' minutes 's' seconds'");
        if (z7) {
            strB = " " + strB;
            String strG1 = t.g1(strB, " 0 days", "");
            if (strG1.length() != strB.length()) {
                String strG12 = t.g1(strG1, " 0 hours", "");
                if (strG12.length() != strG1.length()) {
                    strB = t.g1(strG12, " 0 minutes", "");
                    if (strB.length() != strB.length()) {
                        strB = t.g1(strB, " 0 seconds", "");
                    }
                } else {
                    strB = strG1;
                }
            }
            if (strB.length() != 0) {
                strB = strB.substring(1);
            }
        }
        if (z8) {
            String strG13 = t.g1(strB, " 0 seconds", "");
            if (strG13.length() != strB.length()) {
                strB = t.g1(strG13, " 0 minutes", "");
                if (strB.length() != strG13.length()) {
                    String strG14 = t.g1(strB, " 0 hours", "");
                    if (strG14.length() != strB.length()) {
                        strB = t.g1(strG14, " 0 days", "");
                    }
                } else {
                    strB = strG13;
                }
            }
        }
        return t.g1(t.g1(t.g1(t.g1(" " + strB, " 1 seconds", " 1 second"), " 1 minutes", " 1 minute"), " 1 hours", " 1 hour"), " 1 days", " 1 day").trim();
    }

    public static String g(long j7, long j8, String str) {
        return h(j7, j8, str, true, TimeZone.getDefault());
    }

    public static String h(long j7, long j8, String str, boolean z7, TimeZone timeZone) {
        int i7;
        int i8;
        int i9;
        a[] aVarArrJ = j(str);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date(j7));
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(new Date(j8));
        int i10 = calendar2.get(14) - calendar.get(14);
        int i11 = calendar2.get(13) - calendar.get(13);
        int i12 = calendar2.get(12) - calendar.get(12);
        int i13 = calendar2.get(11) - calendar.get(11);
        int actualMaximum = calendar2.get(5) - calendar.get(5);
        int i14 = calendar2.get(2) - calendar.get(2);
        int i15 = calendar2.get(1) - calendar.get(1);
        while (i10 < 0) {
            i10 += 1000;
            i11--;
        }
        while (i11 < 0) {
            i11 += 60;
            i12--;
        }
        while (i12 < 0) {
            i12 += 60;
            i13--;
        }
        while (i13 < 0) {
            i13 += 24;
            actualMaximum--;
        }
        int i16 = 0;
        if (a.a(aVarArrJ, f151213c)) {
            while (actualMaximum < 0) {
                actualMaximum += calendar.getActualMaximum(5);
                i14--;
                calendar.add(2, 1);
            }
            while (i14 < 0) {
                i14 += 12;
                i15--;
            }
            if (!a.a(aVarArrJ, f151212b) && i15 != 0) {
                while (i15 != 0) {
                    i14 += i15 * 12;
                    i15 = 0;
                }
            }
            i7 = i14;
        } else {
            if (!a.a(aVarArrJ, f151212b)) {
                int i17 = calendar2.get(1);
                if (i14 < 0) {
                    i17--;
                }
                while (calendar.get(1) != i17) {
                    int actualMaximum2 = actualMaximum + (calendar.getActualMaximum(6) - calendar.get(6));
                    if ((calendar instanceof GregorianCalendar) && calendar.get(2) == 1 && calendar.get(5) == 29) {
                        actualMaximum2++;
                    }
                    calendar.add(1, 1);
                    actualMaximum = actualMaximum2 + calendar.get(6);
                }
                i15 = 0;
            }
            while (calendar.get(2) != calendar2.get(2)) {
                actualMaximum += calendar.getActualMaximum(5);
                calendar.add(2, 1);
            }
            i7 = 0;
            while (actualMaximum < 0) {
                actualMaximum += calendar.getActualMaximum(5);
                i7--;
                calendar.add(2, 1);
            }
        }
        int i18 = i15;
        if (a.a(aVarArrJ, f151214d)) {
            i8 = actualMaximum;
        } else {
            i13 += actualMaximum * 24;
            i8 = 0;
        }
        if (!a.a(aVarArrJ, f151215e)) {
            i12 += i13 * 60;
            i13 = 0;
        }
        if (!a.a(aVarArrJ, f151216f)) {
            i11 += i12 * 60;
            i12 = 0;
        }
        if (a.a(aVarArrJ, f151217g)) {
            i9 = i10;
            i16 = i11;
        } else {
            i9 = i10 + (i11 * 1000);
        }
        return a(aVarArrJ, i18, i7, i8, i13, i12, i16, i9, z7);
    }

    public static String i(long j7, long j8) {
        return h(j7, j8, f151211a, false, TimeZone.getDefault());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static org.apache.commons.lang3.time.c.a[] j(java.lang.String r10) {
        /*
            char[] r10 = r10.toCharArray()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.length
            r0.<init>(r1)
            int r1 = r10.length
            r2 = 0
            r3 = 0
            r6 = r3
            r7 = r6
            r4 = 0
            r5 = 0
        L11:
            if (r4 >= r1) goto L97
            char r8 = r10[r4]
            r9 = 39
            if (r5 == 0) goto L20
            if (r8 == r9) goto L20
            r6.append(r8)
            goto L93
        L20:
            if (r8 == r9) goto L67
            r9 = 72
            if (r8 == r9) goto L64
            r9 = 77
            if (r8 == r9) goto L61
            r9 = 83
            if (r8 == r9) goto L5e
            r9 = 100
            if (r8 == r9) goto L5b
            r9 = 109(0x6d, float:1.53E-43)
            if (r8 == r9) goto L58
            r9 = 115(0x73, float:1.61E-43)
            if (r8 == r9) goto L55
            r9 = 121(0x79, float:1.7E-43)
            if (r8 == r9) goto L52
            if (r6 != 0) goto L4d
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>()
            org.apache.commons.lang3.time.c$a r9 = new org.apache.commons.lang3.time.c$a
            r9.<init>(r6)
            r0.add(r9)
        L4d:
            r6.append(r8)
        L50:
            r8 = r3
            goto L7c
        L52:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151212b
            goto L7c
        L55:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151217g
            goto L7c
        L58:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151216f
            goto L7c
        L5b:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151214d
            goto L7c
        L5e:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151218h
            goto L7c
        L61:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151213c
            goto L7c
        L64:
            java.lang.Object r8 = org.apache.commons.lang3.time.c.f151215e
            goto L7c
        L67:
            if (r5 == 0) goto L6d
            r6 = r3
            r8 = r6
            r5 = 0
            goto L7c
        L6d:
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>()
            org.apache.commons.lang3.time.c$a r5 = new org.apache.commons.lang3.time.c$a
            r5.<init>(r6)
            r0.add(r5)
            r5 = 1
            goto L50
        L7c:
            if (r8 == 0) goto L93
            if (r7 == 0) goto L8a
            java.lang.Object r6 = r7.c()
            if (r6 != r8) goto L8a
            r7.d()
            goto L92
        L8a:
            org.apache.commons.lang3.time.c$a r7 = new org.apache.commons.lang3.time.c$a
            r7.<init>(r8)
            r0.add(r7)
        L92:
            r6 = r3
        L93:
            int r4 = r4 + 1
            goto L11
        L97:
            int r10 = r0.size()
            org.apache.commons.lang3.time.c$a[] r10 = new org.apache.commons.lang3.time.c.a[r10]
            java.lang.Object[] r10 = r0.toArray(r10)
            org.apache.commons.lang3.time.c$a[] r10 = (org.apache.commons.lang3.time.c.a[]) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.time.c.j(java.lang.String):org.apache.commons.lang3.time.c$a[]");
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f151219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f151220b;

        a(Object obj) {
            this.f151219a = obj;
            this.f151220b = 1;
        }

        static boolean a(a[] aVarArr, Object obj) {
            for (a aVar : aVarArr) {
                if (aVar.c() == obj) {
                    return true;
                }
            }
            return false;
        }

        int b() {
            return this.f151220b;
        }

        Object c() {
            return this.f151219a;
        }

        void d() {
            this.f151220b++;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f151219a.getClass() != aVar.f151219a.getClass() || this.f151220b != aVar.f151220b) {
                return false;
            }
            Object obj2 = this.f151219a;
            return obj2 instanceof StringBuffer ? obj2.toString().equals(aVar.f151219a.toString()) : obj2 instanceof Number ? obj2.equals(aVar.f151219a) : obj2 == aVar.f151219a;
        }

        public int hashCode() {
            return this.f151219a.hashCode();
        }

        public String toString() {
            return t.X0(this.f151219a.toString(), this.f151220b);
        }

        a(Object obj, int i7) {
            this.f151219a = obj;
            this.f151220b = i7;
        }
    }
}
