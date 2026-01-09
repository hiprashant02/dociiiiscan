package com.google.common.collect;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class SortedLists$KeyAbsentBehavior {
    public static final SortedLists$KeyAbsentBehavior NEXT_LOWER = new AnonymousClass1("NEXT_LOWER", 0);
    public static final SortedLists$KeyAbsentBehavior NEXT_HIGHER = new AnonymousClass2("NEXT_HIGHER", 1);
    public static final SortedLists$KeyAbsentBehavior INVERTED_INSERTION_INDEX = new AnonymousClass3("INVERTED_INSERTION_INDEX", 2);
    private static final /* synthetic */ SortedLists$KeyAbsentBehavior[] $VALUES = $values();

    /* renamed from: com.google.common.collect.SortedLists$KeyAbsentBehavior$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends SortedLists$KeyAbsentBehavior {
        AnonymousClass1(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        int resultIndex(int i10) {
            return i10 - 1;
        }
    }

    /* renamed from: com.google.common.collect.SortedLists$KeyAbsentBehavior$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass3 extends SortedLists$KeyAbsentBehavior {
        AnonymousClass3(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i10) {
            return ~i10;
        }
    }

    private static /* synthetic */ SortedLists$KeyAbsentBehavior[] $values() {
        return new SortedLists$KeyAbsentBehavior[]{NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX};
    }

    private SortedLists$KeyAbsentBehavior(String str, int i10) {
    }

    public static SortedLists$KeyAbsentBehavior valueOf(String str) {
        return (SortedLists$KeyAbsentBehavior) Enum.valueOf(SortedLists$KeyAbsentBehavior.class, str);
    }

    public static SortedLists$KeyAbsentBehavior[] values() {
        return (SortedLists$KeyAbsentBehavior[]) $VALUES.clone();
    }

    abstract int resultIndex(int i10);

    /* renamed from: com.google.common.collect.SortedLists$KeyAbsentBehavior$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends SortedLists$KeyAbsentBehavior {
        AnonymousClass2(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.collect.SortedLists$KeyAbsentBehavior
        public int resultIndex(int i10) {
            return i10;
        }
    }
}
