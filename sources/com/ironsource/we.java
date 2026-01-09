package com.ironsource;

import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class we {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes4.dex */
    public static final class a<T> implements kotlin.properties.c<Object, T> {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<T> f28246a;

        a(T t10) {
            this.f28246a = new WeakReference<>(t10);
        }

        public final WeakReference<T> a() {
            return this.f28246a;
        }

        public T getValue(Object thisRef, pk.j<?> property) {
            kotlin.jvm.internal.r.g(thisRef, "thisRef");
            kotlin.jvm.internal.r.g(property, "property");
            return this.f28246a.get();
        }

        public void setValue(Object thisRef, pk.j<?> property, T t10) {
            kotlin.jvm.internal.r.g(thisRef, "thisRef");
            kotlin.jvm.internal.r.g(property, "property");
            this.f28246a = new WeakReference<>(t10);
        }

        public final void a(WeakReference<T> weakReference) {
            kotlin.jvm.internal.r.g(weakReference, "<set-?>");
            this.f28246a = weakReference;
        }
    }

    public static final <T> kotlin.properties.c<Object, T> a(T t10) {
        return new a(t10);
    }

    public static /* synthetic */ kotlin.properties.c a(Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return a(obj);
    }
}
