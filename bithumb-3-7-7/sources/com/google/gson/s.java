package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f102347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f102348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f102349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f102350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ s[] f102351e;

    enum a extends s {
        a(String str, int i7) {
            super(str, i7, null);
        }

        @Override // com.google.gson.t
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double a(com.google.gson.stream.a aVar) throws IOException {
            return Double.valueOf(aVar.s());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f102347a = aVar;
        s sVar = new s("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.s.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.t
            public Number a(com.google.gson.stream.a aVar2) throws IOException {
                return new com.google.gson.internal.g(aVar2.D());
            }
        };
        f102348b = sVar;
        s sVar2 = new s("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.s.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.t
            public Number a(com.google.gson.stream.a aVar2) throws JsonParseException, IOException {
                String strD = aVar2.D();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strD));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strD);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!aVar2.n()) {
                                throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.l());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e7) {
                    throw new JsonParseException("Cannot parse " + strD + "; at path " + aVar2.l(), e7);
                }
            }
        };
        f102349c = sVar2;
        s sVar3 = new s("BIG_DECIMAL", 3) { // from class: com.google.gson.s.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.t
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public BigDecimal a(com.google.gson.stream.a aVar2) throws IOException {
                String strD = aVar2.D();
                try {
                    return new BigDecimal(strD);
                } catch (NumberFormatException e7) {
                    throw new JsonParseException("Cannot parse " + strD + "; at path " + aVar2.l(), e7);
                }
            }
        };
        f102350d = sVar3;
        f102351e = new s[]{aVar, sVar, sVar2, sVar3};
    }

    private s(String str, int i7) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f102351e.clone();
    }

    /* synthetic */ s(String str, int i7, a aVar) {
        this(str, i7);
    }
}
