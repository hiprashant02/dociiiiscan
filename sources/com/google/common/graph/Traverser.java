package com.google.common.graph;

import java.util.Deque;
/* loaded from: classes3.dex */
public abstract class Traverser<N> {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    private static abstract class InsertionOrder {
        public static final InsertionOrder FRONT = new AnonymousClass1("FRONT", 0);
        public static final InsertionOrder BACK = new AnonymousClass2("BACK", 1);
        private static final /* synthetic */ InsertionOrder[] $VALUES = $values();

        /* renamed from: com.google.common.graph.Traverser$InsertionOrder$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends InsertionOrder {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.graph.Traverser.InsertionOrder
            <T> void insertInto(Deque<T> deque, T t10) {
                deque.addFirst(t10);
            }
        }

        /* renamed from: com.google.common.graph.Traverser$InsertionOrder$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends InsertionOrder {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.graph.Traverser.InsertionOrder
            <T> void insertInto(Deque<T> deque, T t10) {
                deque.addLast(t10);
            }
        }

        private static /* synthetic */ InsertionOrder[] $values() {
            return new InsertionOrder[]{FRONT, BACK};
        }

        private InsertionOrder(String str, int i10) {
        }

        public static InsertionOrder valueOf(String str) {
            return (InsertionOrder) Enum.valueOf(InsertionOrder.class, str);
        }

        public static InsertionOrder[] values() {
            return (InsertionOrder[]) $VALUES.clone();
        }

        abstract <T> void insertInto(Deque<T> deque, T t10);

        /* synthetic */ InsertionOrder(String str, int i10, a aVar) {
            this(str, i10);
        }
    }
}
