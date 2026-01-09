package com.google.gson.internal;

import java.math.BigDecimal;
/* compiled from: LazilyParsedNumber.java */
/* loaded from: classes2.dex */
public final class f extends Number {

    /* renamed from: a  reason: collision with root package name */
    private final String f20095a;

    public f(String str) {
        this.f20095a = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f20095a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f20095a;
        String str2 = ((f) obj).f20095a;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f20095a);
    }

    public int hashCode() {
        return this.f20095a.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f20095a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f20095a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f20095a).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f20095a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f20095a).longValue();
        }
    }

    public String toString() {
        return this.f20095a;
    }
}
