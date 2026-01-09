package com.google.common.base;

import java.io.Serializable;
/* compiled from: Equivalence.java */
/* loaded from: classes3.dex */
public abstract class e<T> {

    /* compiled from: Equivalence.java */
    /* loaded from: classes3.dex */
    static final class a extends e<Object> implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        static final a f18168a = new a();

        a() {
        }

        @Override // com.google.common.base.e
        protected boolean a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.e
        protected int b(Object obj) {
            return obj.hashCode();
        }
    }

    /* compiled from: Equivalence.java */
    /* loaded from: classes3.dex */
    static final class b extends e<Object> implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        static final b f18169a = new b();

        b() {
        }

        @Override // com.google.common.base.e
        protected boolean a(Object obj, Object obj2) {
            return false;
        }

        @Override // com.google.common.base.e
        protected int b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    protected e() {
    }

    public static e<Object> c() {
        return a.f18168a;
    }

    public static e<Object> f() {
        return b.f18169a;
    }

    protected abstract boolean a(T t10, T t11);

    protected abstract int b(T t10);

    public final boolean d(T t10, T t11) {
        if (t10 == t11) {
            return true;
        }
        if (t10 != null && t11 != null) {
            return a(t10, t11);
        }
        return false;
    }

    public final int e(T t10) {
        if (t10 == null) {
            return 0;
        }
        return b(t10);
    }
}
