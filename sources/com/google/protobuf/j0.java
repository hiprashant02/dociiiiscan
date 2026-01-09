package com.google.protobuf;

import com.google.protobuf.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: ListFieldSchema.java */
/* loaded from: classes2.dex */
abstract class j0 {
    private static final j0 FULL_INSTANCE = new b();
    private static final j0 LITE_INSTANCE = new c();

    /* compiled from: ListFieldSchema.java */
    /* loaded from: classes2.dex */
    private static final class b extends j0 {
        private static final Class<?> UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        static <E> List<E> getList(Object obj, long j10) {
            return (List) x1.getObject(obj, j10);
        }

        @Override // com.google.protobuf.j0
        void makeImmutableListAt(Object obj, long j10) {
            Object unmodifiableList;
            List list = (List) x1.getObject(obj, j10);
            if (list instanceof i0) {
                unmodifiableList = ((i0) list).getUnmodifiableView();
            } else if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                return;
            } else {
                if ((list instanceof e1) && (list instanceof c0.i)) {
                    c0.i iVar = (c0.i) list;
                    if (iVar.isModifiable()) {
                        iVar.makeImmutable();
                        return;
                    }
                    return;
                }
                unmodifiableList = Collections.unmodifiableList(list);
            }
            x1.putObject(obj, j10, unmodifiableList);
        }

        @Override // com.google.protobuf.j0
        <E> void mergeListsAt(Object obj, Object obj2, long j10) {
            List list = getList(obj2, j10);
            List mutableListAt = mutableListAt(obj, j10, list.size());
            int size = mutableListAt.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                mutableListAt.addAll(list);
            }
            if (size > 0) {
                list = mutableListAt;
            }
            x1.putObject(obj, j10, list);
        }

        @Override // com.google.protobuf.j0
        <L> List<L> mutableListAt(Object obj, long j10) {
            return mutableListAt(obj, j10, 10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <L> List<L> mutableListAt(Object obj, long j10, int i10) {
            h0 h0Var;
            List<L> arrayList;
            List<L> list = getList(obj, j10);
            if (list.isEmpty()) {
                if (list instanceof i0) {
                    arrayList = new h0(i10);
                } else if ((list instanceof e1) && (list instanceof c0.i)) {
                    arrayList = ((c0.i) list).mutableCopyWithCapacity(i10);
                } else {
                    arrayList = new ArrayList<>(i10);
                }
                x1.putObject(obj, j10, arrayList);
                return arrayList;
            }
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                ArrayList arrayList2 = new ArrayList(list.size() + i10);
                arrayList2.addAll(list);
                x1.putObject(obj, j10, arrayList2);
                h0Var = arrayList2;
            } else if (list instanceof w1) {
                h0 h0Var2 = new h0(list.size() + i10);
                h0Var2.addAll((w1) list);
                x1.putObject(obj, j10, h0Var2);
                h0Var = h0Var2;
            } else if ((list instanceof e1) && (list instanceof c0.i)) {
                c0.i iVar = (c0.i) list;
                if (iVar.isModifiable()) {
                    return list;
                }
                c0.i mutableCopyWithCapacity = iVar.mutableCopyWithCapacity(list.size() + i10);
                x1.putObject(obj, j10, mutableCopyWithCapacity);
                return mutableCopyWithCapacity;
            } else {
                return list;
            }
            return h0Var;
        }
    }

    /* compiled from: ListFieldSchema.java */
    /* loaded from: classes2.dex */
    private static final class c extends j0 {
        private c() {
            super();
        }

        static <E> c0.i<E> getProtobufList(Object obj, long j10) {
            return (c0.i) x1.getObject(obj, j10);
        }

        @Override // com.google.protobuf.j0
        void makeImmutableListAt(Object obj, long j10) {
            getProtobufList(obj, j10).makeImmutable();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
        @Override // com.google.protobuf.j0
        <E> void mergeListsAt(Object obj, Object obj2, long j10) {
            c0.i<E> protobufList = getProtobufList(obj, j10);
            c0.i<E> protobufList2 = getProtobufList(obj2, j10);
            int size = protobufList.size();
            int size2 = protobufList2.size();
            c0.i<E> iVar = protobufList;
            iVar = protobufList;
            if (size > 0 && size2 > 0) {
                boolean isModifiable = protobufList.isModifiable();
                c0.i<E> iVar2 = protobufList;
                if (!isModifiable) {
                    iVar2 = protobufList.mutableCopyWithCapacity(size2 + size);
                }
                iVar2.addAll(protobufList2);
                iVar = iVar2;
            }
            if (size > 0) {
                protobufList2 = iVar;
            }
            x1.putObject(obj, j10, protobufList2);
        }

        @Override // com.google.protobuf.j0
        <L> List<L> mutableListAt(Object obj, long j10) {
            int i10;
            c0.i protobufList = getProtobufList(obj, j10);
            if (!protobufList.isModifiable()) {
                int size = protobufList.size();
                if (size == 0) {
                    i10 = 10;
                } else {
                    i10 = size * 2;
                }
                c0.i mutableCopyWithCapacity = protobufList.mutableCopyWithCapacity(i10);
                x1.putObject(obj, j10, mutableCopyWithCapacity);
                return mutableCopyWithCapacity;
            }
            return protobufList;
        }
    }

    private j0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j0 full() {
        return FULL_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j0 lite() {
        return LITE_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void makeImmutableListAt(Object obj, long j10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> void mergeListsAt(Object obj, Object obj2, long j10);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> List<L> mutableListAt(Object obj, long j10);
}
