package com.google.gson;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public abstract class LongSerializationPolicy {
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES;
    public static final LongSerializationPolicy DEFAULT;
    public static final LongSerializationPolicy STRING;

    /* renamed from: com.google.gson.LongSerializationPolicy$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass1 extends LongSerializationPolicy {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public i serialize(Long l10) {
            if (l10 == null) {
                return j.f20146a;
            }
            return new m(l10);
        }
    }

    /* renamed from: com.google.gson.LongSerializationPolicy$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass2 extends LongSerializationPolicy {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public i serialize(Long l10) {
            if (l10 == null) {
                return j.f20146a;
            }
            return new m(l10.toString());
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("DEFAULT", 0);
        DEFAULT = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("STRING", 1);
        STRING = anonymousClass2;
        $VALUES = new LongSerializationPolicy[]{anonymousClass1, anonymousClass2};
    }

    private LongSerializationPolicy(String str, int i10) {
    }

    public static LongSerializationPolicy valueOf(String str) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, str);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }

    public abstract i serialize(Long l10);

    /* synthetic */ LongSerializationPolicy(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
