package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
/* loaded from: classes2.dex */
public abstract class JsonParser implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    protected int f16090a;

    /* loaded from: classes2.dex */
    public enum Feature {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false);
        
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

    /* loaded from: classes2.dex */
    public enum NumberType {
        INT,
        LONG,
        BIG_INTEGER,
        FLOAT,
        DOUBLE,
        BIG_DECIMAL
    }

    protected JsonParser() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonParser(int i10) {
        this.f16090a = i10;
    }

    public abstract String T();

    public abstract c V();

    public boolean a0(Feature feature) {
        return feature.enabledIn(this.f16090a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonParseException b(String str) {
        return new JsonParseException(this, str);
    }

    public abstract BigInteger c();

    public abstract JsonToken c0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public byte[] d() {
        return f(b.a());
    }

    public abstract byte[] f(a aVar);

    public abstract JsonParser i0();

    public boolean k() {
        JsonToken s10 = s();
        if (s10 == JsonToken.VALUE_TRUE) {
            return true;
        }
        if (s10 == JsonToken.VALUE_FALSE) {
            return false;
        }
        throw new JsonParseException(this, String.format("Current token (%s) not of boolean type", s10));
    }

    public byte n() {
        int w10 = w();
        if (w10 >= -128 && w10 <= 255) {
            return (byte) w10;
        }
        throw b("Numeric value (" + T() + ") out of range of Java byte");
    }

    public abstract c q();

    public abstract String r();

    public abstract JsonToken s();

    public abstract BigDecimal t();

    public abstract double u();

    public abstract float v();

    public abstract int w();

    public abstract long x();

    public short y() {
        int w10 = w();
        if (w10 >= -32768 && w10 <= 32767) {
            return (short) w10;
        }
        throw b("Numeric value (" + T() + ") out of range of Java short");
    }
}
