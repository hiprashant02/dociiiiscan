package com.google.gson.internal.bind;

import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: JsonTreeWriter.java */
/* loaded from: classes2.dex */
public final class b extends com.google.gson.stream.b {

    /* renamed from: p  reason: collision with root package name */
    private static final Writer f20066p = new a();

    /* renamed from: q  reason: collision with root package name */
    private static final m f20067q = new m("closed");

    /* renamed from: m  reason: collision with root package name */
    private final List<i> f20068m;

    /* renamed from: n  reason: collision with root package name */
    private String f20069n;

    /* renamed from: o  reason: collision with root package name */
    private i f20070o;

    /* compiled from: JsonTreeWriter.java */
    /* loaded from: classes2.dex */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public b() {
        super(f20066p);
        this.f20068m = new ArrayList();
        this.f20070o = j.f20146a;
    }

    private i Z0() {
        List<i> list = this.f20068m;
        return list.get(list.size() - 1);
    }

    private void a1(i iVar) {
        if (this.f20069n != null) {
            if (!iVar.l() || r()) {
                ((k) Z0()).o(this.f20069n, iVar);
            }
            this.f20069n = null;
        } else if (this.f20068m.isEmpty()) {
            this.f20070o = iVar;
        } else {
            i Z0 = Z0();
            if (Z0 instanceof f) {
                ((f) Z0).o(iVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b B0(long j10) {
        a1(new m(Long.valueOf(j10)));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b C0(Boolean bool) {
        if (bool == null) {
            return x();
        }
        a1(new m(bool));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b G0(Number number) {
        if (number == null) {
            return x();
        }
        if (!t()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a1(new m(number));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b I0(String str) {
        if (str == null) {
            return x();
        }
        a1(new m(str));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b R0(boolean z10) {
        a1(new m(Boolean.valueOf(z10)));
        return this;
    }

    public i X0() {
        if (this.f20068m.isEmpty()) {
            return this.f20070o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f20068m);
    }

    @Override // com.google.gson.stream.b, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f20068m.isEmpty()) {
            this.f20068m.add(f20067q);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b d() {
        f fVar = new f();
        a1(fVar);
        this.f20068m.add(fVar);
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b f() {
        k kVar = new k();
        a1(kVar);
        this.f20068m.add(kVar);
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b n() {
        if (!this.f20068m.isEmpty() && this.f20069n == null) {
            if (Z0() instanceof f) {
                List<i> list = this.f20068m;
                list.remove(list.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b q() {
        if (!this.f20068m.isEmpty() && this.f20069n == null) {
            if (Z0() instanceof k) {
                List<i> list = this.f20068m;
                list.remove(list.size() - 1);
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b u0(double d10) {
        if (!t() && (Double.isNaN(d10) || Double.isInfinite(d10))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
        }
        a1(new m(Double.valueOf(d10)));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b v(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!this.f20068m.isEmpty() && this.f20069n == null) {
            if (Z0() instanceof k) {
                this.f20069n = str;
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b x() {
        a1(j.f20146a);
        return this;
    }

    @Override // com.google.gson.stream.b, java.io.Flushable
    public void flush() {
    }
}
