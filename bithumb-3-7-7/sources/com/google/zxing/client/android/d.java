package com.google.zxing.client.android;

import android.content.Intent;
import com.google.zxing.client.android.g;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f103528a = Pattern.compile(",");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Set<com.google.zxing.a> f103529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Set<com.google.zxing.a> f103530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<com.google.zxing.a> f103531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Set<com.google.zxing.a> f103532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Set<com.google.zxing.a> f103533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Set<com.google.zxing.a> f103534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final Set<com.google.zxing.a> f103535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<String, Set<com.google.zxing.a>> f103536i;

    static {
        EnumSet enumSetOf = EnumSet.of(com.google.zxing.a.QR_CODE);
        f103532e = enumSetOf;
        EnumSet enumSetOf2 = EnumSet.of(com.google.zxing.a.DATA_MATRIX);
        f103533f = enumSetOf2;
        EnumSet enumSetOf3 = EnumSet.of(com.google.zxing.a.AZTEC);
        f103534g = enumSetOf3;
        EnumSet enumSetOf4 = EnumSet.of(com.google.zxing.a.PDF_417);
        f103535h = enumSetOf4;
        EnumSet enumSetOf5 = EnumSet.of(com.google.zxing.a.UPC_A, com.google.zxing.a.UPC_E, com.google.zxing.a.EAN_13, com.google.zxing.a.EAN_8, com.google.zxing.a.RSS_14, com.google.zxing.a.RSS_EXPANDED);
        f103529b = enumSetOf5;
        EnumSet enumSetOf6 = EnumSet.of(com.google.zxing.a.CODE_39, com.google.zxing.a.CODE_93, com.google.zxing.a.CODE_128, com.google.zxing.a.ITF, com.google.zxing.a.CODABAR);
        f103530c = enumSetOf6;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        f103531d = enumSetCopyOf;
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        f103536i = map;
        map.put(g.a.f103553d, enumSetCopyOf);
        map.put(g.a.f103552c, enumSetOf5);
        map.put(g.a.f103554e, enumSetOf);
        map.put(g.a.f103555f, enumSetOf2);
        map.put(g.a.f103556g, enumSetOf3);
        map.put(g.a.f103557h, enumSetOf4);
    }

    private d() {
    }

    public static Set<com.google.zxing.a> a(Intent intent) {
        String stringExtra = intent.getStringExtra(g.a.f103558i);
        return b(stringExtra != null ? Arrays.asList(f103528a.split(stringExtra)) : null, intent.getStringExtra(g.a.f103551b));
    }

    private static Set<com.google.zxing.a> b(Iterable<String> iterable, String str) {
        if (iterable != null) {
            EnumSet enumSetNoneOf = EnumSet.noneOf(com.google.zxing.a.class);
            try {
                Iterator<String> it = iterable.iterator();
                while (it.hasNext()) {
                    enumSetNoneOf.add(com.google.zxing.a.valueOf(it.next()));
                }
                return enumSetNoneOf;
            } catch (IllegalArgumentException unused) {
            }
        }
        if (str != null) {
            return f103536i.get(str);
        }
        return null;
    }
}
