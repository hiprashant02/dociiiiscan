package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;
import java.math.BigDecimal;
import java.math.BigInteger;
/* loaded from: classes2.dex */
public abstract class JsonGenerator implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    protected f f16088a;

    /* loaded from: classes2.dex */
    public enum Feature {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        ESCAPE_NON_ASCII(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);
        
        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        Feature(boolean z10) {
            this._defaultState = z10;
        }

        public static int collectDefaults() {
            Feature[] values;
            int i10 = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    i10 |= feature.getMask();
                }
            }
            return i10;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i10) {
            if ((i10 & this._mask) != 0) {
                return true;
            }
            return false;
        }

        public int getMask() {
            return this._mask;
        }
    }

    public void B0(int i10) {
        u0();
    }

    public abstract void C0();

    public abstract void G0(String str);

    public void I0(String str, String str2) {
        t(str);
        G0(str2);
    }

    public abstract void T(String str);

    public abstract void V(BigDecimal bigDecimal);

    public abstract void a0(BigInteger bigInteger);

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(String str) {
        throw new JsonGenerationException(str, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c() {
        n9.g.a();
    }

    public final void c0(String str, long j10) {
        t(str);
        y(j10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public f d() {
        return this.f16088a;
    }

    @Override // java.io.Flushable
    public abstract void flush();

    public abstract void i0(char c10);

    public JsonGenerator k(f fVar) {
        this.f16088a = fVar;
        return this;
    }

    public abstract JsonGenerator n();

    public void o0(g gVar) {
        q0(gVar.getValue());
    }

    public abstract void q(boolean z10);

    public abstract void q0(String str);

    public abstract void r();

    public abstract void s();

    public abstract void s0(char[] cArr, int i10, int i11);

    public abstract void t(String str);

    public abstract void u();

    public abstract void u0();

    public abstract void v(double d10);

    public abstract void w(float f10);

    public abstract void x(int i10);

    public abstract void y(long j10);

    public JsonGenerator f(int i10) {
        return this;
    }
}
