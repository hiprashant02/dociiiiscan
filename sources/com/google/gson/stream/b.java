package com.google.gson.stream;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
/* compiled from: JsonWriter.java */
/* loaded from: classes2.dex */
public class b implements Closeable, Flushable {

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f20150j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: k  reason: collision with root package name */
    private static final String[] f20151k = new String[128];

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f20152l;

    /* renamed from: a  reason: collision with root package name */
    private final Writer f20153a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f20154b = new int[32];

    /* renamed from: c  reason: collision with root package name */
    private int f20155c = 0;

    /* renamed from: d  reason: collision with root package name */
    private String f20156d;

    /* renamed from: e  reason: collision with root package name */
    private String f20157e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f20158f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f20159g;

    /* renamed from: h  reason: collision with root package name */
    private String f20160h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20161i;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f20151k[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f20151k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f20152l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public b(Writer writer) {
        V(6);
        this.f20157e = ":";
        this.f20161i = true;
        Objects.requireNonNull(writer, "out == null");
        this.f20153a = writer;
    }

    private int T() {
        int i10 = this.f20155c;
        if (i10 != 0) {
            return this.f20154b[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void T0() {
        if (this.f20160h != null) {
            b();
            s0(this.f20160h);
            this.f20160h = null;
        }
    }

    private void V(int i10) {
        int i11 = this.f20155c;
        int[] iArr = this.f20154b;
        if (i11 == iArr.length) {
            this.f20154b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f20154b;
        int i12 = this.f20155c;
        this.f20155c = i12 + 1;
        iArr2[i12] = i10;
    }

    private void a0(int i10) {
        this.f20154b[this.f20155c - 1] = i10;
    }

    private void b() {
        int T = T();
        if (T == 5) {
            this.f20153a.write(44);
        } else if (T != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        w();
        a0(4);
    }

    private void c() {
        int T = T();
        if (T != 1) {
            if (T != 2) {
                if (T != 4) {
                    if (T != 6) {
                        if (T == 7) {
                            if (!this.f20158f) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    a0(7);
                    return;
                }
                this.f20153a.append((CharSequence) this.f20157e);
                a0(5);
                return;
            }
            this.f20153a.append(',');
            w();
            return;
        }
        a0(2);
        w();
    }

    private b k(int i10, int i11, char c10) {
        int T = T();
        if (T != i11 && T != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f20160h == null) {
            this.f20155c--;
            if (T == i11) {
                w();
            }
            this.f20153a.write(c10);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f20160h);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void s0(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f20159g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.google.gson.stream.b.f20152l
            goto L9
        L7:
            java.lang.String[] r0 = com.google.gson.stream.b.f20151k
        L9:
            java.io.Writer r1 = r8.f20153a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f20153a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f20153a
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f20153a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f20153a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.b.s0(java.lang.String):void");
    }

    private static boolean u(Class<? extends Number> cls) {
        if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            return false;
        }
        return true;
    }

    private void w() {
        if (this.f20156d == null) {
            return;
        }
        this.f20153a.write(10);
        int i10 = this.f20155c;
        for (int i11 = 1; i11 < i10; i11++) {
            this.f20153a.write(this.f20156d);
        }
    }

    private b y(int i10, char c10) {
        c();
        V(i10);
        this.f20153a.write(c10);
        return this;
    }

    public b B0(long j10) {
        T0();
        c();
        this.f20153a.write(Long.toString(j10));
        return this;
    }

    public b C0(Boolean bool) {
        String str;
        if (bool == null) {
            return x();
        }
        T0();
        c();
        Writer writer = this.f20153a;
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = TelemetryEventStrings.Value.FALSE;
        }
        writer.write(str);
        return this;
    }

    public b G0(Number number) {
        if (number == null) {
            return x();
        }
        T0();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!u(cls) && !f20150j.matcher(obj).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        } else if (!this.f20158f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + obj);
        }
        c();
        this.f20153a.append((CharSequence) obj);
        return this;
    }

    public b I0(String str) {
        if (str == null) {
            return x();
        }
        T0();
        c();
        s0(str);
        return this;
    }

    public b R0(boolean z10) {
        String str;
        T0();
        c();
        Writer writer = this.f20153a;
        if (z10) {
            str = "true";
        } else {
            str = TelemetryEventStrings.Value.FALSE;
        }
        writer.write(str);
        return this;
    }

    public final void c0(boolean z10) {
        this.f20159g = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f20153a.close();
        int i10 = this.f20155c;
        if (i10 <= 1 && (i10 != 1 || this.f20154b[i10 - 1] == 7)) {
            this.f20155c = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public b d() {
        T0();
        return y(1, '[');
    }

    public b f() {
        T0();
        return y(3, '{');
    }

    public void flush() {
        if (this.f20155c != 0) {
            this.f20153a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void i0(String str) {
        if (str.length() == 0) {
            this.f20156d = null;
            this.f20157e = ":";
            return;
        }
        this.f20156d = str;
        this.f20157e = ": ";
    }

    public b n() {
        return k(1, 2, ']');
    }

    public final void o0(boolean z10) {
        this.f20158f = z10;
    }

    public b q() {
        return k(3, 5, '}');
    }

    public final void q0(boolean z10) {
        this.f20161i = z10;
    }

    public final boolean r() {
        return this.f20161i;
    }

    public final boolean s() {
        return this.f20159g;
    }

    public boolean t() {
        return this.f20158f;
    }

    public b u0(double d10) {
        T0();
        if (!this.f20158f && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d10);
        }
        c();
        this.f20153a.append((CharSequence) Double.toString(d10));
        return this;
    }

    public b v(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f20160h == null) {
            if (this.f20155c != 0) {
                this.f20160h = str;
                return this;
            }
            throw new IllegalStateException("JsonWriter is closed.");
        }
        throw new IllegalStateException();
    }

    public b x() {
        if (this.f20160h != null) {
            if (this.f20161i) {
                T0();
            } else {
                this.f20160h = null;
                return this;
            }
        }
        c();
        this.f20153a.write("null");
        return this;
    }
}
