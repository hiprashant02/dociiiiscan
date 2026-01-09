package na;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import oa.u;
/* compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* loaded from: classes2.dex */
public final class i implements com.google.android.datatransport.runtime.dagger.internal.b<u> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f49235a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<pa.d> f49236b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<SchedulerConfig> f49237c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<ra.a> f49238d;

    public i(vj.a<Context> aVar, vj.a<pa.d> aVar2, vj.a<SchedulerConfig> aVar3, vj.a<ra.a> aVar4) {
        this.f49235a = aVar;
        this.f49236b = aVar2;
        this.f49237c = aVar3;
        this.f49238d = aVar4;
    }

    public static i a(vj.a<Context> aVar, vj.a<pa.d> aVar2, vj.a<SchedulerConfig> aVar3, vj.a<ra.a> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static u c(Context context, pa.d dVar, SchedulerConfig schedulerConfig, ra.a aVar) {
        return (u) com.google.android.datatransport.runtime.dagger.internal.d.c(h.a(context, dVar, schedulerConfig, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // vj.a
    /* renamed from: b */
    public u get() {
        return c(this.f49235a.get(), this.f49236b.get(), this.f49237c.get(), this.f49238d.get());
    }
}
