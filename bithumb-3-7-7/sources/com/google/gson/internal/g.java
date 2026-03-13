package com.google.gson.internal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f102293a;

    public g(String str) {
        this.f102293a = str;
    }

    private void a(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object b() throws ObjectStreamException {
        return new BigDecimal(this.f102293a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f102293a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        String str = this.f102293a;
        String str2 = ((g) obj).f102293a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f102293a);
    }

    public int hashCode() {
        return this.f102293a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f102293a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f102293a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f102293a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f102293a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f102293a).longValue();
        }
    }

    public String toString() {
        return this.f102293a;
    }
}
