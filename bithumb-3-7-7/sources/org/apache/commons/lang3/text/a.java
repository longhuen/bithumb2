package org.apache.commons.lang3.text;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;

/* JADX INFO: loaded from: classes6.dex */
public class a extends Format {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f151125c = -4329119827877627683L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Format f151126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Format f151127b;

    public a(Format format, Format format2) {
        this.f151126a = format;
        this.f151127b = format2;
    }

    public Format a() {
        return this.f151127b;
    }

    public Format b() {
        return this.f151126a;
    }

    public String c(String str) throws ParseException {
        return format(parseObject(str));
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        return this.f151127b.format(obj, stringBuffer, fieldPosition);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return this.f151126a.parseObject(str, parsePosition);
    }
}
