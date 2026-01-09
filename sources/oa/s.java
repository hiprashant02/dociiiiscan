package oa;

import java.util.concurrent.Executor;
/* compiled from: WorkInitializer.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: a */
    private final Executor f49525a;

    /* renamed from: b */
    private final pa.d f49526b;

    /* renamed from: c */
    private final u f49527c;

    /* renamed from: d */
    private final qa.a f49528d;

    public s(Executor executor, pa.d dVar, u uVar, qa.a aVar) {
        this.f49525a = executor;
        this.f49526b = dVar;
        this.f49527c = uVar;
        this.f49528d = aVar;
    }

    public /* synthetic */ Object d() {
        for (ia.o oVar : this.f49526b.L()) {
            this.f49527c.a(oVar, 1);
        }
        return null;
    }

    public /* synthetic */ void e() {
        this.f49528d.c(new r(this));
    }

    public void c() {
        this.f49525a.execute(new q(this));
    }
}
