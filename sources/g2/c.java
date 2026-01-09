package g2;

import f2.b;
import i2.u;
import jk.p;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import uk.m;
import uk.o;
import xj.e0;
import xj.q;
/* compiled from: ContraintControllers.kt */
/* loaded from: classes.dex */
public abstract class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final h2.h<T> f42726a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ContraintControllers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.controllers.ConstraintController$track$1", f = "ContraintControllers.kt", l = {55}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends l implements p<o<? super f2.b>, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        int f42727f;

        /* renamed from: g  reason: collision with root package name */
        private /* synthetic */ Object f42728g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ c<T> f42729h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ContraintControllers.kt */
        /* renamed from: g2.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0540a extends s implements jk.a<e0> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ c<T> f42730e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ b f42731f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0540a(c cVar, b bVar) {
                super(0);
                this.f42730e = cVar;
                this.f42731f = bVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((c) this.f42730e).f42726a.f(this.f42731f);
            }
        }

        /* compiled from: ContraintControllers.kt */
        /* loaded from: classes.dex */
        public static final class b implements f2.a<T> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c<T> f42732a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ o<f2.b> f42733b;

            /* JADX WARN: Multi-variable type inference failed */
            b(c<T> cVar, o<? super f2.b> oVar) {
                this.f42732a = cVar;
                this.f42733b = oVar;
            }

            @Override // f2.a
            public void a(T t10) {
                f2.b bVar;
                if (this.f42732a.e(t10)) {
                    bVar = new b.C0526b(this.f42732a.b());
                } else {
                    bVar = b.a.f42483a;
                }
                this.f42733b.e().i(bVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c<T> cVar, bk.e<? super a> eVar) {
            super(2, eVar);
            this.f42729h = cVar;
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(o<? super f2.b> oVar, bk.e<? super e0> eVar) {
            return ((a) create(oVar, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            a aVar = new a(this.f42729h, eVar);
            aVar.f42728g = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f42727f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                o oVar = (o) this.f42728g;
                b bVar = new b(this.f42729h, oVar);
                ((c) this.f42729h).f42726a.c(bVar);
                C0540a c0540a = new C0540a(this.f42729h, bVar);
                this.f42727f = 1;
                if (m.a(oVar, c0540a, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    public c(h2.h<T> tracker) {
        r.g(tracker, "tracker");
        this.f42726a = tracker;
    }

    public abstract int b();

    public abstract boolean c(u uVar);

    public final boolean d(u workSpec) {
        r.g(workSpec, "workSpec");
        if (c(workSpec) && e(this.f42726a.e())) {
            return true;
        }
        return false;
    }

    public abstract boolean e(T t10);

    public final vk.d<f2.b> f() {
        return vk.f.a(new a(this, null));
    }
}
