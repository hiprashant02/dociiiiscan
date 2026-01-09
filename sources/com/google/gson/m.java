package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
/* compiled from: JsonPrimitive.java */
/* loaded from: classes2.dex */
public final class m extends i {

    /* renamed from: a  reason: collision with root package name */
    private final Object f20148a;

    public m(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f20148a = bool;
    }

    private static boolean r(m mVar) {
        Object obj = mVar.f20148a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        if (!(number instanceof BigInteger) && !(number instanceof Long) && !(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            return false;
        }
        return true;
    }

    @Override // com.google.gson.i
    public BigDecimal a() {
        Object obj = this.f20148a;
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        return new BigDecimal(j());
    }

    @Override // com.google.gson.i
    public boolean b() {
        if (q()) {
            return ((Boolean) this.f20148a).booleanValue();
        }
        return Boolean.parseBoolean(j());
    }

    @Override // com.google.gson.i
    public byte c() {
        if (s()) {
            return p().byteValue();
        }
        return Byte.parseByte(j());
    }

    @Override // com.google.gson.i
    public float d() {
        if (s()) {
            return p().floatValue();
        }
        return Float.parseFloat(j());
    }

    @Override // com.google.gson.i
    public int e() {
        if (s()) {
            return p().intValue();
        }
        return Integer.parseInt(j());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f20148a == null) {
            if (mVar.f20148a == null) {
                return true;
            }
            return false;
        } else if (r(this) && r(mVar)) {
            if (p().longValue() == mVar.p().longValue()) {
                return true;
            }
            return false;
        } else {
            Object obj2 = this.f20148a;
            if ((obj2 instanceof Number) && (mVar.f20148a instanceof Number)) {
                double doubleValue = p().doubleValue();
                double doubleValue2 = mVar.p().doubleValue();
                if (doubleValue == doubleValue2) {
                    return true;
                }
                if (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2)) {
                    return true;
                }
                return false;
            }
            return obj2.equals(mVar.f20148a);
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f20148a == null) {
            return 31;
        }
        if (r(this)) {
            doubleToLongBits = p().longValue();
        } else {
            Object obj = this.f20148a;
            if (obj instanceof Number) {
                doubleToLongBits = Double.doubleToLongBits(p().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    @Override // com.google.gson.i
    public long i() {
        if (s()) {
            return p().longValue();
        }
        return Long.parseLong(j());
    }

    @Override // com.google.gson.i
    public String j() {
        Object obj = this.f20148a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (s()) {
            return p().toString();
        }
        if (q()) {
            return ((Boolean) this.f20148a).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f20148a.getClass());
    }

    public double o() {
        if (s()) {
            return p().doubleValue();
        }
        return Double.parseDouble(j());
    }

    public Number p() {
        Object obj = this.f20148a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new com.google.gson.internal.f((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public boolean q() {
        return this.f20148a instanceof Boolean;
    }

    public boolean s() {
        return this.f20148a instanceof Number;
    }

    public boolean t() {
        return this.f20148a instanceof String;
    }

    public m(Number number) {
        Objects.requireNonNull(number);
        this.f20148a = number;
    }

    public m(String str) {
        Objects.requireNonNull(str);
        this.f20148a = str;
    }
}
