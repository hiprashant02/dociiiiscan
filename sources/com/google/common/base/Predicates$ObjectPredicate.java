package com.google.common.base;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class Predicates$ObjectPredicate implements p<Object> {
    public static final Predicates$ObjectPredicate ALWAYS_TRUE = new AnonymousClass1("ALWAYS_TRUE", 0);
    public static final Predicates$ObjectPredicate ALWAYS_FALSE = new AnonymousClass2("ALWAYS_FALSE", 1);
    public static final Predicates$ObjectPredicate IS_NULL = new AnonymousClass3("IS_NULL", 2);
    public static final Predicates$ObjectPredicate NOT_NULL = new AnonymousClass4("NOT_NULL", 3);
    private static final /* synthetic */ Predicates$ObjectPredicate[] $VALUES = $values();

    /* renamed from: com.google.common.base.Predicates$ObjectPredicate$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends Predicates$ObjectPredicate {
        AnonymousClass1(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.base.Predicates$ObjectPredicate
        public boolean apply(Object obj) {
            return true;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.alwaysTrue()";
        }
    }

    /* renamed from: com.google.common.base.Predicates$ObjectPredicate$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends Predicates$ObjectPredicate {
        AnonymousClass2(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.base.Predicates$ObjectPredicate
        public boolean apply(Object obj) {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.alwaysFalse()";
        }
    }

    /* renamed from: com.google.common.base.Predicates$ObjectPredicate$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass3 extends Predicates$ObjectPredicate {
        AnonymousClass3(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.base.Predicates$ObjectPredicate
        public boolean apply(Object obj) {
            if (obj == null) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.isNull()";
        }
    }

    /* renamed from: com.google.common.base.Predicates$ObjectPredicate$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass4 extends Predicates$ObjectPredicate {
        AnonymousClass4(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.base.Predicates$ObjectPredicate
        public boolean apply(Object obj) {
            if (obj != null) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Predicates.notNull()";
        }
    }

    private static /* synthetic */ Predicates$ObjectPredicate[] $values() {
        return new Predicates$ObjectPredicate[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
    }

    private Predicates$ObjectPredicate(String str, int i10) {
    }

    public static Predicates$ObjectPredicate valueOf(String str) {
        return (Predicates$ObjectPredicate) Enum.valueOf(Predicates$ObjectPredicate.class, str);
    }

    public static Predicates$ObjectPredicate[] values() {
        return (Predicates$ObjectPredicate[]) $VALUES.clone();
    }

    public abstract /* synthetic */ boolean apply(Object obj);

    <T> p<T> withNarrowedType() {
        return this;
    }
}
