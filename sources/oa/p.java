package oa;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: Uploader_Factory.java */
/* loaded from: classes2.dex */
public final class p implements com.google.android.datatransport.runtime.dagger.internal.b<o> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f49514a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<ja.d> f49515b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<pa.d> f49516c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<u> f49517d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<Executor> f49518e;

    /* renamed from: f  reason: collision with root package name */
    private final vj.a<qa.a> f49519f;

    /* renamed from: g  reason: collision with root package name */
    private final vj.a<ra.a> f49520g;

    /* renamed from: h  reason: collision with root package name */
    private final vj.a<ra.a> f49521h;

    /* renamed from: i  reason: collision with root package name */
    private final vj.a<pa.c> f49522i;

    public p(vj.a<Context> aVar, vj.a<ja.d> aVar2, vj.a<pa.d> aVar3, vj.a<u> aVar4, vj.a<Executor> aVar5, vj.a<qa.a> aVar6, vj.a<ra.a> aVar7, vj.a<ra.a> aVar8, vj.a<pa.c> aVar9) {
        this.f49514a = aVar;
        this.f49515b = aVar2;
        this.f49516c = aVar3;
        this.f49517d = aVar4;
        this.f49518e = aVar5;
        this.f49519f = aVar6;
        this.f49520g = aVar7;
        this.f49521h = aVar8;
        this.f49522i = aVar9;
    }

    public static p a(vj.a<Context> aVar, vj.a<ja.d> aVar2, vj.a<pa.d> aVar3, vj.a<u> aVar4, vj.a<Executor> aVar5, vj.a<qa.a> aVar6, vj.a<ra.a> aVar7, vj.a<ra.a> aVar8, vj.a<pa.c> aVar9) {
        return new p(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static o c(Context context, ja.d dVar, pa.d dVar2, u uVar, Executor executor, qa.a aVar, ra.a aVar2, ra.a aVar3, pa.c cVar) {
        return new o(context, dVar, dVar2, uVar, executor, aVar, aVar2, aVar3, cVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public o get() {
        return c(this.f49514a.get(), this.f49515b.get(), this.f49516c.get(), this.f49517d.get(), this.f49518e.get(), this.f49519f.get(), this.f49520g.get(), this.f49521h.get(), this.f49522i.get());
    }
}
