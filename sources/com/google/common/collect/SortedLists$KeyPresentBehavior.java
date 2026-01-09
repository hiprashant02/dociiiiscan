package com.google.common.collect;

import java.util.Comparator;
import java.util.List;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class SortedLists$KeyPresentBehavior {
    public static final SortedLists$KeyPresentBehavior ANY_PRESENT = new AnonymousClass1("ANY_PRESENT", 0);
    public static final SortedLists$KeyPresentBehavior LAST_PRESENT = new AnonymousClass2("LAST_PRESENT", 1);
    public static final SortedLists$KeyPresentBehavior FIRST_PRESENT = new AnonymousClass3("FIRST_PRESENT", 2);
    public static final SortedLists$KeyPresentBehavior FIRST_AFTER = new AnonymousClass4("FIRST_AFTER", 3);
    public static final SortedLists$KeyPresentBehavior LAST_BEFORE = new AnonymousClass5("LAST_BEFORE", 4);
    private static final /* synthetic */ SortedLists$KeyPresentBehavior[] $VALUES = $values();

    /* renamed from: com.google.common.collect.SortedLists$KeyPresentBehavior$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends SortedLists$KeyPresentBehavior {
        AnonymousClass2(String str, int i10) {
            super(str, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
            int size = list.size() - 1;
            while (i10 < size) {
                int i11 = ((i10 + size) + 1) >>> 1;
                if (comparator.compare((E) list.get(i11), e10) > 0) {
                    size = i11 - 1;
                } else {
                    i10 = i11;
                }
            }
            return i10;
        }
    }

    /* renamed from: com.google.common.collect.SortedLists$KeyPresentBehavior$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass3 extends SortedLists$KeyPresentBehavior {
        AnonymousClass3(String str, int i10) {
            super(str, i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = (i11 + i10) >>> 1;
                if (comparator.compare((E) list.get(i12), e10) < 0) {
                    i11 = i12 + 1;
                } else {
                    i10 = i12;
                }
            }
            return i11;
        }
    }

    /* renamed from: com.google.common.collect.SortedLists$KeyPresentBehavior$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass4 extends SortedLists$KeyPresentBehavior {
        AnonymousClass4(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
            return SortedLists$KeyPresentBehavior.LAST_PRESENT.resultIndex(comparator, e10, list, i10) + 1;
        }
    }

    /* renamed from: com.google.common.collect.SortedLists$KeyPresentBehavior$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass5 extends SortedLists$KeyPresentBehavior {
        AnonymousClass5(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
            return SortedLists$KeyPresentBehavior.FIRST_PRESENT.resultIndex(comparator, e10, list, i10) - 1;
        }
    }

    private static /* synthetic */ SortedLists$KeyPresentBehavior[] $values() {
        return new SortedLists$KeyPresentBehavior[]{ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE};
    }

    private SortedLists$KeyPresentBehavior(String str, int i10) {
    }

    public static SortedLists$KeyPresentBehavior valueOf(String str) {
        return (SortedLists$KeyPresentBehavior) Enum.valueOf(SortedLists$KeyPresentBehavior.class, str);
    }

    public static SortedLists$KeyPresentBehavior[] values() {
        return (SortedLists$KeyPresentBehavior[]) $VALUES.clone();
    }

    abstract <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10);

    /* renamed from: com.google.common.collect.SortedLists$KeyPresentBehavior$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends SortedLists$KeyPresentBehavior {
        AnonymousClass1(String str, int i10) {
            super(str, i10);
        }

        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        <E> int resultIndex(Comparator<? super E> comparator, E e10, List<? extends E> list, int i10) {
            return i10;
        }
    }
}
