package com.google.common.collect;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegularImmutableSet.java */
/* loaded from: classes3.dex */
public final class w<E> extends l<E> {

    /* renamed from: h  reason: collision with root package name */
    private static final Object[] f18372h;

    /* renamed from: i  reason: collision with root package name */
    static final w<Object> f18373i;

    /* renamed from: c  reason: collision with root package name */
    final transient Object[] f18374c;

    /* renamed from: d  reason: collision with root package name */
    private final transient int f18375d;

    /* renamed from: e  reason: collision with root package name */
    final transient Object[] f18376e;

    /* renamed from: f  reason: collision with root package name */
    private final transient int f18377f;

    /* renamed from: g  reason: collision with root package name */
    private final transient int f18378g;

    static {
        Object[] objArr = new Object[0];
        f18372h = objArr;
        f18373i = new w<>(objArr, 0, objArr, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f18374c = objArr;
        this.f18375d = i10;
        this.f18376e = objArr2;
        this.f18377f = i11;
        this.f18378g = i12;
    }

    @Override // com.google.common.collect.i
    int a(Object[] objArr, int i10) {
        System.arraycopy(this.f18374c, 0, objArr, i10, this.f18378g);
        return i10 + this.f18378g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public Object[] b() {
        return this.f18374c;
    }

    @Override // com.google.common.collect.i
    int c() {
        return this.f18378g;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f18376e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int b10 = h.b(obj);
        while (true) {
            int i10 = b10 & this.f18377f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            b10 = i10 + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public int d() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public boolean e() {
        return false;
    }

    @Override // com.google.common.collect.l, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public f0<E> iterator() {
        return i().iterator();
    }

    @Override // com.google.common.collect.l, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f18375d;
    }

    @Override // com.google.common.collect.l
    j<E> n() {
        return j.h(this.f18374c, this.f18378g);
    }

    @Override // com.google.common.collect.l
    boolean o() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f18378g;
    }
}
