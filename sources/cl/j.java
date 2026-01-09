package cl;

import gl.b2;
import gl.m1;
import gl.o;
import java.util.List;
import jk.p;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
/* compiled from: SerializersCache.kt */
/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final b2<? extends Object> f8161a = o.a(c.f8167e);

    /* renamed from: b  reason: collision with root package name */
    private static final b2<Object> f8162b = o.a(d.f8168e);

    /* renamed from: c  reason: collision with root package name */
    private static final m1<? extends Object> f8163c = o.b(a.f8165e);

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Object> f8164d = o.b(b.f8166e);

    /* compiled from: SerializersCache.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements p<pk.c<Object>, List<? extends pk.k>, cl.c<? extends Object>> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f8165e = new a();

        a() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final cl.c<? extends Object> invoke(pk.c<Object> clazz, List<? extends pk.k> types) {
            r.g(clazz, "clazz");
            r.g(types, "types");
            List<cl.c<Object>> e10 = k.e(il.d.a(), types, true);
            r.d(e10);
            return k.a(clazz, types, e10);
        }
    }

    /* compiled from: SerializersCache.kt */
    /* loaded from: classes5.dex */
    static final class b extends s implements p<pk.c<Object>, List<? extends pk.k>, cl.c<Object>> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f8166e = new b();

        b() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final cl.c<Object> invoke(pk.c<Object> clazz, List<? extends pk.k> types) {
            cl.c<Object> s10;
            r.g(clazz, "clazz");
            r.g(types, "types");
            List<cl.c<Object>> e10 = k.e(il.d.a(), types, true);
            r.d(e10);
            cl.c<? extends Object> a10 = k.a(clazz, types, e10);
            if (a10 == null || (s10 = dl.a.s(a10)) == null) {
                return null;
            }
            return s10;
        }
    }

    /* compiled from: SerializersCache.kt */
    /* loaded from: classes5.dex */
    static final class c extends s implements jk.l<pk.c<?>, cl.c<? extends Object>> {

        /* renamed from: e  reason: collision with root package name */
        public static final c f8167e = new c();

        c() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final cl.c<? extends Object> invoke(pk.c<?> it2) {
            r.g(it2, "it");
            return k.d(it2);
        }
    }

    /* compiled from: SerializersCache.kt */
    /* loaded from: classes5.dex */
    static final class d extends s implements jk.l<pk.c<?>, cl.c<Object>> {

        /* renamed from: e  reason: collision with root package name */
        public static final d f8168e = new d();

        d() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final cl.c<Object> invoke(pk.c<?> it2) {
            cl.c<Object> s10;
            r.g(it2, "it");
            cl.c d10 = k.d(it2);
            if (d10 == null || (s10 = dl.a.s(d10)) == null) {
                return null;
            }
            return s10;
        }
    }

    public static final cl.c<Object> a(pk.c<Object> clazz, boolean z10) {
        r.g(clazz, "clazz");
        if (!z10) {
            cl.c<? extends Object> a10 = f8161a.a(clazz);
            if (a10 == null) {
                return null;
            }
            return a10;
        }
        return f8162b.a(clazz);
    }

    public static final Object b(pk.c<Object> clazz, List<? extends pk.k> types, boolean z10) {
        r.g(clazz, "clazz");
        r.g(types, "types");
        if (!z10) {
            return f8163c.a(clazz, types);
        }
        return f8164d.a(clazz, types);
    }
}
