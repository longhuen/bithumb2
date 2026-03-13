package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements com.google.gson.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f102061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f102062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f102063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f102064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f102065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f102066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f102067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ c[] f102068h;

    enum a extends c {
        a(String str, int i7) {
            super(str, i7, null);
        }

        @Override // com.google.gson.d
        public String translateName(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f102061a = aVar;
        c cVar = new c("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.c.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String translateName(Field field) {
                return c.b(field.getName());
            }
        };
        f102062b = cVar;
        c cVar2 = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.c.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String translateName(Field field) {
                return c.b(c.a(field.getName(), ' '));
            }
        };
        f102063c = cVar2;
        c cVar3 = new c("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.c.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String translateName(Field field) {
                return c.a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f102064d = cVar3;
        c cVar4 = new c("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.google.gson.c.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String translateName(Field field) {
                return c.a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f102065e = cVar4;
        c cVar5 = new c("LOWER_CASE_WITH_DASHES", 5) { // from class: com.google.gson.c.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String translateName(Field field) {
                return c.a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f102066f = cVar5;
        c cVar6 = new c("LOWER_CASE_WITH_DOTS", 6) { // from class: com.google.gson.c.g
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.d
            public String translateName(Field field) {
                return c.a(field.getName(), org.apache.commons.lang3.k.f151057a).toLowerCase(Locale.ENGLISH);
            }
        };
        f102067g = cVar6;
        f102068h = new c[]{aVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
    }

    private c(String str, int i7) {
    }

    static String a(String str, char c7) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c7);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    static String b(String str) {
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i7 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i7) + upperCase + str.substring(i7 + 1);
            }
        }
        return str;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f102068h.clone();
    }

    /* synthetic */ c(String str, int i7, a aVar) {
        this(str, i7);
    }
}
