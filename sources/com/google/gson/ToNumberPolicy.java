package com.google.gson;

import com.google.gson.stream.MalformedJsonException;
import java.math.BigDecimal;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public abstract class ToNumberPolicy implements p {
    private static final /* synthetic */ ToNumberPolicy[] $VALUES;
    public static final ToNumberPolicy BIG_DECIMAL;
    public static final ToNumberPolicy DOUBLE;
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER;
    public static final ToNumberPolicy LONG_OR_DOUBLE;

    /* renamed from: com.google.gson.ToNumberPolicy$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass1 extends ToNumberPolicy {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.ToNumberPolicy, com.google.gson.p
        public Double readNumber(com.google.gson.stream.a aVar) {
            return Double.valueOf(aVar.nextDouble());
        }
    }

    /* renamed from: com.google.gson.ToNumberPolicy$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass2 extends ToNumberPolicy {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.ToNumberPolicy, com.google.gson.p
        public Number readNumber(com.google.gson.stream.a aVar) {
            return new com.google.gson.internal.f(aVar.nextString());
        }
    }

    /* renamed from: com.google.gson.ToNumberPolicy$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass3 extends ToNumberPolicy {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.ToNumberPolicy, com.google.gson.p
        public Number readNumber(com.google.gson.stream.a aVar) {
            String nextString = aVar.nextString();
            try {
                try {
                    return Long.valueOf(Long.parseLong(nextString));
                } catch (NumberFormatException e10) {
                    throw new JsonParseException("Cannot parse " + nextString + "; at path " + aVar.getPreviousPath(), e10);
                }
            } catch (NumberFormatException unused) {
                Double valueOf = Double.valueOf(nextString);
                if ((!valueOf.isInfinite() && !valueOf.isNaN()) || aVar.isLenient()) {
                    return valueOf;
                }
                throw new MalformedJsonException("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar.getPreviousPath());
            }
        }
    }

    /* renamed from: com.google.gson.ToNumberPolicy$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass4 extends ToNumberPolicy {
        AnonymousClass4(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.ToNumberPolicy, com.google.gson.p
        public BigDecimal readNumber(com.google.gson.stream.a aVar) {
            String nextString = aVar.nextString();
            try {
                return new BigDecimal(nextString);
            } catch (NumberFormatException e10) {
                throw new JsonParseException("Cannot parse " + nextString + "; at path " + aVar.getPreviousPath(), e10);
            }
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("DOUBLE", 0);
        DOUBLE = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("LAZILY_PARSED_NUMBER", 1);
        LAZILY_PARSED_NUMBER = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("LONG_OR_DOUBLE", 2);
        LONG_OR_DOUBLE = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4("BIG_DECIMAL", 3);
        BIG_DECIMAL = anonymousClass4;
        $VALUES = new ToNumberPolicy[]{anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4};
    }

    private ToNumberPolicy(String str, int i10) {
    }

    public static ToNumberPolicy valueOf(String str) {
        return (ToNumberPolicy) Enum.valueOf(ToNumberPolicy.class, str);
    }

    public static ToNumberPolicy[] values() {
        return (ToNumberPolicy[]) $VALUES.clone();
    }

    @Override // com.google.gson.p
    public abstract /* synthetic */ Number readNumber(com.google.gson.stream.a aVar);

    /* synthetic */ ToNumberPolicy(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
