package ia;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
/* compiled from: TransportRuntime.java */
/* loaded from: classes2.dex */
public class t implements s {

    /* renamed from: e  reason: collision with root package name */
    private static volatile u f45130e;

    /* renamed from: a  reason: collision with root package name */
    private final ra.a f45131a;

    /* renamed from: b  reason: collision with root package name */
    private final ra.a f45132b;

    /* renamed from: c  reason: collision with root package name */
    private final na.e f45133c;

    /* renamed from: d  reason: collision with root package name */
    private final oa.o f45134d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(ra.a aVar, ra.a aVar2, na.e eVar, oa.o oVar, oa.s sVar) {
        this.f45131a = aVar;
        this.f45132b = aVar2;
        this.f45133c = eVar;
        this.f45134d = oVar;
        sVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f45131a.a()).k(this.f45132b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f45130e;
        if (uVar != null) {
            return uVar.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<ga.b> d(f fVar) {
        if (fVar instanceof g) {
            return Collections.unmodifiableSet(((g) fVar).a());
        }
        return Collections.singleton(ga.b.b("proto"));
    }

    public static void f(Context context) {
        if (f45130e == null) {
            synchronized (t.class) {
                if (f45130e == null) {
                    f45130e = e.d().a(context).build();
                }
            }
        }
    }

    @Override // ia.s
    public void a(n nVar, ga.g gVar) {
        this.f45133c.a(nVar.f().f(nVar.c().c()), b(nVar), gVar);
    }

    public oa.o e() {
        return this.f45134d;
    }

    public ga.f g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
