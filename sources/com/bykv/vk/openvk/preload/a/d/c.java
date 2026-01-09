package com.bykv.vk.openvk.preload.a.d;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
/* compiled from: JsonWriter.java */
/* loaded from: classes.dex */
public final class c implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f10305a = new String[128];

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f10306b;

    /* renamed from: c  reason: collision with root package name */
    private final Writer f10307c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f10308d = new int[32];

    /* renamed from: e  reason: collision with root package name */
    private int f10309e = 0;

    /* renamed from: f  reason: collision with root package name */
    private String f10310f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10311g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f10312h;

    /* renamed from: i  reason: collision with root package name */
    private String f10313i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f10314j;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f10305a[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f10305a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f10306b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        a(6);
        this.f10310f = ":";
        this.f10314j = true;
        if (writer != null) {
            this.f10307c = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    private int i() {
        int i10 = this.f10309e;
        if (i10 != 0) {
            return this.f10308d[i10 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void j() {
        if (this.f10313i != null) {
            k();
            c(this.f10313i);
            this.f10313i = null;
        }
    }

    private void k() {
        int i10 = i();
        if (i10 == 5) {
            this.f10307c.write(44);
        } else if (i10 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        b(4);
    }

    private void l() {
        int i10 = i();
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 != 6) {
                        if (i10 == 7) {
                            if (!this.f10311g) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    b(7);
                    return;
                }
                this.f10307c.append((CharSequence) this.f10310f);
                b(5);
                return;
            }
            this.f10307c.append(',');
            return;
        }
        b(2);
    }

    public final void a(boolean z10) {
        this.f10311g = z10;
    }

    public final void b(boolean z10) {
        this.f10312h = z10;
    }

    public final void c(boolean z10) {
        this.f10314j = z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10307c.close();
        int i10 = this.f10309e;
        if (i10 <= 1 && (i10 != 1 || this.f10308d[i10 - 1] == 7)) {
            this.f10309e = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public final c d() {
        j();
        return a(1, '[');
    }

    public final c e() {
        return a(1, 2, ']');
    }

    public final c f() {
        j();
        return a(3, '{');
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f10309e != 0) {
            this.f10307c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final c g() {
        return a(3, 5, '}');
    }

    public final c h() {
        if (this.f10313i != null) {
            if (this.f10314j) {
                j();
            } else {
                this.f10313i = null;
                return this;
            }
        }
        l();
        this.f10307c.write("null");
        return this;
    }

    public final boolean a() {
        return this.f10311g;
    }

    public final boolean b() {
        return this.f10312h;
    }

    public final boolean c() {
        return this.f10314j;
    }

    private c a(int i10, char c10) {
        l();
        a(i10);
        this.f10307c.write(c10);
        return this;
    }

    private void b(int i10) {
        this.f10308d[this.f10309e - 1] = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f10312h
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.bykv.vk.openvk.preload.a.d.c.f10306b
            goto L9
        L7:
            java.lang.String[] r0 = com.bykv.vk.openvk.preload.a.d.c.f10305a
        L9:
            java.io.Writer r1 = r8.f10307c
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
            java.io.Writer r6 = r8.f10307c
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f10307c
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f10307c
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f10307c
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.c.c(java.lang.String):void");
    }

    public final c d(boolean z10) {
        j();
        l();
        this.f10307c.write(z10 ? "true" : TelemetryEventStrings.Value.FALSE);
        return this;
    }

    public final c b(String str) {
        if (str == null) {
            return h();
        }
        j();
        l();
        c(str);
        return this;
    }

    private c a(int i10, int i11, char c10) {
        int i12 = i();
        if (i12 != i11 && i12 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f10313i == null) {
            this.f10309e--;
            this.f10307c.write(c10);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f10313i);
    }

    private void a(int i10) {
        int i11 = this.f10309e;
        int[] iArr = this.f10308d;
        if (i11 == iArr.length) {
            this.f10308d = Arrays.copyOf(iArr, i11 << 1);
        }
        int[] iArr2 = this.f10308d;
        int i12 = this.f10309e;
        this.f10309e = i12 + 1;
        iArr2[i12] = i10;
    }

    public final c a(String str) {
        if (str != null) {
            if (this.f10313i == null) {
                if (this.f10309e != 0) {
                    this.f10313i = str;
                    return this;
                }
                throw new IllegalStateException("JsonWriter is closed.");
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("name == null");
    }

    public final c a(Boolean bool) {
        if (bool == null) {
            return h();
        }
        j();
        l();
        this.f10307c.write(bool.booleanValue() ? "true" : TelemetryEventStrings.Value.FALSE);
        return this;
    }

    public final c a(long j10) {
        j();
        l();
        this.f10307c.write(Long.toString(j10));
        return this;
    }

    public final c a(Number number) {
        if (number == null) {
            return h();
        }
        j();
        String obj = number.toString();
        if (!this.f10311g && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(number)));
        }
        l();
        this.f10307c.append((CharSequence) obj);
        return this;
    }
}
