package f2;

import androidx.work.n;
import f2.b;
import i2.u;
import java.util.ArrayList;
import java.util.List;
import jk.l;
import jk.q;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
import yj.z;
/* compiled from: WorkConstraintsTracker.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<g2.c<?>> f42489a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkConstraintsTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends s implements l<g2.c<?>, CharSequence> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f42490e = new a();

        a() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final CharSequence invoke(g2.c<?> it2) {
            r.g(it2, "it");
            String simpleName = it2.getClass().getSimpleName();
            r.f(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    /* loaded from: classes.dex */
    public static final class b implements vk.d<f2.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ vk.d[] f42491a;

        /* compiled from: Zip.kt */
        /* loaded from: classes.dex */
        static final class a extends s implements jk.a<f2.b[]> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ vk.d[] f42492e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(vk.d[] dVarArr) {
                super(0);
                this.f42492e = dVarArr;
            }

            @Override // jk.a
            /* renamed from: b */
            public final f2.b[] invoke() {
                return new f2.b[this.f42492e.length];
            }
        }

        /* compiled from: Zip.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", l = {292}, m = "invokeSuspend")
        /* renamed from: f2.e$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0527b extends kotlin.coroutines.jvm.internal.l implements q<vk.e<? super f2.b>, f2.b[], bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f42493f;

            /* renamed from: g  reason: collision with root package name */
            private /* synthetic */ Object f42494g;

            /* renamed from: h  reason: collision with root package name */
            /* synthetic */ Object f42495h;

            public C0527b(bk.e eVar) {
                super(3, eVar);
            }

            @Override // jk.q
            /* renamed from: a */
            public final Object invoke(vk.e<? super f2.b> eVar, f2.b[] bVarArr, bk.e<? super e0> eVar2) {
                C0527b c0527b = new C0527b(eVar2);
                c0527b.f42494g = eVar;
                c0527b.f42495h = bVarArr;
                return c0527b.invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f2.b bVar;
                f10 = ck.c.f();
                int i10 = this.f42493f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        xj.q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    xj.q.b(obj);
                    vk.e eVar = (vk.e) this.f42494g;
                    f2.b[] bVarArr = (f2.b[]) ((Object[]) this.f42495h);
                    int length = bVarArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            bVar = bVarArr[i11];
                            if (!r.b(bVar, b.a.f42483a)) {
                                break;
                            }
                            i11++;
                        } else {
                            bVar = null;
                            break;
                        }
                    }
                    if (bVar == null) {
                        bVar = b.a.f42483a;
                    }
                    this.f42493f = 1;
                    if (eVar.b(bVar, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        public b(vk.d[] dVarArr) {
            this.f42491a = dVarArr;
        }

        @Override // vk.d
        public Object a(vk.e<? super f2.b> eVar, bk.e eVar2) {
            Object f10;
            vk.d[] dVarArr = this.f42491a;
            Object a10 = wk.b.a(eVar, dVarArr, new a(dVarArr), new C0527b(null), eVar2);
            f10 = ck.c.f();
            if (a10 == f10) {
                return a10;
            }
            return e0.f54843a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(List<? extends g2.c<?>> controllers) {
        r.g(controllers, "controllers");
        this.f42489a = controllers;
    }

    public final boolean a(u workSpec) {
        String S;
        r.g(workSpec, "workSpec");
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f42489a) {
            if (((g2.c) obj).d(workSpec)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            n e10 = n.e();
            String a10 = f.a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Work ");
            sb2.append(workSpec.f44791a);
            sb2.append(" constrained by ");
            S = z.S(arrayList, null, null, null, 0, null, a.f42490e, 31, null);
            sb2.append(S);
            e10.a(a10, sb2.toString());
        }
        return arrayList.isEmpty();
    }

    public final vk.d<f2.b> b(u spec) {
        int t10;
        List i02;
        r.g(spec, "spec");
        ArrayList<g2.c> arrayList = new ArrayList();
        for (Object obj : this.f42489a) {
            if (((g2.c) obj).c(spec)) {
                arrayList.add(obj);
            }
        }
        t10 = yj.s.t(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(t10);
        for (g2.c cVar : arrayList) {
            arrayList2.add(cVar.f());
        }
        i02 = z.i0(arrayList2);
        return vk.f.b(new b((vk.d[]) i02.toArray(new vk.d[0])));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(h2.n r4) {
        /*
            r3 = this;
            java.lang.String r0 = "trackers"
            kotlin.jvm.internal.r.g(r4, r0)
            r0 = 7
            g2.c[] r0 = new g2.c[r0]
            g2.a r1 = new g2.a
            h2.h r2 = r4.a()
            r1.<init>(r2)
            r2 = 0
            r0[r2] = r1
            g2.b r1 = new g2.b
            h2.c r2 = r4.b()
            r1.<init>(r2)
            r2 = 1
            r0[r2] = r1
            g2.h r1 = new g2.h
            h2.h r2 = r4.d()
            r1.<init>(r2)
            r2 = 2
            r0[r2] = r1
            g2.d r1 = new g2.d
            h2.h r2 = r4.c()
            r1.<init>(r2)
            r2 = 3
            r0[r2] = r1
            g2.g r1 = new g2.g
            h2.h r2 = r4.c()
            r1.<init>(r2)
            r2 = 4
            r0[r2] = r1
            g2.f r1 = new g2.f
            h2.h r2 = r4.c()
            r1.<init>(r2)
            r2 = 5
            r0[r2] = r1
            g2.e r1 = new g2.e
            h2.h r4 = r4.c()
            r1.<init>(r4)
            r4 = 6
            r0[r4] = r1
            java.util.List r4 = yj.p.m(r0)
            r3.<init>(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.e.<init>(h2.n):void");
    }
}
