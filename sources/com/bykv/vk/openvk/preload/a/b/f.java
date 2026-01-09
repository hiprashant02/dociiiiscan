package com.bykv.vk.openvk.preload.a.b;

import java.math.BigDecimal;
/* compiled from: LazilyParsedNumber.java */
/* loaded from: classes.dex */
public final class f extends Number {

    /* renamed from: a  reason: collision with root package name */
    private final String f10218a;

    public f(String str) {
        this.f10218a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f10218a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f10218a;
        String str2 = ((f) obj).f10218a;
        if (str == str2 || str.equals(str2)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f10218a);
    }

    public final int hashCode() {
        return this.f10218a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f10218a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f10218a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f10218a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f10218a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f10218a).longValue();
        }
    }

    public final String toString() {
        return this.f10218a;
    }
}
