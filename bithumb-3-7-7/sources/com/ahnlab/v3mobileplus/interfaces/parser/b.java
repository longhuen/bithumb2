package com.ahnlab.v3mobileplus.interfaces.parser;

import java.io.IOException;
import java.io.PrintStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Properties f33529a = new Properties();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Properties> f33530b = new HashMap();

    private static class a<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Enumeration<E> f33531a;

        public a(Enumeration<E> enumeration) {
            this.f33531a = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f33531a.hasMoreElements();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.f33531a.nextElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't change underlying enumeration");
        }
    }

    /* JADX INFO: renamed from: com.ahnlab.v3mobileplus.interfaces.parser.b$b, reason: collision with other inner class name */
    enum EnumC0277b {
        NORMAL,
        ESCAPE,
        ESC_CRNL,
        COMMENT
    }

    private void a(StringBuilder sb, String str, String str2) {
        if (sb == null || str2 == null || sb.length() <= 0) {
            return;
        }
        String strTrim = sb.toString().trim();
        sb.delete(0, sb.length());
        if (str == null) {
            k(str2, strTrim);
        } else {
            l(str, str2, strTrim);
        }
    }

    private static String c(String str) {
        return str.replaceAll("\\\\", "\\\\\\\\").replaceAll(";", "\\\\;").replaceAll("#", "\\\\#").replaceAll("(\r?\n|\r)", "\\\\$1");
    }

    public void b(PrintStream printStream) throws IOException {
        Iterator<String> itH = h();
        while (itH.hasNext()) {
            String next = itH.next();
            printStream.printf("%s = %s\n", next, c(d(next)));
        }
        Iterator<String> itJ = j();
        while (itJ.hasNext()) {
            String next2 = itJ.next();
            printStream.printf("\n[%s]\n", next2);
            Iterator<String> itI = i(next2);
            while (itI.hasNext()) {
                String next3 = itI.next();
                printStream.printf("%s = %s\n", next3, c(e(next2, next3)));
            }
        }
    }

    public String d(String str) {
        return this.f33529a.getProperty(str);
    }

    public String e(String str, String str2) {
        Properties properties = this.f33530b.get(str);
        if (properties == null) {
            return null;
        }
        return properties.getProperty(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(java.io.InputStream r17) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r1]
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r3 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.NORMAL
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
            r7 = r17
            r8 = 0
            r9 = 0
            r10 = 0
        L13:
            int r11 = r7.read(r2, r5, r1)
            r12 = 0
        L18:
            if (r12 >= r11) goto Lb0
            r13 = r2[r12]
            char r13 = (char) r13
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r14 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.COMMENT
            r15 = 13
            r1 = 10
            if (r3 != r14) goto L2b
            if (r13 == r15) goto L29
            if (r13 != r1) goto Laa
        L29:
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r3 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.NORMAL
        L2b:
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r6 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.ESCAPE
            if (r3 != r6) goto L3c
            if (r13 == r15) goto L38
            if (r13 != r1) goto L34
            goto L38
        L34:
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r3 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.NORMAL
            goto Laa
        L38:
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r3 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.ESC_CRNL
            goto Laa
        L3c:
            if (r13 == r1) goto L9a
            if (r13 == r15) goto L9a
            r1 = 35
            if (r13 == r1) goto L98
            r1 = 59
            if (r13 == r1) goto L98
            r1 = 61
            if (r13 == r1) goto L81
            switch(r13) {
                case 91: goto L77;
                case 92: goto L75;
                case 93: goto L53;
                default: goto L4f;
            }
        L4f:
            r4.append(r13)
            goto Laa
        L53:
            if (r8 == 0) goto L71
            java.lang.String r1 = r4.toString()
            java.lang.String r1 = r1.trim()
            int r6 = r4.length()
            r4.delete(r5, r6)
            java.util.Map<java.lang.String, java.util.Properties> r6 = r0.f33530b
            java.util.Properties r8 = new java.util.Properties
            r8.<init>()
            r6.put(r1, r8)
            r9 = r1
            r8 = 0
            goto Laa
        L71:
            r4.append(r13)
            goto Laa
        L75:
            r3 = r6
            goto Laa
        L77:
            int r1 = r4.length()
            r4.delete(r5, r1)
            r1 = 1
            r8 = 1
            goto Laa
        L81:
            if (r10 != 0) goto L94
            java.lang.String r1 = r4.toString()
            java.lang.String r1 = r1.trim()
            int r6 = r4.length()
            r4.delete(r5, r6)
            r10 = r1
            goto Laa
        L94:
            r4.append(r13)
            goto Laa
        L98:
            r3 = r14
            goto Laa
        L9a:
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r6 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.ESC_CRNL
            if (r3 != r6) goto La6
            if (r13 != r1) goto La6
            r4.append(r13)
            com.ahnlab.v3mobileplus.interfaces.parser.b$b r3 = com.ahnlab.v3mobileplus.interfaces.parser.b.EnumC0277b.NORMAL
            goto Laa
        La6:
            r0.a(r4, r9, r10)
            r10 = 0
        Laa:
            int r12 = r12 + 1
            r1 = 4096(0x1000, float:5.74E-42)
            goto L18
        Lb0:
            if (r11 >= 0) goto Lb6
            r0.a(r4, r9, r10)
            return
        Lb6:
            r1 = 4096(0x1000, float:5.74E-42)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahnlab.v3mobileplus.interfaces.parser.b.f(java.io.InputStream):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(java.io.InputStream r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahnlab.v3mobileplus.interfaces.parser.b.g(java.io.InputStream):void");
    }

    public Iterator<String> h() {
        return new a(this.f33529a.propertyNames());
    }

    public Iterator<String> i(String str) {
        Properties properties = this.f33530b.get(str);
        if (properties == null) {
            return null;
        }
        return new a(properties.propertyNames());
    }

    public Iterator<String> j() {
        return this.f33530b.keySet().iterator();
    }

    public void k(String str, String str2) {
        this.f33529a.setProperty(str, str2);
    }

    public void l(String str, String str2, String str3) {
        Properties properties = this.f33530b.get(str);
        if (properties == null) {
            properties = new Properties();
            this.f33530b.put(str, properties);
        }
        properties.setProperty(str2, str3);
    }
}
