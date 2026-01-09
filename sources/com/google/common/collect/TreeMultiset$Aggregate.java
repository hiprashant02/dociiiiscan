package com.google.common.collect;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
abstract class TreeMultiset$Aggregate {
    public static final TreeMultiset$Aggregate SIZE = new AnonymousClass1("SIZE", 0);
    public static final TreeMultiset$Aggregate DISTINCT = new AnonymousClass2("DISTINCT", 1);
    private static final /* synthetic */ TreeMultiset$Aggregate[] $VALUES = $values();

    /* renamed from: com.google.common.collect.TreeMultiset$Aggregate$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends TreeMultiset$Aggregate {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.collect.TreeMultiset$Aggregate
        int nodeAggregate(e0<?> e0Var) {
            return e0.a(e0Var);
        }

        @Override // com.google.common.collect.TreeMultiset$Aggregate
        long treeAggregate(e0<?> e0Var) {
            return 0L;
        }
    }

    /* renamed from: com.google.common.collect.TreeMultiset$Aggregate$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends TreeMultiset$Aggregate {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.common.collect.TreeMultiset$Aggregate
        int nodeAggregate(e0<?> e0Var) {
            return 1;
        }

        @Override // com.google.common.collect.TreeMultiset$Aggregate
        long treeAggregate(e0<?> e0Var) {
            return 0L;
        }
    }

    private static /* synthetic */ TreeMultiset$Aggregate[] $values() {
        return new TreeMultiset$Aggregate[]{SIZE, DISTINCT};
    }

    private TreeMultiset$Aggregate(String str, int i10) {
    }

    public static TreeMultiset$Aggregate valueOf(String str) {
        return (TreeMultiset$Aggregate) Enum.valueOf(TreeMultiset$Aggregate.class, str);
    }

    public static TreeMultiset$Aggregate[] values() {
        return (TreeMultiset$Aggregate[]) $VALUES.clone();
    }

    abstract int nodeAggregate(e0<?> e0Var);

    abstract long treeAggregate(e0<?> e0Var);

    /* synthetic */ TreeMultiset$Aggregate(String str, int i10, d0 d0Var) {
        this(str, i10);
    }
}
