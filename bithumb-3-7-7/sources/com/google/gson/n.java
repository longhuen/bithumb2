package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f102341a;

    public n(Boolean bool) {
        this.f102341a = com.google.gson.internal.a.b(bool);
    }

    private static boolean P(n nVar) {
        Object obj = nVar.f102341a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.j
    public long B() {
        return Q() ? C().longValue() : Long.parseLong(G());
    }

    @Override // com.google.gson.j
    public Number C() {
        Object obj = this.f102341a;
        return obj instanceof String ? new com.google.gson.internal.g((String) obj) : (Number) obj;
    }

    @Override // com.google.gson.j
    public short F() {
        return Q() ? C().shortValue() : Short.parseShort(G());
    }

    @Override // com.google.gson.j
    public String G() {
        return Q() ? C().toString() : N() ? ((Boolean) this.f102341a).toString() : (String) this.f102341a;
    }

    @Override // com.google.gson.j
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public n b() {
        return this;
    }

    public boolean N() {
        return this.f102341a instanceof Boolean;
    }

    public boolean Q() {
        return this.f102341a instanceof Number;
    }

    public boolean R() {
        return this.f102341a instanceof String;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f102341a == null) {
            return nVar.f102341a == null;
        }
        if (P(this) && P(nVar)) {
            return C().longValue() == nVar.C().longValue();
        }
        Object obj2 = this.f102341a;
        if (!(obj2 instanceof Number) || !(nVar.f102341a instanceof Number)) {
            return obj2.equals(nVar.f102341a);
        }
        double dDoubleValue = C().doubleValue();
        double dDoubleValue2 = nVar.C().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    @Override // com.google.gson.j
    public BigDecimal h() {
        Object obj = this.f102341a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(this.f102341a.toString());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f102341a == null) {
            return 31;
        }
        if (P(this)) {
            jDoubleToLongBits = C().longValue();
        } else {
            Object obj = this.f102341a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(C().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.j
    public BigInteger i() {
        Object obj = this.f102341a;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(this.f102341a.toString());
    }

    @Override // com.google.gson.j
    public boolean j() {
        return N() ? ((Boolean) this.f102341a).booleanValue() : Boolean.parseBoolean(G());
    }

    @Override // com.google.gson.j
    public byte l() {
        return Q() ? C().byteValue() : Byte.parseByte(G());
    }

    @Override // com.google.gson.j
    public char o() {
        return G().charAt(0);
    }

    @Override // com.google.gson.j
    public double p() {
        return Q() ? C().doubleValue() : Double.parseDouble(G());
    }

    @Override // com.google.gson.j
    public float q() {
        return Q() ? C().floatValue() : Float.parseFloat(G());
    }

    @Override // com.google.gson.j
    public int r() {
        return Q() ? C().intValue() : Integer.parseInt(G());
    }

    public n(Number number) {
        this.f102341a = com.google.gson.internal.a.b(number);
    }

    public n(String str) {
        this.f102341a = com.google.gson.internal.a.b(str);
    }

    public n(Character ch) {
        this.f102341a = ((Character) com.google.gson.internal.a.b(ch)).toString();
    }
}
