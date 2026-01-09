package com.google.common.cache;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class RemovalCause {
    public static final RemovalCause EXPLICIT = new AnonymousClass1("EXPLICIT", 0);
    public static final RemovalCause REPLACED = new AnonymousClass2("REPLACED", 1);
    public static final RemovalCause COLLECTED = new AnonymousClass3("COLLECTED", 2);
    public static final RemovalCause EXPIRED = new AnonymousClass4("EXPIRED", 3);
    public static final RemovalCause SIZE = new AnonymousClass5("SIZE", 4);
    private static final /* synthetic */ RemovalCause[] $VALUES = $values();

    /* renamed from: com.google.common.cache.RemovalCause$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends RemovalCause {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.cache.RemovalCause
        boolean wasEvicted() {
            return false;
        }
    }

    /* renamed from: com.google.common.cache.RemovalCause$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends RemovalCause {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.cache.RemovalCause
        boolean wasEvicted() {
            return false;
        }
    }

    /* renamed from: com.google.common.cache.RemovalCause$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass3 extends RemovalCause {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.cache.RemovalCause
        boolean wasEvicted() {
            return true;
        }
    }

    /* renamed from: com.google.common.cache.RemovalCause$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass4 extends RemovalCause {
        AnonymousClass4(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.cache.RemovalCause
        boolean wasEvicted() {
            return true;
        }
    }

    /* renamed from: com.google.common.cache.RemovalCause$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass5 extends RemovalCause {
        AnonymousClass5(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.cache.RemovalCause
        boolean wasEvicted() {
            return true;
        }
    }

    private static /* synthetic */ RemovalCause[] $values() {
        return new RemovalCause[]{EXPLICIT, REPLACED, COLLECTED, EXPIRED, SIZE};
    }

    private RemovalCause(String str, int i10) {
    }

    public static RemovalCause valueOf(String str) {
        return (RemovalCause) Enum.valueOf(RemovalCause.class, str);
    }

    public static RemovalCause[] values() {
        return (RemovalCause[]) $VALUES.clone();
    }

    abstract boolean wasEvicted();

    /* synthetic */ RemovalCause(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
