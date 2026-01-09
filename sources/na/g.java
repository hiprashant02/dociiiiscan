package na;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
/* compiled from: SchedulingConfigModule_ConfigFactory.java */
/* loaded from: classes2.dex */
public final class g implements com.google.android.datatransport.runtime.dagger.internal.b<SchedulerConfig> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<ra.a> f49234a;

    public g(vj.a<ra.a> aVar) {
        this.f49234a = aVar;
    }

    public static SchedulerConfig a(ra.a aVar) {
        return (SchedulerConfig) com.google.android.datatransport.runtime.dagger.internal.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(vj.a<ra.a> aVar) {
        return new g(aVar);
    }

    @Override // vj.a
    /* renamed from: c */
    public SchedulerConfig get() {
        return a(this.f49234a.get());
    }
}
