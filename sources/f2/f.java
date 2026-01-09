package f2;

import androidx.work.n;
import i2.u;
import jk.p;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.r;
import sk.d0;
import sk.g0;
import sk.h0;
import sk.i;
import sk.o1;
import sk.t1;
import sk.v;
import xj.e0;
import xj.q;
/* compiled from: WorkConstraintsTracker.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a */
    private static final String f42496a;

    /* compiled from: WorkConstraintsTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", f = "WorkConstraintsTracker.kt", l = {54}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f42497f;

        /* renamed from: g */
        final /* synthetic */ e f42498g;

        /* renamed from: h */
        final /* synthetic */ u f42499h;

        /* renamed from: i */
        final /* synthetic */ d f42500i;

        /* compiled from: WorkConstraintsTracker.kt */
        /* renamed from: f2.f$a$a */
        /* loaded from: classes.dex */
        public static final class C0528a<T> implements vk.e {

            /* renamed from: a */
            final /* synthetic */ d f42501a;

            /* renamed from: b */
            final /* synthetic */ u f42502b;

            C0528a(d dVar, u uVar) {
                this.f42501a = dVar;
                this.f42502b = uVar;
            }

            @Override // vk.e
            /* renamed from: a */
            public final Object b(b bVar, bk.e<? super e0> eVar) {
                this.f42501a.e(this.f42502b, bVar);
                return e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e eVar, u uVar, d dVar, bk.e<? super a> eVar2) {
            super(2, eVar2);
            this.f42498g = eVar;
            this.f42499h = uVar;
            this.f42500i = dVar;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new a(this.f42498g, this.f42499h, this.f42500i, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f42497f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                vk.d<b> b10 = this.f42498g.b(this.f42499h);
                C0528a c0528a = new C0528a(this.f42500i, this.f42499h);
                this.f42497f = 1;
                if (b10.a(c0528a, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    static {
        String i10 = n.i("WorkConstraintsTracker");
        r.f(i10, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f42496a = i10;
    }

    public static final /* synthetic */ String a() {
        return f42496a;
    }

    public static final o1 b(e eVar, u spec, d0 dispatcher, d listener) {
        v b10;
        r.g(eVar, "<this>");
        r.g(spec, "spec");
        r.g(dispatcher, "dispatcher");
        r.g(listener, "listener");
        b10 = t1.b(null, 1, null);
        i.d(h0.a(dispatcher.a0(b10)), null, null, new a(eVar, spec, listener, null), 3, null);
        return b10;
    }
}
