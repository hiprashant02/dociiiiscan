package vk;

import jk.p;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Distinct.kt */
/* loaded from: classes5.dex */
public final /* synthetic */ class i {

    /* renamed from: a  reason: collision with root package name */
    private static final jk.l<Object, Object> f53955a = b.f53958e;

    /* renamed from: b  reason: collision with root package name */
    private static final p<Object, Object, Boolean> f53956b = a.f53957e;

    /* compiled from: Distinct.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements p<Object, Object, Boolean> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f53957e = new a();

        a() {
            super(2);
        }

        @Override // jk.p
        /* renamed from: a */
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(r.b(obj, obj2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> d<T> a(d<? extends T> dVar) {
        if (!(dVar instanceof l)) {
            return b(dVar, f53955a, f53956b);
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> d<T> b(d<? extends T> dVar, jk.l<? super T, ? extends Object> lVar, p<Object, Object, Boolean> pVar) {
        if (dVar instanceof c) {
            c cVar = (c) dVar;
            if (cVar.f53941b == lVar && cVar.f53942c == pVar) {
                return dVar;
            }
        }
        return new c(dVar, lVar, pVar);
    }

    /* compiled from: Distinct.kt */
    /* loaded from: classes5.dex */
    static final class b extends s implements jk.l<Object, Object> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f53958e = new b();

        b() {
            super(1);
        }

        @Override // jk.l
        public final Object invoke(Object obj) {
            return obj;
        }
    }
}
