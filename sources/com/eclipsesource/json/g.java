package com.eclipsesource.json;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
/* compiled from: JsonValue.java */
/* loaded from: classes2.dex */
public abstract class g implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final g f15899a = new b("true");

    /* renamed from: b  reason: collision with root package name */
    public static final g f15900b = new b(TelemetryEventStrings.Value.FALSE);

    /* renamed from: c  reason: collision with root package name */
    public static final g f15901c = new b("null");

    private static String i(String str) {
        if (str.endsWith(".0")) {
            return str.substring(0, str.length() - 2);
        }
        return str;
    }

    public static g n(Reader reader) {
        return new e(reader).h();
    }

    public static g o(String str) {
        try {
            return new e(str).h();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static g p(double d10) {
        if (!Double.isInfinite(d10) && !Double.isNaN(d10)) {
            return new c(i(Double.toString(d10)));
        }
        throw new IllegalArgumentException("Infinite and NaN values not permitted in JSON");
    }

    public static g q(float f10) {
        if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
            return new c(i(Float.toString(f10)));
        }
        throw new IllegalArgumentException("Infinite and NaN values not permitted in JSON");
    }

    public static g r(int i10) {
        return new c(Integer.toString(i10, 10));
    }

    public static g s(long j10) {
        return new c(Long.toString(j10, 10));
    }

    public static g t(String str) {
        if (str == null) {
            return f15901c;
        }
        return new f(str);
    }

    public static g u(boolean z10) {
        if (z10) {
            return f15899a;
        }
        return f15900b;
    }

    public a a() {
        throw new UnsupportedOperationException("Not an array: " + toString());
    }

    public boolean b() {
        throw new UnsupportedOperationException("Not a boolean: " + toString());
    }

    public double c() {
        throw new UnsupportedOperationException("Not a number: " + toString());
    }

    public float d() {
        throw new UnsupportedOperationException("Not a number: " + toString());
    }

    public int e() {
        throw new UnsupportedOperationException("Not a number: " + toString());
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public long f() {
        throw new UnsupportedOperationException("Not a number: " + toString());
    }

    public d g() {
        throw new UnsupportedOperationException("Not an object: " + toString());
    }

    public String h() {
        throw new UnsupportedOperationException("Not a string: " + toString());
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        try {
            v(new h(stringWriter));
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void v(h hVar);

    public void w(Writer writer) {
        v(new h(writer));
    }
}
