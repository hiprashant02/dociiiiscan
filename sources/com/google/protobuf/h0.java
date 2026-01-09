package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* compiled from: LazyStringArrayList.java */
/* loaded from: classes2.dex */
public class h0 extends c<String> implements i0, RandomAccess {
    @Deprecated
    public static final i0 EMPTY;
    private static final h0 EMPTY_LIST;
    private final List<Object> list;

    /* compiled from: LazyStringArrayList.java */
    /* loaded from: classes2.dex */
    private static class a extends AbstractList<byte[]> implements RandomAccess {
        private final h0 list;

        a(h0 h0Var) {
            this.list = h0Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, byte[] bArr) {
            this.list.add(i10, bArr);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int i10) {
            return this.list.getByteArray(i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int i10) {
            String remove = this.list.remove(i10);
            ((AbstractList) this).modCount++;
            return h0.asByteArray(remove);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] set(int i10, byte[] bArr) {
            Object andReturn = this.list.setAndReturn(i10, bArr);
            ((AbstractList) this).modCount++;
            return h0.asByteArray(andReturn);
        }
    }

    /* compiled from: LazyStringArrayList.java */
    /* loaded from: classes2.dex */
    private static class b extends AbstractList<k> implements RandomAccess {
        private final h0 list;

        b(h0 h0Var) {
            this.list = h0Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, k kVar) {
            this.list.add(i10, kVar);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public k get(int i10) {
            return this.list.getByteString(i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public k remove(int i10) {
            String remove = this.list.remove(i10);
            ((AbstractList) this).modCount++;
            return h0.asByteString(remove);
        }

        @Override // java.util.AbstractList, java.util.List
        public k set(int i10, k kVar) {
            Object andReturn = this.list.setAndReturn(i10, kVar);
            ((AbstractList) this).modCount++;
            return h0.asByteString(andReturn);
        }
    }

    static {
        h0 h0Var = new h0(false);
        EMPTY_LIST = h0Var;
        EMPTY = h0Var;
    }

    public h0() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] asByteArray(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return c0.toByteArray((String) obj);
        }
        return ((k) obj).toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k asByteString(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj instanceof String) {
            return k.copyFromUtf8((String) obj);
        }
        return k.copyFrom((byte[]) obj);
    }

    private static String asString(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof k) {
            return ((k) obj).toStringUtf8();
        }
        return c0.toStringUtf8((byte[]) obj);
    }

    public static h0 emptyList() {
        return EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object setAndReturn(int i10, k kVar) {
        ensureIsMutable();
        return this.list.set(i10, kVar);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.i0
    public boolean addAllByteArray(Collection<byte[]> collection) {
        ensureIsMutable();
        boolean addAll = this.list.addAll(collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.protobuf.i0
    public boolean addAllByteString(Collection<? extends k> collection) {
        ensureIsMutable();
        boolean addAll = this.list.addAll(collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.protobuf.i0
    public List<byte[]> asByteArrayList() {
        return new a(this);
    }

    @Override // com.google.protobuf.i0, com.google.protobuf.h1
    public List<k> asByteStringList() {
        return new b(this);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ensureIsMutable();
        this.list.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.i0
    public byte[] getByteArray(int i10) {
        Object obj = this.list.get(i10);
        byte[] asByteArray = asByteArray(obj);
        if (asByteArray != obj) {
            this.list.set(i10, asByteArray);
        }
        return asByteArray;
    }

    @Override // com.google.protobuf.i0
    public k getByteString(int i10) {
        Object obj = this.list.get(i10);
        k asByteString = asByteString(obj);
        if (asByteString != obj) {
            this.list.set(i10, asByteString);
        }
        return asByteString;
    }

    @Override // com.google.protobuf.i0
    public Object getRaw(int i10) {
        return this.list.get(i10);
    }

    @Override // com.google.protobuf.i0
    public List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.list);
    }

    @Override // com.google.protobuf.i0
    public i0 getUnmodifiableView() {
        if (isModifiable()) {
            return new w1(this);
        }
        return this;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.c, com.google.protobuf.c0.i
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.protobuf.i0
    public void mergeFrom(i0 i0Var) {
        ensureIsMutable();
        for (Object obj : i0Var.getUnderlyingElements()) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                this.list.add(Arrays.copyOf(bArr, bArr.length));
            } else {
                this.list.add(obj);
            }
        }
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    private h0(boolean z10) {
        super(z10);
        this.list = Collections.emptyList();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add((h0) obj);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        ensureIsMutable();
        if (collection instanceof i0) {
            collection = ((i0) collection).getUnderlyingElements();
        }
        boolean addAll = this.list.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        Object obj = this.list.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            String stringUtf8 = kVar.toStringUtf8();
            if (kVar.isValidUtf8()) {
                this.list.set(i10, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String stringUtf82 = c0.toStringUtf8(bArr);
        if (c0.isValidUtf8(bArr)) {
            this.list.set(i10, stringUtf82);
        }
        return stringUtf82;
    }

    @Override // com.google.protobuf.c, com.google.protobuf.c0.i, com.google.protobuf.c0.g
    public h0 mutableCopyWithCapacity(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.list);
            return new h0((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public String set(int i10, String str) {
        ensureIsMutable();
        return asString(this.list.set(i10, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object setAndReturn(int i10, byte[] bArr) {
        ensureIsMutable();
        return this.list.set(i10, bArr);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, String str) {
        ensureIsMutable();
        this.list.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public String remove(int i10) {
        ensureIsMutable();
        Object remove = this.list.remove(i10);
        ((AbstractList) this).modCount++;
        return asString(remove);
    }

    public h0(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    public h0(i0 i0Var) {
        this.list = new ArrayList(i0Var.size());
        addAll(i0Var);
    }

    @Override // com.google.protobuf.i0
    public void set(int i10, k kVar) {
        setAndReturn(i10, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int i10, k kVar) {
        ensureIsMutable();
        this.list.add(i10, kVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.i0
    public void set(int i10, byte[] bArr) {
        setAndReturn(i10, bArr);
    }

    public h0(List<String> list) {
        this((ArrayList<Object>) new ArrayList(list));
    }

    private h0(ArrayList<Object> arrayList) {
        this.list = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int i10, byte[] bArr) {
        ensureIsMutable();
        this.list.add(i10, bArr);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.i0
    public void add(k kVar) {
        ensureIsMutable();
        this.list.add(kVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.i0
    public void add(byte[] bArr) {
        ensureIsMutable();
        this.list.add(bArr);
        ((AbstractList) this).modCount++;
    }
}
