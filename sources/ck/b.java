package ck;

import bk.e;
import bk.i;
import jk.p;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.j;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.r;
import xj.e0;
import xj.q;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IntrinsicsJvm.kt */
/* loaded from: classes5.dex */
public class b {

    /* compiled from: IntrinsicsJvm.kt */
    /* loaded from: classes5.dex */
    public static final class a extends j {

        /* renamed from: f  reason: collision with root package name */
        private int f8145f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ p f8146g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Object f8147h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, p pVar, Object obj) {
            super(eVar);
            this.f8146g = pVar;
            this.f8147h = obj;
            r.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f8145f;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f8145f = 2;
                    q.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f8145f = 1;
            q.b(obj);
            r.e(this.f8146g, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
            return ((p) k0.d(this.f8146g, 2)).invoke(this.f8147h, this);
        }
    }

    /* compiled from: IntrinsicsJvm.kt */
    /* renamed from: ck.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0139b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: f  reason: collision with root package name */
        private int f8148f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ p f8149g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ Object f8150h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0139b(e eVar, i iVar, p pVar, Object obj) {
            super(eVar, iVar);
            this.f8149g = pVar;
            this.f8150h = obj;
            r.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f8148f;
            if (i10 != 0) {
                if (i10 == 1) {
                    this.f8148f = 2;
                    q.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f8148f = 1;
            q.b(obj);
            r.e(this.f8149g, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
            return ((p) k0.d(this.f8149g, 2)).invoke(this.f8150h, this);
        }
    }

    /* compiled from: IntrinsicsJvm.kt */
    /* loaded from: classes5.dex */
    public static final class c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e<? super T> eVar) {
            super(eVar);
            r.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            q.b(obj);
            return obj;
        }
    }

    /* compiled from: IntrinsicsJvm.kt */
    /* loaded from: classes5.dex */
    public static final class d extends kotlin.coroutines.jvm.internal.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e<? super T> eVar, i iVar) {
            super(eVar, iVar);
            r.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            q.b(obj);
            return obj;
        }
    }

    public static <R, T> e<e0> a(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> completion) {
        r.g(pVar, "<this>");
        r.g(completion, "completion");
        e<?> a10 = h.a(completion);
        if (pVar instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) pVar).create(r10, a10);
        }
        i context = a10.getContext();
        if (context == bk.j.f7725a) {
            return new a(a10, pVar, r10);
        }
        return new C0139b(a10, context, pVar, r10);
    }

    private static final <T> e<T> b(e<? super T> eVar) {
        i context = eVar.getContext();
        if (context == bk.j.f7725a) {
            return new c(eVar);
        }
        return new d(eVar, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> e<T> c(e<? super T> eVar) {
        kotlin.coroutines.jvm.internal.d dVar;
        e<T> eVar2;
        r.g(eVar, "<this>");
        if (eVar instanceof kotlin.coroutines.jvm.internal.d) {
            dVar = (kotlin.coroutines.jvm.internal.d) eVar;
        } else {
            dVar = null;
        }
        if (dVar != null && (eVar2 = (e<T>) dVar.intercepted()) != null) {
            return eVar2;
        }
        return eVar;
    }

    public static <R, T> Object d(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> completion) {
        r.g(pVar, "<this>");
        r.g(completion, "completion");
        return ((p) k0.d(pVar, 2)).invoke(r10, b(h.a(completion)));
    }

    public static <R, P, T> Object e(jk.q<? super R, ? super P, ? super e<? super T>, ? extends Object> qVar, R r10, P p10, e<? super T> completion) {
        r.g(qVar, "<this>");
        r.g(completion, "completion");
        return ((jk.q) k0.d(qVar, 3)).invoke(r10, p10, b(h.a(completion)));
    }
}
